package jp.ne.yonem.restful.infrastructure.lesson2.templatemethod;

import java.util.Objects;

/** エクスポート処理の骨格を定義する抽象テンプレートクラスです。 */
public abstract class DataExporterTemplate {

  /**
   * テンプレートメソッド: 処理の順序を固定します。
   *
   * @param rawData 出力元データ
   * @return エクスポート結果文字列
   */
  public final String export(String rawData) {
    var safeData = Objects.requireNonNull(rawData, "rawData must not be null");
    validate(safeData);
    var formatted = formatData(safeData);
    return finalizeExport(formatted);
  }

  protected void validate(String data) {
    if (data.isBlank()) {
      throw new IllegalArgumentException("data must not be blank");
    }
  }

  protected abstract String formatData(String data);

  protected String finalizeExport(String formattedData) {
    return "EXPORTED: " + formattedData;
  }
}
