package com.banking.utility;

import com.banking.model.Customer;
import com.banking.model.CustomerDTO;
import javax.annotation.processing.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-12-08T14:35:08-0700",
    comments = "version: 1.6.3, compiler: Eclipse JDT (IDE) 3.46.100.v20260826-1225, environment: Java 25.0.4.1 (Eclipse Adoptium)"
)
public class CustomerMapperImpl implements CustomerMapper {

    @Override
    public CustomerDTO toDto(Customer customer) {
        if ( customer == null ) {
            return null;
        }

        String name = null;
        String email = null;
        String phoneNumber = null;

        name = customer.getName();
        email = customer.getEmail();
        phoneNumber = customer.getPhoneNumber();

        int id = 0;

        CustomerDTO customerDTO = new CustomerDTO( id, name, email, phoneNumber );

        customerDTO.setID( customer.getID() );

        return customerDTO;
    }

    @Override
    public Customer toEntity(CustomerDTO cdto) {
        if ( cdto == null ) {
            return null;
        }

        Customer customer = new Customer();

        customer.setID( cdto.getID() );
        customer.setName( cdto.getName() );
        customer.setEmail( cdto.getEmail() );
        customer.setPhoneNumber( cdto.getPhoneNumber() );

        return customer;
    }
}
