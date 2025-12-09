package br.com.caio.freestyleapi.mappers;

import br.com.caio.freestyleapi.domain.*;
import br.com.caio.freestyleapi.dtos.customer.CustomerResponse;
import br.com.caio.freestyleapi.dtos.order.CreatedOrderResponse;
import br.com.caio.freestyleapi.dtos.order.OrderItemResponse;
import br.com.caio.freestyleapi.dtos.order.OrderResponse;
import br.com.caio.freestyleapi.dtos.payment.PaymentResponse;
import br.com.caio.freestyleapi.dtos.product.ProductSummaryResponse;
import br.com.caio.freestyleapi.dtos.user.UserSummaryDto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public final class OrderMapper {

    private OrderMapper() {}

    public static ProductSummaryResponse toDto(Product p) {
        if (p == null) return null;
        return new ProductSummaryResponse(
                p.getId(),
                p.getName(),
                p.getSlug(),
                p.getPrice()
        );
    }

    public static OrderItemResponse toDto(OrderItem it) {
        if (it == null) return null;
        BigDecimal price = it.getPrice();
        int qty = it.getQuantity();
        BigDecimal total = price == null ? BigDecimal.ZERO : price.multiply(BigDecimal.valueOf(qty));
        return new OrderItemResponse(
                it.getId(),
                qty,
                price,
                toDto(it.getProduct()),
                total
        );
    }

    public static PaymentResponse toDto(Payment p) {
        if (p == null) return null;
        LocalDate paymentDate = p.getPaymentDate(); // Payment entity used Instant
        return new PaymentResponse(
                p.getId(),
                p.getAmount(),
                paymentDate,
                p.getMethod(),
                p.getStatus()
        );
    }

    public static UserSummaryDto toDto(User u) {
        if (u == null) return null;
        return new UserSummaryDto(u.getId(), u.getName(), u.getEmail());
    }

    public static CustomerResponse toDto(Customer c) {
        if (c == null) return null;
        return new CustomerResponse(
                c.getId(),
                c.getPhone(),
                c.getAddress(),
                toDto(c.getUser())
        );
    }

    public static OrderResponse toDto(Order o) {
        if (o == null) return null;
        List<OrderItemResponse> items = o.getOrderItems() == null
                ? List.of()
                : o.getOrderItems().stream().filter(Objects::nonNull).map(OrderMapper::toDto).collect(Collectors.toList());

        LocalDateTime createdAt = o.getCreatedAt(); // entity uses Instant
        return new OrderResponse(
                o.getId(),
                toDto(o.getCustomer()),
                createdAt,
                o.getStatus(),
                items
        );
    }

    public static CreatedOrderResponse toCreateOrderResponse(Order o, Payment p) {
        return new CreatedOrderResponse(toDto(o), toDto(p));
    }

    public static List<OrderResponse> toCreateOrderResponseList(List<Order> orders) {
        return orders
                .stream()
                .map(OrderMapper::toDto)
                .toList();
    }
}
