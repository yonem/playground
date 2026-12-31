package jp.ne.yonem.restful.infrastructure.lesson.abstractfactory;

/** 通知チャネル製品の共通インターフェースです。 */
public interface NotificationChannel {
  String send(String recipient, String message);
}
