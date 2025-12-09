package br.com.caio.freestyleapi.services;

import br.com.caio.freestyleapi.domain.Order;
import br.com.caio.freestyleapi.domain.OrderItem;
import br.com.caio.freestyleapi.domain.Payment;
import br.com.caio.freestyleapi.dtos.order.CreateOrderRequest;
import br.com.caio.freestyleapi.enums.OrderStatus;
import br.com.caio.freestyleapi.enums.PaymentMethod;
import br.com.caio.freestyleapi.enums.PaymentStatus;
import br.com.caio.freestyleapi.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class PixPaymentService {

    private final PaymentRepository paymentRepository;

    public PixPaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    public void process(Order order, BigDecimal total) {
        Payment payment = new Payment(total, PaymentMethod.PIX, order);

        order.setStatus(OrderStatus.CONFIRMED);
        payment.setStatus(PaymentStatus.PENDING);

         paymentRepository.save(payment);
    }

}
