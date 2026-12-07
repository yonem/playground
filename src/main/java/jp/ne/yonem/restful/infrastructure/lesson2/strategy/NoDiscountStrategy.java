package jp.ne.yonem.restful.infrastructure.lesson2.strategy;

/** 割引なし（定価そのまま）の戦略です。 */
public class NoDiscountStrategy implements DiscountStrategy {

  @Override
  public int calculateDiscountedPrice(int originalPrice) {
    if (originalPrice < 0) {
      throw new IllegalArgumentException("originalPrice must not be negative");
    }
    return originalPrice;
  }
}
