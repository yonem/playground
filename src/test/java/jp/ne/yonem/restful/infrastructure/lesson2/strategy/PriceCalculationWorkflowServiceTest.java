package jp.ne.yonem.restful.infrastructure.lesson2.strategy;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class PriceCalculationWorkflowServiceTest {

  @InjectMocks private PriceCalculationWorkflowService sut;

  @Mock private PricingContext context;

  @Nested
  class SuccessTests {

    @Test
    @DisplayName("正常系: モックPricingContext経由で割引後価格が算出されること")
    void test01() {
      when(context.computePrice(1000)).thenReturn(800);

      var result = sut.execute(context, 1000);

      assertThat(result).isEqualTo(800);
      verify(context, times(1)).computePrice(1000);
    }

    @Test
    @DisplayName("正常系: NoDiscountStrategyで定価がそのまま返却されること")
    void test02() {
      var realContext = new PricingContext(new NoDiscountStrategy());

      var result = sut.execute(realContext, 5000);

      assertThat(result).isEqualTo(5000);
    }

    @Test
    @DisplayName("正常系: PercentageDiscountStrategyで指定割引率が適用されること")
    void test03() {
      var realContext = new PricingContext(new PercentageDiscountStrategy(20));

      var result = sut.execute(realContext, 5000);

      assertThat(result).isEqualTo(4000);
    }

    @Test
    @DisplayName("正常系: 実行時にStrategyを切り替えて異なる計算結果が得られること")
    void test04() {
      var realContext = new PricingContext(new NoDiscountStrategy());
      assertThat(sut.execute(realContext, 10000)).isEqualTo(10000);

      realContext.setStrategy(new PercentageDiscountStrategy(10));
      assertThat(sut.execute(realContext, 10000)).isEqualTo(9000);
    }
  }

  @Nested
  class ExceptionTests {

    @Test
    @DisplayName("異常系: contextがnullの場合、NullPointerExceptionが発生すること")
    void test01() {
      assertThatThrownBy(() -> sut.execute(null, 1000))
          .isInstanceOf(NullPointerException.class)
          .hasMessageContaining("context must not be null");
    }

    @Test
    @DisplayName("異常系: 割引率が範囲外の場合、IllegalArgumentExceptionが発生すること")
    void test02() {
      assertThatThrownBy(() -> new PercentageDiscountStrategy(150))
          .isInstanceOf(IllegalArgumentException.class)
          .hasMessageContaining("discountPercent must be between 0 and 100");
    }

    @Test
    @DisplayName("異常系: 定価が負数の場合、IllegalArgumentExceptionが発生すること")
    void test03() {
      var strategy = new NoDiscountStrategy();

      assertThatThrownBy(() -> strategy.calculateDiscountedPrice(-1))
          .isInstanceOf(IllegalArgumentException.class)
          .hasMessageContaining("originalPrice must not be negative");
    }
  }
}
