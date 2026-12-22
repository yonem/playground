package jp.ne.yonem.restful.infrastructure.lesson2.visitor;

import java.util.Objects;

/** 各明細の税込金額・送料合計を算出する Visitor です。 */
public class TaxCalculationVisitor implements InvoiceVisitor<Integer> {

  private final int taxRatePercent;

  public TaxCalculationVisitor(int taxRatePercent) {
    if (taxRatePercent < 0 || taxRatePercent > 100) {
      throw new IllegalArgumentException("taxRatePercent must be between 0 and 100");
    }
    this.taxRatePercent = taxRatePercent;
  }

  @Override
  public Integer visit(ItemizedLine line) {
    var safeLine = Objects.requireNonNull(line, "line must not be null");
    int subtotal = safeLine.unitPrice() * safeLine.quantity();
    int tax = subtotal * taxRatePercent / 100;
    return subtotal + tax;
  }

  @Override
  public Integer visit(ShippingLine line) {
    var safeLine = Objects.requireNonNull(line, "line must not be null");
    return safeLine.fee();
  }
}
