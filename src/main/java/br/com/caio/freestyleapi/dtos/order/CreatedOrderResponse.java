package br.com.caio.freestyleapi.dtos.order;

import br.com.caio.freestyleapi.dtos.payment.PaymentResponse;

public record CreatedOrderResponse(
        OrderResponse order,
        PaymentResponse payment
) {}

