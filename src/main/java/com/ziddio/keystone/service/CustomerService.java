package com.ziddio.keystone.service;

import com.ziddio.keystone.domain.dto.CustomerDto;
import com.ziddio.keystone.domain.dto.response.PageResponseDto;
import com.ziddio.keystone.domain.entity.Customer;
import com.ziddio.keystone.exception.ResourceAlreadyExistException;
import com.ziddio.keystone.exception.ResourceNotFoundException;
import com.ziddio.keystone.repository.CustomerRepository;
import com.ziddio.keystone.util.PageResponseMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CustomerService {

    private final CustomerRepository customerRepository;
    public CustomerDto createCustomer(CustomerDto request) {

        if(customerRepository.existsByEmail(request.getEmail())){
            throw new ResourceAlreadyExistException("Email already exists");
        }

        Customer customer = Customer.builder()
                .customerName(request.getCustomerName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .active(true)
                .build();

        customerRepository.save(customer);

        return CustomerDto.builder()
                .id(customer.getId())
                .customerName(customer.getCustomerName())
                .email(customer.getEmail())
                .phone(customer.getPhone())
                .active(customer.getActive())
                .build();
    }
    public PageResponseDto<CustomerDto> getCustomers(int pageNumber, int pageSize, String sortBy, String sortDir){

        Sort sort = sortDir.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(pageNumber-1, pageSize, sort);
        Page<Customer> page = customerRepository.findAll(pageable);
        return PageResponseMapper.map(
                page,
                this::toResponseDto
        );

    }
    private CustomerDto toResponseDto(Customer customer) {

        return CustomerDto.builder()
                .id(customer.getId())
                .customerName(customer.getCustomerName())
                .email(customer.getEmail())
                .phone(customer.getPhone())
                .active(customer.getActive())
                .build();
    }

    public CustomerDto updateCustomer(Long id, CustomerDto request){

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

        customer.setCustomerName(request.getCustomerName());
        customer.setEmail(request.getEmail());
        customer.setPhone(request.getPhone());

        customerRepository.save(customer);

        return CustomerDto.builder()
                .id(customer.getId())
                .customerName(customer.getCustomerName())
                .email(customer.getEmail())
                .phone(customer.getPhone())
                .active(customer.getActive())
                .build();
    }

    public CustomerDto getCustomer(Long id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        return CustomerDto.builder()
                .id(customer.getId())
                .customerName(customer.getCustomerName())
                .email(customer.getEmail())
                .phone(customer.getPhone())
                .active(customer.getActive())
                .build();
    }
}
