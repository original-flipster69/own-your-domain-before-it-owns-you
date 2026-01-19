package com.originalflipster.pizza.payment;

import java.util.UUID;

public record PaymentId(String value) {

  public static PaymentId get() {
    return new PaymentId(UUID.randomUUID().toString());
  }

  public static PaymentId of(String value) {
    return new PaymentId(UUID.fromString(value).toString());
  }
}
