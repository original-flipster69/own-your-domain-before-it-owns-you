package com.originalflipster.pizza.menu;

import com.originalflipster.pizza.commons.Money;
import java.util.List;

record MenuDto(List<Group> groups) {}

enum Category {
  PIZZA,
  SPECIAL_PIZZA,
  DOLCE,
  PARTY_PIZZA
}

record Group(Category category, List<MenuItem> items) {}

record MenuItem(int nr, String name, Money price) {}
