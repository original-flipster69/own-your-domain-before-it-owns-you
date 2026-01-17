package com.originalflipster.pizza.order;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
class OrderService {

  private final OrderRepository repository;

  OrderService(OrderRepository repository) {
    this.repository = repository;
  }

  Order start() {
    var order = Order.init();
    repository.save(order.toEntity());
    return order;
  }

  void addItem(Order order, OrderedPizza item, int quantity) {
    order.addItem(item);
    repository.save(order.toEntity());
  }

  void cancel() {}

  void send() {}

  void submit() {}
}
