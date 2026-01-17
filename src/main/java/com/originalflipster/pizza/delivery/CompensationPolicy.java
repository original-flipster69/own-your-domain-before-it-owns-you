package com.originalflipster.pizza.delivery;

import com.originalflipster.pizza.kernel.FailureReason;

sealed interface CompensationPolicy permits DefaultPolicy {

  Compensation decide(FailureReason reason, Fulfillment fulfillment);
}

final class DefaultPolicy implements CompensationPolicy {

  @Override
  public Compensation decide(FailureReason reason, Fulfillment fulfillment) {
    return null;
  }
}
