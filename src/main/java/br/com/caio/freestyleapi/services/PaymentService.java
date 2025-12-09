package br.com.caio.freestyleapi.services;

import br.com.caio.freestyleapi.domain.Order;
import br.com.caio.freestyleapi.domain.OrderItem;
import br.com.caio.freestyleapi.dtos.order.CreateOrderRequest;
import br.com.caio.freestyleapi.enums.PaymentMethod;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class PaymentService {

    private final CreditCardPaymentService creditCardPaymentService;
    private final PixPaymentService pixPaymentService;

    public PaymentService(CreditCardPaymentService creditCardPaymentService, PixPaymentService pixPaymentService) {
        this.creditCardPaymentService = creditCardPaymentService;
        this.pixPaymentService = pixPaymentService;
    }

    public void process(Order order, CreateOrderRequest orderRequest) {
        BigDecimal total = calculateAmount(order.getOrderItems());

        if (orderRequest.paymentMethod().equals(PaymentMethod.CREDIT_CARD)) {
            creditCardPaymentService.process(order, total, orderRequest.cardToken());
        }

        pixPaymentService.process(order, total);
    }

    private BigDecimal calculateAmount(List<OrderItem> orderItems) {
        return orderItems.stream()
                .map(orderItem -> orderItem.getPrice()
                        .multiply(BigDecimal.valueOf(orderItem.getQuantity()))
                )
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
