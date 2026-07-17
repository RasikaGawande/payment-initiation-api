package com.novabank.payments;
record PaymentRequest(String id, String debitAccount, String creditAccount, double amount, String currency) { }
