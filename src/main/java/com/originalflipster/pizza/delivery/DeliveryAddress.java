package com.originalflipster.pizza.delivery;

public record DeliveryAddress(
    String street, String postalCode, String city, String country, String instructions) {}
