package com.originalflipster.pizza.livestream;

import com.originalflipster.pizza.commons.OrderId;

class StreamSession {

  private final StreamSessionId id;
  private final OrderId orderId;
  private StreamStatus status;

  public StreamSession(StreamSessionId id, OrderId orderId) {
    this.id = id;
    this.orderId = orderId;
    this.status = StreamStatus.CREATED;
  }

  public void start() {
    status = StreamStatus.LIVE;
  }

  public void end() {
    status = StreamStatus.ENDED;
  }
}
