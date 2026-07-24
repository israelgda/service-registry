package org.israelgda.services;


import jakarta.enterprise.context.ApplicationScoped;
import org.israelgda.commons.PaymentType;

@ApplicationScoped
public class PixPaymentService implements PaymentService {

    @Override
    public PaymentType supports() {
        return PaymentType.PIX;
    }

    @Override
    public String doPyament() {
        return "Processing PIX payment...";
    }
}
