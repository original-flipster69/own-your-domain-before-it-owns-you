package com.originalflipster.pizza.menu;

import java.util.NoSuchElementException;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Transactional
@Service
class MenuService {

  private final PizzaRepository repo;

  MenuService(PizzaRepository repo) {
    this.repo = repo;
  }

  @Transactional(readOnly = true)
  MenuDto getMenuOverview() {

    var pizzas = repo.findByAvailableTrue().stream().map(Pizza::fromEntity).toList();

    var grouped = pizzas.stream().collect(Collectors.groupingBy(Pizza::getCategory));

    var groups =
        grouped.entrySet().stream()
            .map(e -> new Group(e.getKey(), e.getValue().stream().map(p -> p.toItem()).toList()))
            .toList();

    return new MenuDto(groups);
  }

  @Transactional(readOnly = true)
  MenuItem getItemDetails(int id) {

    var pizza =
        repo.findById(id)
            .map(Pizza::fromEntity)
            .orElseThrow(() -> new NoSuchElementException("Pizza not found"));

    return pizza.toItem();
  }

  void updateAvailability(int id, boolean available) {

    var entity = repo.findById(id).orElseThrow(() -> new NoSuchElementException("Pizza not found"));

    entity.setAvailable(available);
  }
}
