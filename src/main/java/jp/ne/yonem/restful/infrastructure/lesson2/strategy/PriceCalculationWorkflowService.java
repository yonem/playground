package jp.ne.yonem.restful.infrastructure.lesson2.strategy;

import java.util.Objects;
import org.springframework.stereotype.Service;

/** Strategyパターンを利用して割引後価格を算出するサービスです。 */
@Service
public class PriceCalculationWorkflowService {

  /**
   * 指定された価格計算コンテキストと定価から割引後価格を算出します。
   *
   * @param context 価格計算コンテキスト
   * @param originalPrice 定価
   * @return 割引後価格
   */
  public int execute(PricingContext context, int originalPrice) {
    var safeContext = Objects.requireNonNull(context, "context must not be null");
    return safeContext.computePrice(originalPrice);
  }
}
