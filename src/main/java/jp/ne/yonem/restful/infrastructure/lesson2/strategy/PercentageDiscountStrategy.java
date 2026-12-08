package jp.ne.yonem.restful.infrastructure.lesson2.strategy;

/** 指定された割引率（パーセント）を適用する戦略です。 */
public class PercentageDiscountStrategy implements DiscountStrategy {

  private final int discountPercent;

  public PercentageDiscountStrategy(int discountPercent) {
    if (discountPercent < 0 || discountPercent > 100) {
      throw new IllegalArgumentException("discountPercent must be between 0 and 100");
    }
    this.discountPercent = discountPercent;
  }

  @Override
  public int calculateDiscountedPrice(int originalPrice) {
    if (originalPrice < 0) {
      throw new IllegalArgumentException("originalPrice must not be negative");
    }
    return originalPrice - (originalPrice * discountPercent / 100);
  }
}
