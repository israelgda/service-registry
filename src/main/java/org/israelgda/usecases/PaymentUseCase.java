package org.israelgda.usecases;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.israelgda.commons.Payment;
import org.israelgda.services.registry.PaymentServicesRegistry;

@ApplicationScoped
public class PaymentUseCase {

    @Inject
    PaymentServicesRegistry paymentServicesRegistry;

    public String proccessPayment(Payment payment) {
        return paymentServicesRegistry
                .getPaymentServiceByMethod(payment.paymentMethod())
                .doPayment(payment);
    }
}
