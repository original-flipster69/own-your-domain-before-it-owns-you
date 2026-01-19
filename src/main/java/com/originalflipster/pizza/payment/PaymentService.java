package com.originalflipster.pizza.payment;

import com.originalflipster.pizza.kernel.Money;
import com.originalflipster.pizza.kernel.OrderId;
import com.originalflipster.pizza.kernel.event.OrderPaidEvent;
import com.originalflipster.pizza.kernel.event.RefundRequestedEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
class PaymentService {

  private final PaymentRepo repo;
  private final ApplicationEventPublisher publisher;

  PaymentService(PaymentRepo repo, ApplicationEventPublisher publisher) {
    this.repo = repo;
    this.publisher = publisher;
  }

  void authorize(OrderId orderId, Money amount) {
    var payment = Payment.open(orderId, amount);
    //call external provider service
    payment.authorize();
    repo.save(payment.toEntity());

    publisher.publishEvent(new OrderPaidEvent(orderId));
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
