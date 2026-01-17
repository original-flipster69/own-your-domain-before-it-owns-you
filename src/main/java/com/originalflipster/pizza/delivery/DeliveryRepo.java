package com.originalflipster.pizza.delivery;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

interface DeliveryRepo extends JpaRepository<DeliveryEntity, String> {

  Optional<DeliveryEntity> findByOrderId(String orderId);
}
