package jp.ne.yonem.restful.infrastructure.lesson2.visitor;

import java.util.Objects;

/** 送料明細を表す要素（record）です。 */
public record ShippingLine(String carrier, int fee) implements InvoiceElement {
  public ShippingLine {
    Objects.requireNonNull(carrier, "carrier must not be null");
    if (fee < 0) {
      throw new IllegalArgumentException("fee must not be negative");
    }
  }

  @Override
  public <T> T accept(InvoiceVisitor<T> visitor) {
    var safeVisitor = Objects.requireNonNull(visitor, "visitor must not be null");
    return safeVisitor.visit(this);
  }
}
