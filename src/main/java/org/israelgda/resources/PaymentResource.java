package org.israelgda.resources;

import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.israelgda.commons.PaymentDto;
import org.israelgda.usecases.PaymentUseCase;

@Path("/payment")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PaymentResource {

    @Inject
    PaymentUseCase paymentUseCase;

    @POST
    public Response doPayment(PaymentDto payment) {
        return Response
                .ok(paymentUseCase.proccessPayment(payment.toPayment()))
                .build();
    }
}
