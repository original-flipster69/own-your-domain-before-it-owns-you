package com.originalflipster.pizza;

import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;
import org.springframework.modulith.docs.Documenter;

class ArchitectureTest {

  @Test
  void shouldHaveIndependentModules() {
    ApplicationModules modules = ApplicationModules.of(Application.class, info -> true);
    new Documenter(modules).writeModulesAsPlantUml().writeIndividualModulesAsPlantUml();
    modules.verify();
  }
}
