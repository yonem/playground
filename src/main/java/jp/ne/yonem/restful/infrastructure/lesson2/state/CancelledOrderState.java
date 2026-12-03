package jp.ne.yonem.restful.infrastructure.lesson2.state;

import java.util.Objects;

/** キャンセル済状態（Cancelled）を表す具象Stateです。二重キャンセルを拒否します。 */
public class CancelledOrderState implements OrderState {

  @Override
  public String getStateName() {
    return "CANCELLED";
  }

  @Override
  public String cancel(OrderContext context) {
    var safeContext = Objects.requireNonNull(context, "context must not be null");
    return "ALREADY_CANCELLED: Order[%s]".formatted(safeContext.getOrderId());
  }
}
