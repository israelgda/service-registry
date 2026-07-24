package org.israelgda.services;


import jakarta.enterprise.context.ApplicationScoped;
import org.israelgda.commons.PaymentType;

@ApplicationScoped
public class PixPaymentService implements PaymentService {

    @Override
    public String paymentType() {
        return PaymentType.PIX.name();
    }

    @Override
    public String doPyament() {
        return "Processing PIX payment...";
    }
}
