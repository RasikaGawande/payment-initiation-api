package com.novabank.payments;
class PaymentLog { private final StringBuilder entries = new StringBuilder(); void info(String m) { entries.append("2026-07-17T09:01:12Z INFO payment-initiation-api payment-302 ").append(m).append('\n'); } String entries() { return entries.toString(); } }
