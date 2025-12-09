package br.com.caio.freestyleapi.dtos.customer;

public record CreatedCustomerResponse(
        String name,
        String email,
        String phone,
        String address
) {
}
