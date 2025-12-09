package br.com.caio.freestyleapi.dtos.order;

import br.com.caio.freestyleapi.domain.Order;

import java.util.List;

public record OrderListResponse(
        List<Order> orders,
        long total
) {}
