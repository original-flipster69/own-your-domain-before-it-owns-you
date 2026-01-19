package com.originalflipster.pizza.commons;

public enum Currency {
  EURO("€"),
  DOLLAR("$"),
  YEN("¥"),
  ;

  private final String symbol;

  Currency(String symbol) {
    this.symbol = symbol;
  }
}
