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
                        FOREIGN KEY (customer_id) REFERENCES customer(customer_id) ON DELETE CASCADE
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
