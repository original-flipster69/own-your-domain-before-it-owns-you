package com.originalflipster.pizza.menu;

import com.originalflipster.pizza.kernel.Currency;
import com.originalflipster.pizza.kernel.Money;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Transactional
@Service
class MenuService {

  private final PizzaRepository repo;

  public MenuService(PizzaRepository repo) {
    this.repo = repo;
  }

  MenuDto getMenuOverview() {
    var res = repo.findAll();
    return new MenuDto(
        List.of(
            new Group(
                Category.PIZZA,
                List.of(
                    new MenuItem(
                        res.get(0).getId(), "name", new Money(BigDecimal.ONE, Currency.EURO))))));
  }

  MenuItem getItemDetails() {
    return null;
  }

  void updateAvailability(int id, boolean available) {}
}
