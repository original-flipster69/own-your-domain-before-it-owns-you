package com.originalflipster.pizza.delivery;

import java.time.Instant;

record TimeWindow(Instant earliest, Instant latest) {
  public boolean within(Instant time) {
    return !time.isBefore(earliest) && !time.isAfter(latest);
  }
}
