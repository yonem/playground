package jp.ne.yonem.restful.infrastructure.lesson2.state;

import java.util.Objects;

/** 下書き状態（Draft）を表す具象Stateです。キャンセル可能で、キャンセル後に確定済へ遷移します。 */
public class DraftOrderState implements OrderState {

  @Override
  public String getStateName() {
    return "DRAFT";
  }

  @Override
  public String cancel(OrderContext context) {
    var safeContext = Objects.requireNonNull(context, "context must not be null");
    safeContext.setState(new CancelledOrderState());
    return "CANCELLED_FROM_DRAFT: Order[%s]".formatted(safeContext.getOrderId());
  }
}
