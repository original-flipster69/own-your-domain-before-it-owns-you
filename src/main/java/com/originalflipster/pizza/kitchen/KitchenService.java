package com.originalflipster.pizza.kitchen;

import com.originalflipster.pizza.kernel.OrderId;
import com.originalflipster.pizza.kernel.event.PizzaBakingStartedEvent;
import java.time.Instant;
import org.springframework.context.ApplicationEventPublisher;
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
}
