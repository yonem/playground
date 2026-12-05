package jp.ne.yonem.restful.infrastructure.lesson2.state;

import java.util.Objects;
import org.springframework.stereotype.Service;

/** Stateパターンを利用して注文キャンセル処理を実行するサービスです。 */
@Service
public class OrderCancelStateWorkflowService {

  /**
   * 注文コンテキストに対してキャンセル要求を実行します。
   *
   * @param context 注文コンテキスト
   * @return 処理結果文字列
   */
  public String execute(OrderContext context) {
    var safeContext = Objects.requireNonNull(context, "context must not be null");
    return safeContext.requestCancel();
  }
}
