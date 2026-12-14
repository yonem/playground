package jp.ne.yonem.restful.infrastructure.lesson2.templatemethod;

/** JSON形式でデータを整形する具象エクスポーターです。 */
public class JsonDataExporter extends DataExporterTemplate {

  @Override
  protected String formatData(String data) {
    return "{\"payload\":\"%s\"}".formatted(data);
  }
}
