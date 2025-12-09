package br.com.caio.freestyleapi.dtos.customer;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UpdateCustomerRequest(

        @NotNull
        Long id,

        @NotBlank
        String phone,

        @NotBlank
        String address
) {}
