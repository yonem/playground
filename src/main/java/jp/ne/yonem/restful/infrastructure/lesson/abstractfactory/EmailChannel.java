package jp.ne.yonem.restful.infrastructure.lesson.abstractfactory;

import java.util.Objects;

public record EmailChannel(String sender) implements NotificationChannel {
  public EmailChannel {
    Objects.requireNonNull(sender, "sender must not be null");
  }

  @Override
  public String send(String recipient, String message) {
    return "EMAIL[%s -> %s]: %s".formatted(sender, recipient, message);
  }
}
