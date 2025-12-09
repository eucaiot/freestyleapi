package br.com.caio.freestyleapi.dtos.order;

import br.com.caio.freestyleapi.dtos.customer.CustomerResponse;
import br.com.caio.freestyleapi.enums.OrderStatus;

import java.time.LocalDateTime;
import java.util.List;

public record OrderResponse(
        Long id,
        CustomerResponse customer,
        LocalDateTime createdAt,
        OrderStatus status,
        List<OrderItemResponse> items
) {}
