package com.originalflipster.pizza.payment;

import com.originalflipster.pizza.commons.Money;
import com.originalflipster.pizza.commons.OrderId;

public record RefundRequestedEvent(OrderId orderId, Money amount, String reason) {}
