package com.originalflipster.pizza.delivery;

import com.originalflipster.pizza.kernel.FailureReason;
import com.originalflipster.pizza.kernel.OrderId;

public record DeliveryFailedEvent(DeliveryId deliveryId, OrderId orderId, FailureReason reason) {}
