package com.originalflipster.pizza.payment;

import com.originalflipster.pizza.kernel.Money;
import com.originalflipster.pizza.kernel.OrderId;

class Payment {

  private final PaymentId id;
  private final OrderId orderId;
  private Money amount;
  private Status status;

  Payment(PaymentId id, OrderId orderId) {
    this.id = id;
    this.orderId = orderId;
  }

  void refund(Money refundAmount) {
    if (status != Status.CAPTURED) {
      throw new IllegalStateException("Cannot refund");
    }
    status = Status.REFUNDED;
  }

  PaymentEntity toEntity() {
    return new PaymentEntity();
  }

  static Payment fromEntity(PaymentEntity entity) {
    return new Payment(entity.getId(), entity.getOrderId());
  }
}
