package jp.ne.yonem.restful.infrastructure.lesson2.state;

import java.util.Objects;
import lombok.Getter;

/** 現在の状態を保持し、状態に応じた振る舞いを委譲する文脈クラス（Context）です。 */
@Getter
public class OrderContext {

  private final String orderId;
  private OrderState currentState;

  public OrderContext(String orderId, OrderState initialState) {
    this.orderId = Objects.requireNonNull(orderId, "orderId must not be null");
    this.currentState = Objects.requireNonNull(initialState, "initialState must not be null");
  }

  public void setState(OrderState nextState) {
    this.currentState = Objects.requireNonNull(nextState, "nextState must not be null");
  }

  public String requestCancel() {
    return currentState.cancel(this);
  }
}
