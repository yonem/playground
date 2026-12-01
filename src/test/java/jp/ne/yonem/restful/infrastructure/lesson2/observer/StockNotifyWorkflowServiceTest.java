package jp.ne.yonem.restful.infrastructure.lesson2.observer;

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
class StockNotifyWorkflowServiceTest {

  @InjectMocks private StockNotifyWorkflowService sut;

  @Mock private InventorySubject subject;

  @Mock private StockObserver observer;

  @Nested
  class SuccessTests {

    @Test
    @DisplayName("正常系: モックSubjectとObserver経由で通知処理が実行されること")
    void test01() {
      when(subject.updateQuantity(5)).thenReturn(java.util.List.of("NOTIFIED"));

      var result = sut.execute(subject, observer, 5);

      assertThat(result).containsExactly("NOTIFIED");
      verify(subject, times(1)).subscribe(observer);
      verify(subject, times(1)).updateQuantity(5);
    }

    @Test
    @DisplayName("正常系: 在庫が閾値以下になった場合、AutoReorderObserverが自動発注を通知すること")
    void test02() {
      var realSubject = new InventorySubject("ITEM_A", 20);
      var reorderObserver = new AutoReorderObserver(5);

      var result = sut.execute(realSubject, reorderObserver, 3);

      assertThat(result).containsExactly("REORDER_TRIGGERED: ITEM_A (qty=3)");
      assertThat(realSubject.getQuantity()).isEqualTo(3);
    }

    @Test
    @DisplayName("正常系: 在庫が閾値を超えている場合、STOCK_OKが返却されること")
    void test03() {
      var realSubject = new InventorySubject("ITEM_B", 20);
      var reorderObserver = new AutoReorderObserver(5);

      var result = sut.execute(realSubject, reorderObserver, 10);

      assertThat(result).containsExactly("STOCK_OK: ITEM_B (qty=10)");
    }
  }

  @Nested
  class ExceptionTests {

    @Test
    @DisplayName("異常系: subjectがnullの場合、NullPointerExceptionが発生すること")
    void test01() {
      assertThatThrownBy(() -> sut.execute(null, observer, 10))
          .isInstanceOf(NullPointerException.class)
          .hasMessageContaining("subject must not be null");
    }

    @Test
    @DisplayName("異常系: observerがnullの場合、NullPointerExceptionが発生すること")
    void test02() {
      assertThatThrownBy(() -> sut.execute(subject, null, 10))
          .isInstanceOf(NullPointerException.class)
          .hasMessageContaining("observer must not be null");
    }

    @Test
    @DisplayName("異常系: 在庫数に負の値を指定した場合、IllegalArgumentExceptionが発生すること")
    void test03() {
      assertThatThrownBy(() -> new InventorySubject("ITEM_ERR", -1))
          .isInstanceOf(IllegalArgumentException.class)
          .hasMessageContaining("initialQuantity must not be negative");
    }
  }
}
