package com.ejemplo.chat.infrastructure.adapters.in.grpc.mappers;

import java.util.UUID;

import com.ejemplo.chat.application.commands.CreateActorCommand;
import com.ejemplo.chat.domain.entities.ActorEntity;
import com.ejemplo.chat.infrastructure.adapters.in.grpc.ActorResponse;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class CreateActorGrpcMapper {
  public CreateActorCommand.Record toCommand(String userId) {
    UUID id = UUID.fromString(userId);
    return new CreateActorCommand.Record(
      id
    );
  }

  public ActorResponse toResponse(ActorEntity actor) {
    return ActorResponse.newBuilder()
    .setId(actor.getId())
    .setUserId(actor.getUserId().toString())
    .build();
  }
}
