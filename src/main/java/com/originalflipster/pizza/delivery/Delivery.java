package com.originalflipster.pizza.delivery;

import com.originalflipster.pizza.kernel.FailureReason;
import com.originalflipster.pizza.kernel.OrderId;
import java.time.Instant;

class Delivery {

  private final DeliveryId id;
  private final OrderId orderId;
  private final Fulfillment fulfillment;

  private State state;
  private CourierAssignment courier;
  private Instant lastUpdated;

  public Delivery(DeliveryId id, OrderId orderId, Fulfillment fulfillment) {
    this.id = id;
    this.orderId = orderId;
    this.fulfillment = fulfillment;
    this.state = State.CREATED;
    this.lastUpdated = Instant.now();
  }

  public void assignCourier(CourierAssignment courier) {
    require(state == State.CREATED);
    this.courier = courier;
    this.state = State.ASSIGNED;
  }

  public void markPickedUp() {
    require(state == State.ASSIGNED);
    this.state = State.IN_TRANSIT;
  }

  public void markCompleted() {
    this.state = fulfillment.type() == FulfillmentType.PICKUP ? State.COLLECTED : State.DELIVERED;
  }

  public void fail(FailureReason reason) {
    this.state = State.FAILED;
  }

  void require(boolean condition) {
    if (!condition) {
      throw new IllegalStateException("illegal state encountered");
    }
  }

  DeliveryEntity toEntity() {
    return new DeliveryEntity();
  }

  DeliveryFailedEvent failedEvent(FailureReason reason) {
    return new DeliveryFailedEvent(id, orderId, reason);
  }

  static Delivery fromEntity(DeliveryEntity entity) {
    return null;
  }
}
