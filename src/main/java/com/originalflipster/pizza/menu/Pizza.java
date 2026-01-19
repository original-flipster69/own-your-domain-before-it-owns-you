package com.originalflipster.pizza.menu;

import com.originalflipster.pizza.commons.Money;

class Pizza {

  private final int id;
  private final String name;
  private final String description;
  private final Category category;
  private final Money price;
  private boolean available;

  Pizza(
      int id, String name, String description, Category category, Money price, boolean available) {
    this.id = id;
    this.name = name;
    this.description = description;
    this.category = category;
    this.price = price;
    this.available = available;
  }

  Category getCategory() {
    return category;
  }

  void setAvailable(boolean available) {
    this.available = available;
  }

  MenuItem toItem() {
    return new MenuItem(id, name, price);
  }

  static Pizza fromEntity(PizzaEntity e) {
    return new Pizza(
        e.getId(),
        e.getName(),
        e.getDescription(),
        e.getCategory(),
        new Money(e.getPriceAmount(), e.getPriceCurrency()),
        e.isAvailable());
  }
}
