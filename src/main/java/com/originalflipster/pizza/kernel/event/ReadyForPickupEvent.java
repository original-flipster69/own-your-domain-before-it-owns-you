package com.originalflipster.pizza.kernel.event;

import com.originalflipster.pizza.kernel.OrderId;
import java.time.Instant;

public record ReadyForPickupEvent(OrderId orderId, Instant readyAt) {}
