package com.originalflipster.pizza.kitchen;

import com.originalflipster.pizza.kernel.OrderId;
import com.originalflipster.pizza.kernel.event.OrderPaidEvent;
import com.originalflipster.pizza.kernel.event.PizzaBakingFinishedEvent;
import com.originalflipster.pizza.kernel.event.PizzaBakingStartedEvent;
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
