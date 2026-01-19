package com.originalflipster.pizza.order;

import static com.originalflipster.pizza.order.Order.State.OPEN;

import com.originalflipster.pizza.commons.OrderId;
import java.util.HashSet;
import java.util.Set;

final class Order {

  private final OrderId id;
  private final State state;
  private final Set<OrderedPizza> entries = new HashSet();

  private Order(OrderId id, State state) {
    this.id = id;
    this.state = state;
  }

  void addItem(OrderedPizza entry) {
    requireStillOpen();
    entries.add(entry);
  }

  OrderEntity toEntity() {
    return new OrderEntity();
  }

  private void requireStillOpen() {
    if (state.compareTo(State.IN_THE_MAKING) >= 0) {
      throw new IllegalStateException("changing order only allowed when not yet in the making");
    }
  }

  static Order init() {
    return new Order(OrderId.get(), OPEN);
  }

  enum State implements Comparable<State> {
    OPEN,
    IN_THE_MAKING,
    READY,
  }
}
