package com.originalflipster.pizza.commons;

import java.math.BigDecimal;

public record Money(BigDecimal amount, Currency currency) {

  public Money add(Money other) {
    requireSameCurrency(other);
    return new Money(amount.add(other.amount), currency);
  }

  public Money times(int factor) {
    return new Money(amount.multiply(BigDecimal.valueOf(factor)), currency);
  }

  public Money diff(Money other) {
    requireSameCurrency(other);
    return new Money(amount.subtract(other.amount), currency);
  }

  public boolean same(Money other) {
    requireSameCurrency(other);
    return amount.compareTo(other.amount) == 0;
  }

  private void requireSameCurrency(Money other) {
    if (currency != other.currency) {
      throw new IllegalArgumentException("Currency mismatch");
    }
  }

  public static Money zero(Currency currency) {
    return new Money(BigDecimal.ZERO, currency);
  }

  public static Money euro(BigDecimal amount) {
    return new Money(amount, Currency.EURO);
  }

  public static Money dollar(BigDecimal amount) {
    return new Money(amount, Currency.DOLLAR);
  }

  public static Money yen(BigDecimal amount) {
    return new Money(amount, Currency.YEN);
  }
}
