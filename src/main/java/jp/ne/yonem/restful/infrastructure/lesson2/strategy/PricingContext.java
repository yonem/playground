package jp.ne.yonem.restful.infrastructure.lesson2.strategy;

import java.util.Objects;

/** 割引戦略を保持し、価格計算を実行する文脈クラス（Context）です。 */
public class PricingContext {

  private DiscountStrategy strategy;

  public PricingContext(DiscountStrategy strategy) {
    this.strategy = Objects.requireNonNull(strategy, "strategy must not be null");
  }

  public void setStrategy(DiscountStrategy strategy) {
    this.strategy = Objects.requireNonNull(strategy, "strategy must not be null");
  }

  public int computePrice(int originalPrice) {
    return strategy.calculateDiscountedPrice(originalPrice);
  }
}
