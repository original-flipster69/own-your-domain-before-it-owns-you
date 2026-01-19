package com.originalflipster.pizza.menu;

import com.originalflipster.pizza.commons.Currency;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import java.math.BigDecimal;

@Entity(name = "pizzas")
class PizzaEntity {

  @Id @GeneratedValue private int id;

  String getName() {
    return name;
  }

  String getDescription() {
    return description;
  }

  Category getCategory() {
    return category;
  }

  BigDecimal getPriceAmount() {
    return priceAmount;
  }

  Currency getPriceCurrency() {
    return priceCurrency;
  }

  boolean isAvailable() {
    return available;
  }

  private String name;
  private String description;

  @Enumerated(EnumType.STRING)
  private Category category;

  private BigDecimal priceAmount;

  @Enumerated(EnumType.STRING)
  private Currency priceCurrency;

  private boolean available;

  Integer getId() {
    return id;
  }

  void setId(Integer id) {
    this.id = id;
  }

  void setAvailable(boolean available) {
    this.available = available;
  }
}
