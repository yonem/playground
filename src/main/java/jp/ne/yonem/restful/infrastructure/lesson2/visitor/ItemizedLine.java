package jp.ne.yonem.restful.infrastructure.lesson2.visitor;

import java.util.Objects;

/** 商品明細を表す要素（record）です。 */
public record ItemizedLine(String itemName, int unitPrice, int quantity) implements InvoiceElement {
  public ItemizedLine {
    Objects.requireNonNull(itemName, "itemName must not be null");
    if (unitPrice < 0) {
      throw new IllegalArgumentException("unitPrice must not be negative");
    }
    if (quantity <= 0) {
      throw new IllegalArgumentException("quantity must be greater than 0");
    }
  }

  @Override
  public <T> T accept(InvoiceVisitor<T> visitor) {
    var safeVisitor = Objects.requireNonNull(visitor, "visitor must not be null");
    return safeVisitor.visit(this);
  }
}
