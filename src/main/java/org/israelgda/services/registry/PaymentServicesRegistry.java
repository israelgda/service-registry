package org.israelgda.services.registry;

import io.quarkus.arc.All;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.israelgda.commons.PaymentMethod;
import org.israelgda.services.PaymentService;

import java.util.List;
import java.util.Map;
import java.util.function.Function;

import static java.util.stream.Collectors.toMap;

@ApplicationScoped
public class PaymentServicesRegistry {

    private final Map<PaymentMethod, PaymentService> paymentServices;

    @Inject
    public PaymentServicesRegistry(@All List<PaymentService> paymentServices) {
        this.paymentServices = paymentServices
                .stream()
                .collect(
                        toMap(
                                PaymentService::supports,
                                Function.identity()
                        )
                );
    }

    public PaymentService getPaymentServiceByMethod(PaymentMethod paymentMethod) {
        return paymentServices.get(paymentMethod);
    }
}
