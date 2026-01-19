package com.originalflipster.pizza.kitchen;

import com.originalflipster.pizza.commons.OrderId;
import com.originalflipster.pizza.payment.OrderPaidEvent;
import java.time.Instant;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
class KitchenService {

  private final ApplicationEventPublisher publisher;

  KitchenService(ApplicationEventPublisher publisher) {
    this.publisher = publisher;
  }

  void startBaking(OrderId orderId) {
    publisher.publishEvent(new PizzaBakingStartedEvent(orderId, Instant.now()));
  }

  void finishBaking(OrderId orderId) {
    publisher.publishEvent(
        new PizzaBakingFinishedEvent(orderId, Instant.now()));
  }

  @EventListener
  void onOrderPaid(OrderPaidEvent event) {

  }
}
