package com.ejemplo.chat.infrastructure.adapters.out.persistence.mappers;

import java.util.UUID;

import com.ejemplo.chat.application.commands.CreateActorCommand;
import com.ejemplo.chat.domain.entities.ActorEntity;
import com.ejemplo.chat.infrastructure.entities.ActorModel;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class CreateActorPersistenceMapper {
  public ActorModel toEntity(CreateActorCommand.Record body) {
    var actor = new ActorModel();

    actor.userId = body.userId();
    return actor;
  }

  public ActorModel toEntity(UUID userId) {
    var actor = new ActorModel();

    actor.userId = userId;
    return actor;
  }

  public ActorEntity toDomain(ActorModel actor) {
    if (actor == null) return null;

    return ActorEntity.reconstruct(
      actor.id,
      actor.userId,
      actor.createdAt
    );
  }
}
