package jp.ne.yonem.restful.infrastructure.lesson2.visitor;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class InvoiceVisitorWorkflowServiceTest {

  @InjectMocks private InvoiceVisitorWorkflowService sut;

  @Mock private InvoiceVisitor<Integer> visitor;

  @Nested
  class SuccessTests {

    @Test
    @DisplayName("正常系: モックVisitor経由で各明細要素にacceptが呼ばれ合計が算出されること")
    void test01() {
      var item = new ItemizedLine("キーボード", 5000, 1);
      var shipping = new ShippingLine("ヤマト", 800);
      when(visitor.visit(item)).thenReturn(5500);
      when(visitor.visit(shipping)).thenReturn(800);

      var result = sut.execute(List.of(item, shipping), visitor);

      assertThat(result).isEqualTo(6300);
      verify(visitor, times(1)).visit(item);
      verify(visitor, times(1)).visit(shipping);
    }

    @Test
    @DisplayName("正常系: TaxCalculationVisitorで商品明細（税込み）と送料明細の合計が計算されること")
    void test02() {
      var elements =
          List.<InvoiceElement>of(
              new ItemizedLine("マウス", 2000, 2), // 4000 * 1.1 = 4400
              new ShippingLine("佐川", 500) // 500
              );
      var taxVisitor = new TaxCalculationVisitor(10);

      var result = sut.execute(elements, taxVisitor);

      assertThat(result).isEqualTo(4900);
    }

    @Test
    @DisplayName("正常系: 空の明細リストを渡した場合に0が返却されること")
    void test03() {
      var result = sut.execute(List.of(), new TaxCalculationVisitor(10));

      assertThat(result).isEqualTo(0);
    }
  }

  @Nested
  class ExceptionTests {

    @Test
    @DisplayName("異常系: elementsがnullの場合、NullPointerExceptionが発生すること")
    void test01() {
      assertThatThrownBy(() -> sut.execute(null, visitor))
          .isInstanceOf(NullPointerException.class)
          .hasMessageContaining("elements must not be null");
    }

    @Test
    @DisplayName("異常系: visitorがnullの場合、NullPointerExceptionが発生すること")
    void test02() {
      assertThatThrownBy(() -> sut.execute(List.of(), null))
          .isInstanceOf(NullPointerException.class)
          .hasMessageContaining("visitor must not be null");
    }

    @Test
    @DisplayName("異常系: 税率が範囲外の場合、IllegalArgumentExceptionが発生すること")
    void test03() {
      assertThatThrownBy(() -> new TaxCalculationVisitor(120))
          .isInstanceOf(IllegalArgumentException.class)
          .hasMessageContaining("taxRatePercent must be between 0 and 100");
    }

    @Test
    @DisplayName("異常系: 明細の数量が0以下の場合、IllegalArgumentExceptionが発生すること")
    void test04() {
      assertThatThrownBy(() -> new ItemizedLine("本", 1000, 0))
          .isInstanceOf(IllegalArgumentException.class)
          .hasMessageContaining("quantity must be greater than 0");
    }
  }
}
