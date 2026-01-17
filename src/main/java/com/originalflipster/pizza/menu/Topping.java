package com.originalflipster.pizza.menu;

import java.math.BigDecimal;

enum Topping {
  PINEAPPLE("Pineapple", BigDecimal.valueOf(2.4)),
  PLANT_BASED_CHICKEN("Planted Chicken", BigDecimal.valueOf(3.4)),
  EXTRA_CHEESE("Extra Cheese (Mozz)", BigDecimal.valueOf(4.4)),
  BBQ("Barbecue Sauce", BigDecimal.valueOf(1.4)),
  GARLIC("Garlic (1kg)", BigDecimal.valueOf(1.4)),
  ONIONS("Onions", BigDecimal.valueOf(1.8)),
  CORN("Corn", BigDecimal.valueOf(2)),
  SHROOMS("Mushrooms", BigDecimal.valueOf(2.8)),
  VEGAN_SALAMI("Vegan Salami", BigDecimal.valueOf(3.4)),
  ARTICHOKES("Artichokes", BigDecimal.valueOf(3)),
  ;

  private final String name;
  private final BigDecimal price;

  Topping(String name, BigDecimal price) {
    this.name = name;
    this.price = price;
  }
}
