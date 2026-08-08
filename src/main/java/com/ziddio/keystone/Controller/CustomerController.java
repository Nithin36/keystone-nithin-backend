package com.ziddio.keystone.Controller;

import com.ziddio.keystone.domain.dto.response.ApiResponseDto;
import com.ziddio.keystone.domain.dto.CustomerDto;
import com.ziddio.keystone.domain.dto.response.PageResponseDto;
import com.ziddio.keystone.service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customer")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping
    @PreAuthorize("hasAuthority('CUSTOMER_CREATE')")
    public ResponseEntity<ApiResponseDto<CustomerDto>> create(
            @Valid @RequestBody CustomerDto request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponseDto.<CustomerDto>builder()
                        .status(true)
                        .message("Customer created successfully")
                        .result(customerService.createCustomer(request))
                        .build());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('CUSTOMER_READ')")
    public CustomerDto getCustomer(@PathVariable Long id) {

        return customerService.getCustomer(id);
    }

    @GetMapping
    @PreAuthorize("hasAuthority('CUSTOMER_LIST')")
    public ResponseEntity<ApiResponseDto<PageResponseDto<CustomerDto>>> getAll(
            @RequestParam(value = "pageNumber", defaultValue = "1", required = false) int pageNumber,
            @RequestParam(value = "pageSize", defaultValue = "3", required = false) int pageSize,
            @RequestParam(value = "sortBy", defaultValue = "id", required = false) String sortBy,
            @RequestParam(value = "sortDir", defaultValue = "asc", required = false) String sortDir
    ) {
PageResponseDto<CustomerDto> prd = customerService.getCustomers(pageNumber, pageSize, sortBy, sortDir);

        return ResponseEntity.status(HttpStatus.ACCEPTED)
                .body(ApiResponseDto.<PageResponseDto<CustomerDto>>builder()
                        .status(true)
                        .message("Customer listed successfully")
                        .result(prd)
                        .build());

       // return ;
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('CUSTOMER_UPDATE')")
    public CustomerDto update(
            @PathVariable Long id,
            @Valid @RequestBody CustomerDto request) {

        return customerService.updateCustomer(id, request);
    }
}


