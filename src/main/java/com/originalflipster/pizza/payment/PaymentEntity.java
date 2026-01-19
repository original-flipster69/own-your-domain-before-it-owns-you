package com.originalflipster.pizza.payment;

import com.originalflipster.pizza.commons.Currency;
import com.originalflipster.pizza.commons.Money;
import com.originalflipster.pizza.commons.OrderId;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import java.math.BigDecimal;

@Entity
class PaymentEntity {

  @Id
  private String id;

  @Column
  private String orderId;

  @Column
  @Enumerated
  private BigDecimal priceAmount;

  @Column
  @Enumerated(EnumType.STRING)
  private Currency priceCurrency;

  @Column
  @Enumerated(EnumType.STRING)
  private Status status;

   String getOrderId() {
    return orderId;
  }

   void setOrderId(OrderId orderId) {
    this.orderId = orderId.value();
  }

  String getId() {
    return id;
  }

  void setId(PaymentId id) {
    this.id = id.value();
  }

  Money getPrice() {
    return new Money(priceAmount, priceCurrency);
  }

  void setPrice(Money price) {
    this.priceAmount = price.amount();
    this.priceCurrency = price.currency();
  }

  Status getStatus() {
     return status;
  }

  void setStatus(Status status) {
     this.status = status;
  }
}
