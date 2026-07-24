package org.israelgda.resources;

import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.israelgda.commons.Payment;
import org.israelgda.usecases.PaymentUseCase;

@Path("/payment")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PaymentResource {

    @Inject
    PaymentUseCase paymentUseCase;

    @GET
    public String doPayment(Payment payment) {
        return paymentUseCase
                .proccessPayment(payment);
    }
}
