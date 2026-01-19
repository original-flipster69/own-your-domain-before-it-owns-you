package com.originalflipster.pizza.compensation;

import com.originalflipster.pizza.delivery.FailureReason;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
class CompensationService {

  private final CompensationPolicy policy;
  private final ApplicationEventPublisher publisher;

  CompensationService(CompensationPolicy policy, ApplicationEventPublisher publisher) {
    this.policy = policy;
    this.publisher = publisher;
  }

  public CompensationDecision decide(FailureReason reason) {
    return policy.evaluate(reason);
  }
}
