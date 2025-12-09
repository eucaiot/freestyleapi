package br.com.caio.freestyleapi.dtos.order;

import br.com.caio.freestyleapi.enums.PaymentMethod;

public record CreateOrderRequest(
        Long customerId,
        PaymentMethod paymentMethod,
        String cardToken
) {}
