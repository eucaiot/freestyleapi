package br.com.caio.freestyleapi.services;

import br.com.caio.freestyleapi.domain.Order;
import br.com.caio.freestyleapi.domain.Payment;
import br.com.caio.freestyleapi.enums.OrderStatus;
import br.com.caio.freestyleapi.enums.PaymentMethod;
import br.com.caio.freestyleapi.enums.PaymentStatus;
import br.com.caio.freestyleapi.repository.PaymentRepository;
import org.apache.logging.log4j.util.Strings;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class CreditCardPaymentService {

    private PaymentRepository paymentRepository;

    public void process(Order order, BigDecimal total, String cardToken) {
        Payment payment = new Payment(total, PaymentMethod.CREDIT_CARD, order);

        if (Strings.isBlank(cardToken)) {
            order.setStatus(OrderStatus.PENDING);
            payment.setStatus(PaymentStatus.ERROR);
            paymentRepository.save(payment);
            return;
        }

        order.setStatus(OrderStatus.CONFIRMED);
        payment.setStatus(PaymentStatus.PAID);

        paymentRepository.save(payment);
    }
}
