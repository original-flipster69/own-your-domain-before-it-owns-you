package com.originalflipster.pizza.payment;

import com.originalflipster.pizza.kernel.event.RefundRequestedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
class PaymentService {

  private final PaymentRepo repo;

  PaymentService(PaymentRepo repo) {
    this.repo = repo;
  }

  @EventListener
  public void onRefundRequested(RefundRequestedEvent event) {
    Payment payment =
        Payment.fromEntity(
            repo.findByOrderId(event.orderId())
                .orElseThrow(() -> new IllegalArgumentException("payment not found")));
    payment.refund(event.amount());
    repo.save(payment.toEntity());
  }
}
