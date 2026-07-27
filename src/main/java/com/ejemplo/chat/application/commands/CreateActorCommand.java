package com.ejemplo.chat.application.commands;

import java.util.UUID;

public final class CreateActorCommand {
  private CreateActorCommand() {}

  public record Record(
    UUID userId
  ) {}

  public record Response(
    String actorId,

    String userId
  ) {}
}
