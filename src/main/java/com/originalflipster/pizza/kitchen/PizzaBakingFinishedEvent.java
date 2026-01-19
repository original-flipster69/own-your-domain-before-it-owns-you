package com.originalflipster.pizza.kitchen;

import com.originalflipster.pizza.commons.OrderId;
import java.time.Instant;

public record PizzaBakingFinishedEvent(OrderId orderId, Instant finishedAt) {}
