package com.novabank.payments;
import java.util.ArrayList;
import java.util.List;
class PaymentEventPublisher { private final List<String> events = new ArrayList<>(); void publish(String event) { events.add(event); } int eventCount() { return events.size(); } }
