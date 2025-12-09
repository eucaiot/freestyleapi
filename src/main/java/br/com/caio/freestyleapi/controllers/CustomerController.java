package br.com.caio.freestyleapi.controllers;

import br.com.caio.freestyleapi.domain.Customer;
import br.com.caio.freestyleapi.dtos.BaseResponse;
import br.com.caio.freestyleapi.dtos.customer.CreateCustomerRequest;
import br.com.caio.freestyleapi.dtos.customer.CreatedCustomerResponse;
import br.com.caio.freestyleapi.exceptions.UserException;
import br.com.caio.freestyleapi.mappers.CustomerMapper;
import br.com.caio.freestyleapi.services.CustomerService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping("/createCustomer")
    public ResponseEntity<BaseResponse<CreatedCustomerResponse>> createCustomer(@Valid @RequestBody CreateCustomerRequest body) throws UserException {

      Customer customer = customerService.registerCustomer(body);
      BaseResponse<CreatedCustomerResponse> response = new BaseResponse<>(CustomerMapper.toCreateCustomerResponseDto(customer));
      return ResponseEntity.ok(response);
    }
}
