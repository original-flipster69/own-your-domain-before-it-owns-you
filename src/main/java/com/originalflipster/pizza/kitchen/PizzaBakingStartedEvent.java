package com.originalflipster.pizza.kitchen;

import com.originalflipster.pizza.commons.OrderId;
import java.time.Instant;

public record PizzaBakingStartedEvent(OrderId orderId, Instant startedAt) {}
