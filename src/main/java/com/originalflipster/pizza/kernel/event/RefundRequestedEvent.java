package com.originalflipster.pizza.kernel.event;

import com.originalflipster.pizza.kernel.Money;
import com.originalflipster.pizza.kernel.OrderId;

public record RefundRequestedEvent(OrderId orderId, Money amount, String reason) {}
