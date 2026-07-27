package com.ejemplo.chat.infrastructure.adapters.out.persistence.repositories;

import java.util.UUID;

import com.ejemplo.chat.application.commands.CreateActorCommand;
import com.ejemplo.chat.domain.entities.ActorEntity;
import com.ejemplo.chat.infrastructure.adapters.out.persistence.mappers.CreateActorPersistenceMapper;
import com.ejemplo.chat.infrastructure.entities.ActorModel;
import io.quarkus.hibernate.reactive.panache.PanacheRepository;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ActorRepositoryImp implements PanacheRepository<ActorModel> {
  @Inject
  CreateActorPersistenceMapper createActorPersistenceMapper;

  public Uni<ActorEntity> create(CreateActorCommand.Record body) {
    ActorModel actor = createActorPersistenceMapper.toEntity(body);
    return persist(actor)
    // 1. Reemplazamos el Void por la instancia 'actor' (ya persistida y con ID)
    .replaceWith(actor) 
    // 2. Mapeamos la entidad persistida hacia el objeto de Dominio
    .map(createActorPersistenceMapper::toDomain);
  }

  public Uni<ActorEntity> create(UUID userId) {
    ActorModel actor = createActorPersistenceMapper.toEntity(userId);
    return persist(actor)
      .replaceWith(actor)
      .map(createActorPersistenceMapper::toDomain);
  }

  public Uni<Boolean> deleteByUserId(UUID userId) {
      return delete("userId", userId).map(count -> count > 0);
  }
}