package com.lisbon.banking_app.DTOMappers;

import com.lisbon.banking_app.DTO.CustomerRequestDTO;
import com.lisbon.banking_app.DTO.CustomerResponseDTO;
import com.lisbon.banking_app.Models.Customer;
import lombok.Builder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.function.Consumer;

@Component
@Builder
public class CustomerMapper {

    public Customer toCustomer(CustomerRequestDTO customerRequestDTO){
        return Customer.builder()
                .FirstName(customerRequestDTO.FirstName())
                .LastName(customerRequestDTO.LastName())
                .Email(customerRequestDTO.Email())
                .CreatedDate(customerRequestDTO.CreatedDate())
                .UpdatedDate(customerRequestDTO.UpdatedDate())
                .UpdatedBy(customerRequestDTO.UpdatedBy())
                .Password(customerRequestDTO.Password())
                .accountList(customerRequestDTO.accountList())
                .build();
    }

    public void updateCustomer(Customer customer, CustomerRequestDTO customerRequestDTO) {
        Consumer<Customer> updateCustomer = account -> {
            if (customerRequestDTO.FirstName() != null && customerRequestDTO.LastName() != null) {
                customer.setFirstName(customerRequestDTO.FirstName());
                customer.setLastName(customerRequestDTO.LastName());
            }

            if (customerRequestDTO.Email() != null) {
                customer.setEmail(customerRequestDTO.Email());
            }

            if (customerRequestDTO.CreatedDate() == null) {
                customer.setCreatedDate(customer.getCreatedDate());
            } else
                customer.setCreatedDate(LocalDateTime.now());

            if (customerRequestDTO.UpdatedDate() == null || customer.getUpdatedDate() != null) {
                customer.setUpdatedDate(LocalDateTime.now());
            }

            if (customerRequestDTO.UpdatedBy() == null || customer.getUpdatedBy() == null) {
                customer.setUpdatedBy(customer.getUpdatedBy());
            }

            if (customerRequestDTO.Password() != null || customerRequestDTO.accountList() != null) {
                customer.setPassword(customerRequestDTO.Password());
            }
            if (customerRequestDTO.accountList() != null || customer.getAccountList() != null) {
                customer.setAccountList(customerRequestDTO.accountList());
            }
            return;
        };
    }

    public CustomerResponseDTO toCustomerResponseDTO(Customer customer) {
        return CustomerResponseDTO.builder()
                .firstName(customer.getFirstName())
                .lastName(customer.getLastName())
                .email(customer.getEmail())
                .createdDate(customer.getCreatedDate())
                .updateBy(customer.getUpdatedBy())
                .password(customer.getPassword())
                .updateDate(customer.getUpdatedDate())
                .build();


    }
}
