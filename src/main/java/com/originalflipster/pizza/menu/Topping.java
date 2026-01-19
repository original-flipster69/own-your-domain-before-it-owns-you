package com.originalflipster.pizza.menu;

import com.originalflipster.pizza.commons.Money;
import java.math.BigDecimal;

enum Topping {
  PINEAPPLE("Pineapple", Money.euro(BigDecimal.valueOf(2.4))),
  PLANT_BASED_CHICKEN("Planted Chicken", Money.euro(BigDecimal.valueOf(3.4))),
  EXTRA_CHEESE("Extra Cheese (Mozz)", Money.euro(BigDecimal.valueOf(4.4))),
  BBQ("Barbecue Sauce", Money.euro(BigDecimal.valueOf(1.4))),
  GARLIC("Garlic (1kg)", Money.euro(BigDecimal.valueOf(1.4))),
  ONIONS("Onions", Money.euro(BigDecimal.valueOf(1.8))),
  CORN("Corn", Money.euro(BigDecimal.valueOf(2))),
  SHROOMS("Mushrooms", Money.euro(BigDecimal.valueOf(2.8))),
  VEGAN_SALAMI("Vegan Salami", Money.euro(BigDecimal.valueOf(3.4))),
  ARTICHOKES("Artichokes", Money.euro(BigDecimal.valueOf(3))),
  ;

  private final String name;
  private final Money price;

  Topping(String name, Money price) {
    this.name = name;
    this.price = price;
  }
}
