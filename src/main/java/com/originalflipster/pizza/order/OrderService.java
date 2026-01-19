package com.originalflipster.pizza.order;

import com.originalflipster.pizza.commons.OrderId;
import com.originalflipster.pizza.payment.OrderPaidEvent;
import org.hibernate.validator.internal.constraintvalidators.bv.time.pastorpresent.PastOrPresentValidatorForCalendar;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
class OrderService {

  private final OrderRepository repository;
  private final ApplicationEventPublisher publisher;
  private final PastOrPresentValidatorForCalendar pastOrPresentValidatorForCalendar;

  OrderService(OrderRepository repository, ApplicationEventPublisher publisher,
               PastOrPresentValidatorForCalendar pastOrPresentValidatorForCalendar) {
    this.repository = repository;
    this.publisher = publisher;
    this.pastOrPresentValidatorForCalendar = pastOrPresentValidatorForCalendar;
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

  @EventListener
  void onOrderPaid(OrderPaidEvent event) {
    publisher.publishEvent(new OrderOpenEvent());
  }

  void submit(OrderId orderId) {
    publisher.publishEvent(new OrderOpenEvent());
  }
}
