package com.ejemplo.chat.application.commands;

public class CreateChatCommand {

  private CreateChatCommand() {}

  public record Record(
    String creatorUserId,

    String targetUserId,

    String title
  ) {}

  public record Response(
    Long chat_id,

    String chat_type
  ) {}
}
