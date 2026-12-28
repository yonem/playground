package jp.ne.yonem.restful.infrastructure.lesson.singleton;

import java.util.Objects;
import org.springframework.stereotype.Service;

/** Singletonパターンを利用して環境設定を更新・参照するサービスです。 */
@Service
public class ConfigUpdateWorkflowService {

  /**
   * 環境名を更新し、反映後の設定文字列を返却します。
   *
   * @param nextEnvironment 設定する環境名
   * @return 更新後の環境情報
   */
  public String execute(String nextEnvironment) {
    var safeEnvironment =
        Objects.requireNonNull(nextEnvironment, "nextEnvironment must not be null");
    AppConfigSingleton.INSTANCE.updateEnvironment(safeEnvironment);
    return "ENV:%s".formatted(AppConfigSingleton.INSTANCE.getEnvironment());
  }
}
