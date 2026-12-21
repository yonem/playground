package jp.ne.yonem.restful.infrastructure.lesson2.visitor;

/** 訪問を受け入れる要素（Element）を表す sealed interface です。 */
public sealed interface InvoiceElement permits ItemizedLine, ShippingLine {
  <T> T accept(InvoiceVisitor<T> visitor);
}
