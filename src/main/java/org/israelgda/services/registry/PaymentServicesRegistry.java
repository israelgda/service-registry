package org.israelgda.services.registry;

import jakarta.enterprise.context.ApplicationScoped;
import org.israelgda.commons.PaymentMethod;
import org.israelgda.services.PaymentService;

import java.util.List;
import java.util.Map;
import java.util.function.Function;

import static java.util.stream.Collectors.toMap;

@ApplicationScoped
public class PaymentServicesRegistry {

    private Map<PaymentMethod, PaymentService> paymentServices;

    public PaymentServicesRegistry(List<PaymentService> paymentServices) {
        this.paymentServices = paymentServices
                .stream()
                .collect(
                        toMap(
                                PaymentService::supports,
                                Function.identity()
                        )
                );
    }

    public PaymentService getPaymentService(PaymentMethod paymentMethod) {
        return paymentServices.get(paymentMethod);
    }
}
