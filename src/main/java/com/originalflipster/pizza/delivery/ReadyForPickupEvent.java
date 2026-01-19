package com.originalflipster.pizza.delivery;

import com.originalflipster.pizza.commons.OrderId;
import java.time.Instant;

public record ReadyForPickupEvent(OrderId orderId, Instant readyAt) {}
