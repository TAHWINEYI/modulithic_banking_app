Create table customer(
                         customer_id int PRIMARY KEY,
                         first_name varchar(50) NOT NULL,
                         last_name varchar(50) NOT NULL,
                         email varchar(100) UNIQUE NOT NULL,
                         password varchar(20) NOT NULL,
                         created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                         updated_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
create table account(
                        account_id int PRIMARY KEY,
                        account_type varchar(10),
                        customer_id int,
                        balance decimal(10,2),
                        isActive BOOLEAN DEFAULT true,
                        FOREIGN KEY (customer_id) REFERENCES customer(customer_id)
                            ON DELETE CASCADE
);

Create table transactions(
                             transaction_id int PRIMARY KEY,
                             account_id int,
                             FOREIGN KEY (account_id) REFERENCES account(account_id),
                             amount decimal(10,2) NOT NULL,
                             account_type varchar(10) NOT NULL CHECK (account_type IN('DEBIT', 'CREDIT', 'CASH')),
                             transaction_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_account_customer
    ON account(customer_id);

CREATE INDEX idx_transaction_account
    ON transactions(account_id);


CREATE OR REPLACE FUNCTION update_timestamp()
    RETURNS TRIGGER AS $$
BEGIN
    NEW.updated_date = CURRENT_TIMESTAMP;
RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_update_timestamp
    BEFORE UPDATE ON customer
    FOR EACH ROW
    EXECUTE FUNCTION update_timestamp();


CREATE OR REPLACE FUNCTION audit_trigger()
RETURNS TRIGGER AS $$
DECLARE
app_user TEXT;
    record_id TEXT;
BEGIN
BEGIN
        app_user := current_setting('application.user');
EXCEPTION
        WHEN OTHERS THEN
            app_user := current_user;
END;

    -- Get dynamic primary key column
    IF (TG_OP = 'DELETE') THEN
        record_id := to_jsonb(OLD)->>TG_ARGV[0];
ELSE
        record_id := to_jsonb(NEW)->>TG_ARGV[0];
END IF;

    IF (TG_OP = 'INSERT') THEN
        INSERT INTO audit_log(table_name, operation, record_id, new_data, changed_by)
        VALUES (TG_TABLE_NAME, TG_OP, record_id, to_jsonb(NEW), app_user);
RETURN NEW;
END IF;

    IF (TG_OP = 'UPDATE') THEN
        IF (OLD IS DISTINCT FROM NEW) THEN
            INSERT INTO audit_log(table_name, operation, record_id, old_data, new_data, changed_by)
            VALUES (TG_TABLE_NAME, TG_OP, record_id, to_jsonb(OLD), to_jsonb(NEW), app_user);
END IF;
RETURN NEW;
END IF;

    IF (TG_OP = 'DELETE') THEN
        INSERT INTO audit_log(table_name, operation, record_id, old_data, changed_by)
        VALUES (TG_TABLE_NAME, TG_OP, record_id, to_jsonb(OLD), app_user);
RETURN OLD;
END IF;

RETURN NULL;
END;
$$ LANGUAGE plpgsql;


CREATE TRIGGER trg_audit_customer
    AFTER INSERT OR UPDATE OR DELETE
                    ON customer
                        FOR EACH ROW
                        EXECUTE FUNCTION audit_trigger('customer_id');

CREATE TRIGGER trg_audit_account
    AFTER INSERT OR UPDATE OR DELETE
                    ON account
                        FOR EACH ROW
                        EXECUTE FUNCTION audit_trigger('account_id');

CREATE TRIGGER trg_audit_transactions
    AFTER INSERT OR UPDATE OR DELETE
                    ON transactions
                        FOR EACH ROW
                        EXECUTE FUNCTION audit_trigger('transaction_id');