package jp.ne.yonem.restful.infrastructure.lesson.singleton;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class ConfigUpdateWorkflowServiceTest {

  private final ConfigUpdateWorkflowService sut = new ConfigUpdateWorkflowService();

  @AfterEach
  void tearDown() {
    AppConfigSingleton.INSTANCE.updateEnvironment("PROD");
  }

  @Nested
  class SuccessTests {

    @Test
    @DisplayName("正常系: 環境名を更新するとSingletonインスタンスに反映されること")
    void test01() {
      var result = sut.execute("STAGING");

      assertThat(result).isEqualTo("ENV:STAGING");
      assertThat(AppConfigSingleton.INSTANCE.getEnvironment()).isEqualTo("STAGING");
    }

    @Test
    @DisplayName("正常系: 同一インスタンスが共有されること")
    void test02() {
      var first = AppConfigSingleton.INSTANCE;
      var second = AppConfigSingleton.INSTANCE;

      assertThat(first).isSameAs(second);
    }
  }

  @Nested
  class ExceptionTests {

    @Test
    @DisplayName("異常系: 環境名がnullの場合、NullPointerExceptionが発生すること")
    void test01() {
      assertThatThrownBy(() -> sut.execute(null))
          .isInstanceOf(NullPointerException.class)
          .hasMessageContaining("nextEnvironment must not be null");
    }
  }
}
