package com.originalflipster.pizza.compensation;

record CompensationDecision(
    boolean refund, boolean retryDelivery, boolean issueVoucher, String reason) {}
