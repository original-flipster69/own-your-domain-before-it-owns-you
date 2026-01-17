package com.originalflipster.pizza.menu;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
interface PizzaRepository extends JpaRepository<PizzaEntity, Integer> {}
