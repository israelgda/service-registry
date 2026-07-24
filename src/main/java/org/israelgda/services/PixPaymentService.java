package org.israelgda.services;


import jakarta.enterprise.context.ApplicationScoped;
import org.israelgda.commons.PaymentMethod;

@ApplicationScoped
public class PixPaymentService implements PaymentService {

    @Override
    public PaymentMethod supports() {
        return PaymentMethod.PIX;
    }

    @Override
    public String doPyament() {
        return "Processing PIX payment...";
    }
}
