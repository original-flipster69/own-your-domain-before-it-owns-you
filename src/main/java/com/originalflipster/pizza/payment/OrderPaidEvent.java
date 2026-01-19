package com.originalflipster.pizza.payment;

import com.originalflipster.pizza.commons.OrderId;

public record OrderPaidEvent(OrderId orderId) {}
