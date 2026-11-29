package jp.ne.yonem.restful.infrastructure.lesson2.observer;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import lombok.Getter;

/** 在庫を管理し、変化を登録済みObserverへ通知する監視対象（Subject）です。 */
public class InventorySubject {

  private final String itemCode;
  @Getter private int quantity;
  private final List<StockObserver> observers = new ArrayList<>();

  public InventorySubject(String itemCode, int initialQuantity) {
    this.itemCode = Objects.requireNonNull(itemCode, "itemCode must not be null");
    if (initialQuantity < 0) {
      throw new IllegalArgumentException("initialQuantity must not be negative");
    }
    this.quantity = initialQuantity;
  }

  public void subscribe(StockObserver observer) {
    observers.add(Objects.requireNonNull(observer, "observer must not be null"));
  }

  public List<String> updateQuantity(int newQuantity) {
    if (newQuantity < 0) {
      throw new IllegalArgumentException("newQuantity must not be negative");
    }
    this.quantity = newQuantity;
    var event = new StockChangedEvent(this.itemCode, this.quantity);

    List<String> results = new ArrayList<>();
    for (StockObserver observer : observers) {
      results.add(observer.onStockChanged(event));
    }
    return results;
  }
}
