package jp.ne.yonem.restful.infrastructure.lesson2.templatemethod;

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
class DataExportWorkflowServiceTest {

  @InjectMocks private DataExportWorkflowService sut;

  @Mock private DataExporterTemplate exporter;

  @Nested
  class SuccessTests {

    @Test
    @DisplayName("正常系: モックエクスポーター経由でエクスポート結果が返却されること")
    void test01() {
      when(exporter.export("sample")).thenReturn("EXPORTED: sample");

      var result = sut.execute(exporter, "sample");

      assertThat(result).isEqualTo("EXPORTED: sample");
      verify(exporter, times(1)).export("sample");
    }

    @Test
    @DisplayName("正常系: CsvDataExporterで空白がカンマに変換されてエクスポートされること")
    void test02() {
      var csvExporter = new CsvDataExporter();

      var result = sut.execute(csvExporter, "a b c");

      assertThat(result).isEqualTo("EXPORTED: a,b,c");
    }

    @Test
    @DisplayName("正常系: JsonDataExporterでJSON形式に整形されてエクスポートされること")
    void test03() {
      var jsonExporter = new JsonDataExporter();

      var result = sut.execute(jsonExporter, "hello");

      assertThat(result).isEqualTo("EXPORTED: {\"payload\":\"hello\"}");
    }
  }

  @Nested
  class ExceptionTests {

    @Test
    @DisplayName("異常系: exporterがnullの場合、NullPointerExceptionが発生すること")
    void test01() {
      assertThatThrownBy(() -> sut.execute(null, "data"))
          .isInstanceOf(NullPointerException.class)
          .hasMessageContaining("exporter must not be null");
    }

    @Test
    @DisplayName("異常系: rawDataがnullの場合、NullPointerExceptionが発生すること")
    void test02() {
      assertThatThrownBy(() -> sut.execute(exporter, null))
          .isInstanceOf(NullPointerException.class)
          .hasMessageContaining("rawData must not be null");
    }

    @Test
    @DisplayName("異常系: データが空白文字のみの場合、IllegalArgumentExceptionが発生すること")
    void test03() {
      var csvExporter = new CsvDataExporter();

      assertThatThrownBy(() -> sut.execute(csvExporter, "   "))
          .isInstanceOf(IllegalArgumentException.class)
          .hasMessageContaining("data must not be blank");
    }
  }
}
