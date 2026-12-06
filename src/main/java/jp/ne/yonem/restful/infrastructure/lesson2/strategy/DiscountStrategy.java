package jp.ne.yonem.restful.infrastructure.lesson2.strategy;

/** 割引計算アルゴリズムを表すインターフェース（Strategy）です。 */
public interface DiscountStrategy {
  int calculateDiscountedPrice(int originalPrice);
}
