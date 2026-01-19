package com.originalflipster.pizza.kernel.event;

import com.originalflipster.pizza.kernel.OrderId;

public record OrderPaidEvent(OrderId orderId) {}
