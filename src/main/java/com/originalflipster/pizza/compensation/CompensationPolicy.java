package com.originalflipster.pizza.compensation;

import com.originalflipster.pizza.delivery.FailureReason;

sealed interface CompensationPolicy permits DefaultCompensationPolicy {

  CompensationDecision evaluate(FailureReason reason);
}

final class DefaultCompensationPolicy implements CompensationPolicy {

  @Override
  public CompensationDecision evaluate(FailureReason reason) {
    return switch (reason) {
      case CUSTOMER_NOT_AVAILABLE -> new CompensationDecision(false, true, false, "Retry once");
      case ADDRESS_INVALID -> new CompensationDecision(true, false, false, "Refund");
      case STORE_DELAY -> new CompensationDecision(true, false, true, "Refund + voucher");
      default -> new CompensationDecision(true, false, false, "Refund");
    };
  }
}
