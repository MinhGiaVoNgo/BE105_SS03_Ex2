package com.ecommerce.customerservice.service;

import com.ecommerce.customerservice.dto.CustomerLoginDTO;
import com.ecommerce.customerservice.dto.CustomerRequestDTO;
import com.ecommerce.customerservice.dto.CustomerResponseDTO;

import java.util.List;

public interface CustomerService {

    CustomerResponseDTO register(CustomerRequestDTO request);

    CustomerResponseDTO getById(Long id);

    List<CustomerResponseDTO> getAll();

    CustomerResponseDTO update(Long id, CustomerRequestDTO request);

    void delete(Long id);

    CustomerResponseDTO login(CustomerLoginDTO loginRequest);
}
