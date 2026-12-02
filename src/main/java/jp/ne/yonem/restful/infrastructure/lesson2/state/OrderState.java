package jp.ne.yonem.restful.infrastructure.lesson2.state;

/** 注文の状態を表すインターフェース（State）です。 */
public interface OrderState {
  String getStateName();

  String cancel(OrderContext context);
}
