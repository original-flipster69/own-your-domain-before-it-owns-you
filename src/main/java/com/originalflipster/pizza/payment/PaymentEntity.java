package com.originalflipster.pizza.payment;

import com.originalflipster.pizza.kernel.OrderId;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
class PaymentEntity {

  @Id private PaymentId id;

  @Column private OrderId orderId;

  public OrderId getOrderId() {
    return orderId;
  }

  public void setOrderId(OrderId orderId) {
    this.orderId = orderId;
  }

  public PaymentId getId() {
    return id;
  }

  public void setId(PaymentId id) {
    this.id = id;
  }
}
