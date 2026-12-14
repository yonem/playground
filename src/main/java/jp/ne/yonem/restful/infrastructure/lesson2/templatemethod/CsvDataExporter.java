package jp.ne.yonem.restful.infrastructure.lesson2.templatemethod;

/** CSV形式でデータを整形する具象エクスポーターです。 */
public class CsvDataExporter extends DataExporterTemplate {

  @Override
  protected String formatData(String data) {
    return data.replace(" ", ",");
  }
}
