package com.originalflipster.pizza.kernel.event;

import com.originalflipster.pizza.kernel.OrderId;
import java.time.Instant;

public record PizzaBakingFinishedEvent(OrderId orderId, Instant finishedAt) {}
