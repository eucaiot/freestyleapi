package br.com.caio.freestyleapi.dtos.payment;

import br.com.caio.freestyleapi.enums.PaymentMethod;
import br.com.caio.freestyleapi.enums.PaymentStatus;

import java.math.BigDecimal;
import java.time.LocalDate;

public record PaymentResponse(
        Long id,
        BigDecimal amount,
        LocalDate paymentDate,
        PaymentMethod method,
        PaymentStatus status
) {}

