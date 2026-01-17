package com.originalflipster.pizza.delivery;

sealed interface Fulfillment permits DeliveryFulfillment, PickupFulfillment {

  FulfillmentType type();
}

final class PickupFulfillment implements Fulfillment {

  private final TimeWindow timeWindow;

  public PickupFulfillment(TimeWindow timeWindow) {
    this.timeWindow = timeWindow;
  }

  @Override
  public FulfillmentType type() {
    return FulfillmentType.PICKUP;
  }
}

final class DeliveryFulfillment implements Fulfillment {

  private final DeliveryAddress address;
  private final TimeWindow timeWindow;

  public DeliveryFulfillment(DeliveryAddress address, TimeWindow timeWindow) {
    this.address = address;
    this.timeWindow = timeWindow;
  }

  @Override
  public FulfillmentType type() {
    return FulfillmentType.DELIVERY;
  }
}
