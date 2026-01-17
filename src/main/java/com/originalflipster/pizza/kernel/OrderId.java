package com.originalflipster.pizza.kernel;

import java.util.UUID;

public record OrderId(String value) {

  public static OrderId get() {
    return new OrderId(UUID.randomUUID().toString());
  }
}
