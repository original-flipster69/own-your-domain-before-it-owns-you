package com.originalflipster.pizza.livestream;

import com.originalflipster.pizza.kernel.OrderId;
import com.originalflipster.pizza.kernel.event.PizzaBakingFinishedEvent;
import com.originalflipster.pizza.kernel.event.PizzaBakingStartedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Transactional
@Service
class StreamService {

  private void start(OrderId orderId) {}

  private void end(OrderId orderId) {}

  @EventListener
  void onPizzaBakingStarted(PizzaBakingStartedEvent event) {
    start(event.orderId());
  }

  @EventListener
  void onPizzaBakingFinished(PizzaBakingFinishedEvent event) {
    end(event.orderId());
  }
}
