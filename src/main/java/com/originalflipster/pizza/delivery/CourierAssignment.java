package com.originalflipster.pizza.delivery;

record CourierAssignment(String courierId, String provider // internal, UberEats, Wolt, etc.
    ) {}
