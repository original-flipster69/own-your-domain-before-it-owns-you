package com.originalflipster.pizza.payment;

import com.originalflipster.pizza.commons.OrderId;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

interface PaymentRepo extends JpaRepository<PaymentEntity, String> {

  Optional<PaymentEntity> findByOrderId(OrderId orderId);
}
