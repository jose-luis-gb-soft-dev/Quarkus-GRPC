package com.ejemplo.chat.infrastructure.adapters.out.persistence.queries;

import java.util.UUID;

import com.ejemplo.chat.domain.entities.ActorEntity;
import com.ejemplo.chat.infrastructure.adapters.out.persistence.mappers.CreateActorPersistenceMapper;
import com.ejemplo.chat.infrastructure.entities.ActorModel;
import io.quarkus.hibernate.reactive.panache.PanacheRepository;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ActorQueryImp implements PanacheRepository<ActorModel> {
    @Inject
    CreateActorPersistenceMapper createActorPersistenceMapper;

    public Uni<ActorEntity> findByUserId(UUID userId) {
        return find("userId", userId).firstResult()
            .onItem().ifNotNull().transform(createActorPersistenceMapper::toDomain);
    }

    public Uni<Boolean> existsByUserId(UUID userId) {
        return count("userId", userId).map(count -> count > 0);
    }
}