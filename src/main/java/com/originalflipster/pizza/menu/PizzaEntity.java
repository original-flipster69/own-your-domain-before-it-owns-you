package com.originalflipster.pizza.menu;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity(name = "pizzas")
public class PizzaEntity {

  @Id private Integer id;

  public Integer getId() {
    return id;
  }

  public void setId(Integer id) {
    this.id = id;
  }
}
