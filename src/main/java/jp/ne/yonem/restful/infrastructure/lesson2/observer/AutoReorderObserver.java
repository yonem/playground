package jp.ne.yonem.restful.infrastructure.lesson2.observer;

import java.util.Objects;

/** 在庫減少時に自動発注メッセージを出力する具象Observerです。 */
public class AutoReorderObserver implements StockObserver {

  private final int reorderThreshold;

  public AutoReorderObserver(int reorderThreshold) {
    if (reorderThreshold < 0) {
      throw new IllegalArgumentException("reorderThreshold must not be negative");
    }
    this.reorderThreshold = reorderThreshold;
  }

  @Override
  public String onStockChanged(StockChangedEvent event) {
    var safeEvent = Objects.requireNonNull(event, "event must not be null");
    if (safeEvent.remainingQuantity() <= reorderThreshold) {
      return "REORDER_TRIGGERED: %s (qty=%d)"
          .formatted(safeEvent.itemCode(), safeEvent.remainingQuantity());
    }
    return "STOCK_OK: %s (qty=%d)".formatted(safeEvent.itemCode(), safeEvent.remainingQuantity());
  }
}
