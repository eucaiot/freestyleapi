package br.com.caio.freestyleapi.dtos.customer;

import jakarta.validation.constraints.NotNull;

public record DeleteCustomerRequest(
        @NotNull
        Long id
) {}
