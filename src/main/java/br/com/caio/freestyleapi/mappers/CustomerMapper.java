package br.com.caio.freestyleapi.mappers;

import br.com.caio.freestyleapi.domain.Customer;
import br.com.caio.freestyleapi.dtos.customer.CreatedCustomerResponse;

import java.util.List;

public class CustomerMapper {

    private CustomerMapper() {}

    public static CreatedCustomerResponse toCreateCustomerResponseDto(Customer customer) {
        if (customer == null) {
            return null;
        }

        return new CreatedCustomerResponse(
                customer.getUser().getName(),
                customer.getUser().getEmail(),
                customer.getPhone(),
                customer.getAddress()
        );
    }

    public static List<CreatedCustomerResponse> toCreateCustomerResponseDtoList(List<Customer> customers){

        return customers.stream()
                .map(CustomerMapper::toCreateCustomerResponseDto)
                .toList();
    }
}

