package com.originalflipster.pizza.order;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity(name = "orders")
public class OrderEntity {

  @Id private int id;
}
