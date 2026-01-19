package com.originalflipster.pizza.delivery;

import com.originalflipster.pizza.commons.OrderId;

public record DeliveryFailedEvent(DeliveryId deliveryId, OrderId orderId, FailureReason reason) {}
