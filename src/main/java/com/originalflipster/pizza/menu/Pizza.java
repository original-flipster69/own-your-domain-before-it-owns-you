package com.originalflipster.pizza.menu;

import com.originalflipster.pizza.kernel.Size;

class Pizza {

  private final String name;
  private final Size size;
  private final boolean napoli;
  private final boolean glutenfree;
  private final boolean vegan;

  public Pizza(String name, Size size, boolean napoli, boolean glutenfree, boolean vegan) {
    this.name = name;
    this.size = size;
    this.napoli = napoli;
    this.glutenfree = glutenfree;
    this.vegan = vegan;
  }
}
