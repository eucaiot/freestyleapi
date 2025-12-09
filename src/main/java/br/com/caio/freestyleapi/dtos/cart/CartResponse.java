package br.com.caio.freestyleapi.dtos.cart;

import br.com.caio.freestyleapi.domain.Customer;

import java.time.Instant;
import java.util.List;

public record CartResponse(
        Long id,
        Instant createdAt,
        Customer customer, // pode ser convertido para DTO próprio se quiser
        List<CartItemResponse> items
) {}

