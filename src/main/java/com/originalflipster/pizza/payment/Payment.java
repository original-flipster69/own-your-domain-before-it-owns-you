package com.originalflipster.pizza.payment;

import com.originalflipster.pizza.commons.Money;
import com.originalflipster.pizza.commons.OrderId;

class Payment {

  private final PaymentId id;
  private final OrderId orderId;
  private Money amount;
  private Status status;

  private Payment(PaymentId id, OrderId orderId, Money amount, Status status) {
    this.id = id;
    this.orderId = orderId;
    this.status = status;
  }

  void authorize() {
    status = Status.AUTHORIZED;
  }

  void refund(Money refundAmount) {
    if (status != Status.AUTHORIZED) {
      throw new IllegalStateException("Cannot refund");
    }
    status = Status.REFUNDED;
  }

  PaymentEntity toEntity() {
    return new PaymentEntity();
  }

  static Payment fromEntity(PaymentEntity entity) {
    return new Payment(PaymentId.of(entity.getId()), OrderId.of(entity.getOrderId()), entity.getPrice(), entity.getStatus());
  }

  static Payment open(OrderId orderId, Money amount) {
    return new Payment(PaymentId.get(), orderId, amount, Status.OPEN);
  }
}
