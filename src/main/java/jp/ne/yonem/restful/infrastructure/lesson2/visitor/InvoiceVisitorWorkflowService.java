package jp.ne.yonem.restful.infrastructure.lesson2.visitor;

import java.util.List;
import java.util.Objects;
import org.springframework.stereotype.Service;

/** Visitorパターンを利用して請求明細の集計処理を実行するサービスです。 */
@Service
public class InvoiceVisitorWorkflowService {

  /**
   * 請求明細リストの各要素に Visitor を適用し、合計値を返却します。
   *
   * @param elements 請求明細要素リスト
   * @param visitor 適用する Visitor
   * @return 集計結果の合計値
   */
  public int execute(List<InvoiceElement> elements, InvoiceVisitor<Integer> visitor) {
    var safeElements = Objects.requireNonNull(elements, "elements must not be null");
    var safeVisitor = Objects.requireNonNull(visitor, "visitor must not be null");

    int total = 0;
    for (InvoiceElement element : safeElements) {
      var safeElement = Objects.requireNonNull(element, "element must not be null");
      total += safeElement.accept(safeVisitor);
    }
    return total;
  }
}
