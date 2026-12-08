package com.banking.utility;

import org.mapstruct.Mapper;

import com.banking.model.Customer;
import com.banking.model.CustomerDTO;

@Mapper
public interface CustomerMapper {
	CustomerDTO toDto(Customer customer);
	Customer toEntity(CustomerDTO cdto);
}
