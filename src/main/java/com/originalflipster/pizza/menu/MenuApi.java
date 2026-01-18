package com.originalflipster.pizza.menu;

import jakarta.websocket.server.PathParam;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Validated
@RestController
@RequestMapping("menu")
class MenuApi {

  private final MenuService service;

  MenuApi(MenuService service) {
    this.service = service;
  }

  @GetMapping
  MenuDto getMenuOverview() {
    return service.getMenuOverview();
  }

  @GetMapping("/{id}")
  MenuItem getItemDetails(@PathParam("id") int id) {
    return service.getItemDetails(id);
  }

  @PutMapping("/{id}/availability")
  void updateAvailability(@PathParam("id") int id, boolean request) {
    service.updateAvailability(id, request);
  }
}
