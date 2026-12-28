package jp.ne.yonem.restful.infrastructure.lesson.singleton;

import java.util.Objects;

/** アプリケーション共通の設定を保持するシングルトンです。 */
public enum AppConfigSingleton {
  INSTANCE;

  private String environment = "PROD";

  public synchronized void updateEnvironment(String environment) {
    this.environment = Objects.requireNonNull(environment, "environment must not be null");
  }

  public synchronized String getEnvironment() {
    return environment;
  }
}
