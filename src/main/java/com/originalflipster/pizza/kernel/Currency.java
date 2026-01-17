package com.originalflipster.pizza.kernel;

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
