package com.originalflipster.pizza.order;

import com.originalflipster.pizza.kernel.Money;
import com.originalflipster.pizza.kernel.Size;
import java.util.Set;

class OrderedPizza {

  private final String name;
  private final Size size;
  private final boolean napoli;
  private final boolean glutenfree;
  private final boolean vegan;
  private final Money price;
  private final Set<ChosenTopping> extraToppings;
  private final int quantity;

  OrderedPizza(
      String name,
      Size size,
      boolean napoli,
      boolean glutenfree,
      boolean vegan,
      Money price,
      Set<ChosenTopping> extraToppings,
      int quantity) {
    this.name = name;
    this.size = size;
    this.napoli = napoli;
    this.glutenfree = glutenfree;
    this.vegan = vegan;
    this.price = price;
    this.extraToppings = extraToppings;
    this.quantity = quantity;
  }

  Money total() {
    return price
        .add(
            extraToppings.stream()
                .map(ChosenTopping::price)
                .reduce(Money.zero(price.currency()), Money::add))
        .times(quantity);
  }
}
