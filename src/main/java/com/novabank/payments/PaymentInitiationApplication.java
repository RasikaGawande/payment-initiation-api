package com.novabank.payments;

import java.nio.file.Files;
import java.nio.file.Path;

public class PaymentInitiationApplication {
    public static void main(String[] args) throws Exception {
        PaymentLog log = new PaymentLog();
        PaymentEventPublisher publisher = new PaymentEventPublisher();
        PaymentInitiationService service = new PaymentInitiationService(publisher, log);
        Payment payment = service.initiate(new PaymentRequest("PAY-90021", "ACC-44321", "ACC-10001", 1250.00, "INR"));
        log.info("Payment accepted status=" + payment.status() + " published_events=" + publisher.eventCount());
        Files.createDirectories(Path.of("logs")); Files.writeString(Path.of("logs/payment-initiation-api.log"), log.entries()); System.out.print(log.entries());
    }
}
