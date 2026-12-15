package jp.ne.yonem.restful.infrastructure.lesson2.templatemethod;

import java.util.Objects;
import org.springframework.stereotype.Service;

/** Template Methodパターンを利用してデータエクスポートを実行するサービスです。 */
@Service
public class DataExportWorkflowService {

  /**
   * 指定されたエクスポーターを用いてデータをエクスポートします。
   *
   * @param exporter エクスポーター実装
   * @param rawData 出力元データ
   * @return エクスポート結果
   */
  public String execute(DataExporterTemplate exporter, String rawData) {
    var safeExporter = Objects.requireNonNull(exporter, "exporter must not be null");
    var safeRawData = Objects.requireNonNull(rawData, "rawData must not be null");

    return safeExporter.export(safeRawData);
  }
}
