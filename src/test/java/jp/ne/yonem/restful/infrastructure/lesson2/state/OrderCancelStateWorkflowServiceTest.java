package jp.ne.yonem.restful.infrastructure.lesson2.state;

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
class OrderCancelStateWorkflowServiceTest {

  @InjectMocks private OrderCancelStateWorkflowService sut;

  @Mock private OrderContext context;

  @Nested
  class SuccessTests {

    @Test
    @DisplayName("正常系: モックOrderContext経由でキャンセル要求が正しく実行されること")
    void test01() {
      when(context.requestCancel()).thenReturn("CANCELLED_FROM_DRAFT: Order[ORD_1]");

      var result = sut.execute(context);

      assertThat(result).isEqualTo("CANCELLED_FROM_DRAFT: Order[ORD_1]");
      verify(context, times(1)).requestCancel();
    }

    @Test
    @DisplayName("正常系: DRAFT状態の注文をキャンセルするとCANCELLED状態へ遷移し成功すること")
    void test02() {
      var realContext = new OrderContext("ORD_100", new DraftOrderState());

      var result = sut.execute(realContext);

      assertThat(result).isEqualTo("CANCELLED_FROM_DRAFT: Order[ORD_100]");
      assertThat(realContext.getCurrentState().getStateName()).isEqualTo("CANCELLED");
    }

    @Test
    @DisplayName("正常系: すでにCANCELLED状態の注文に対してキャンセルを実行するとALREADY_CANCELLEDが返ること")
    void test03() {
      var realContext = new OrderContext("ORD_200", new CancelledOrderState());

      var result = sut.execute(realContext);

      assertThat(result).isEqualTo("ALREADY_CANCELLED: Order[ORD_200]");
      assertThat(realContext.getCurrentState().getStateName()).isEqualTo("CANCELLED");
    }
  }

  @Nested
  class ExceptionTests {

    @Test
    @DisplayName("異常系: contextがnullの場合、NullPointerExceptionが発生すること")
    void test01() {
      assertThatThrownBy(() -> sut.execute(null))
          .isInstanceOf(NullPointerException.class)
          .hasMessageContaining("context must not be null");
    }

    @Test
    @DisplayName("異常系: 注文IDがnullでOrderContextを生成した場合、NullPointerExceptionが発生すること")
    void test02() {
      assertThatThrownBy(() -> new OrderContext(null, new DraftOrderState()))
          .isInstanceOf(NullPointerException.class)
          .hasMessageContaining("orderId must not be null");
    }

    @Test
    @DisplayName("異常系: 初期状態がnullでOrderContextを生成した場合、NullPointerExceptionが発生すること")
    void test03() {
      assertThatThrownBy(() -> new OrderContext("ORD_300", null))
          .isInstanceOf(NullPointerException.class)
          .hasMessageContaining("initialState must not be null");
    }
  }
}
