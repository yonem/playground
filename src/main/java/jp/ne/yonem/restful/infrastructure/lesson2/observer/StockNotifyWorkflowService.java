package jp.ne.yonem.restful.infrastructure.lesson2.observer;

import java.util.List;
import java.util.Objects;
import org.springframework.stereotype.Service;

/** Observerパターンを利用して在庫変動通知を実行するサービスです。 */
@Service
public class StockNotifyWorkflowService {

  /**
   * 監視対象にObserverを登録して在庫数を更新し、各Observerの応答一覧を返却します。
   *
   * @param subject 在庫監視対象
   * @param observer 登録するObserver
   * @param nextQuantity 更新後の在庫数
   * @return 各Observerの処理結果リスト
   */
  public List<String> execute(InventorySubject subject, StockObserver observer, int nextQuantity) {
    var safeSubject = Objects.requireNonNull(subject, "subject must not be null");
    var safeObserver = Objects.requireNonNull(observer, "observer must not be null");

    safeSubject.subscribe(safeObserver);
    return safeSubject.updateQuantity(nextQuantity);
  }
}
