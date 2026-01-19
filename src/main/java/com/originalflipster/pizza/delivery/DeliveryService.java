package com.originalflipster.pizza.delivery;

import com.originalflipster.pizza.kernel.FailureReason;
import com.originalflipster.pizza.kernel.OrderId;
import com.originalflipster.pizza.kernel.event.DeliveryCreatedEvent;
import com.originalflipster.pizza.kernel.event.OrderPaidEvent;
import com.originalflipster.pizza.kernel.event.ReadyForPickupEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Transactional
@Service
class DeliveryService {

  private final DeliveryRepo repo;
  private final ApplicationEventPublisher publisher;

  DeliveryService(DeliveryRepo repo, ApplicationEventPublisher publisher) {
    this.repo = repo;
    this.publisher = publisher;
  }

  public Delivery createForOrder(OrderId orderId, Fulfillment fulfillment) {
    Delivery delivery = new Delivery(new DeliveryId(""), orderId, fulfillment);
    repo.save(delivery.toEntity());
    return delivery;
  }

  public void fail(DeliveryId id, FailureReason reason) {
    var delivery =
        Delivery.fromEntity(
            repo.findById(id.value())
                .orElseThrow(() -> new IllegalArgumentException("delivery not found")));
    delivery.fail(reason);
    publisher.publishEvent(delivery.failedEvent(reason));
  }

  @EventListener
  public void onOrderReady(ReadyForPickupEvent event) {
    Delivery delivery =
        Delivery.fromEntity(
            repo.findByOrderId(event.orderId().value())
                .orElseThrow(() -> new IllegalArgumentException("delivery for order not found")));
    //    delivery.assignCourier(findCourier());
    repo.save(delivery.toEntity());
  }

  @EventListener
  void onOrderPaid(OrderPaidEvent event) {
    //create new delivery

    publisher.publishEvent(new DeliveryCreatedEvent());
  }
}
