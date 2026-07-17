package com.novabank.payments;
class PaymentInitiationService {
    private final PaymentEventPublisher publisher; private final PaymentLog log;
    PaymentInitiationService(PaymentEventPublisher publisher, PaymentLog log) { this.publisher = publisher; this.log = log; }
    Payment initiate(PaymentRequest request) {
        if (request.amount() <= 0 || !"INR".equals(request.currency())) throw new IllegalArgumentException("Unsupported payment");
        log.info("Accepted transfer payment_id=" + request.id() + " amount=" + request.amount() + " currency=" + request.currency());
        publisher.publish("payment.validation.request:" + request.id()); log.info("Published payment.validation.request correlation_id=" + request.id());
        return new Payment(request.id(), "PENDING_VALIDATION");
    }
}
