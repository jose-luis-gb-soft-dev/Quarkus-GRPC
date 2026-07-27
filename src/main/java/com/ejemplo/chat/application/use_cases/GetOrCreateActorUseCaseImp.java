package com.ejemplo.chat.application.use_cases;

import java.util.UUID;

import com.ejemplo.chat.application.commands.CreateActorCommand;
import com.ejemplo.chat.domain.entities.ActorEntity;
import com.ejemplo.chat.infrastructure.adapters.out.persistence.queries.ActorQueryImp;
import com.ejemplo.chat.infrastructure.adapters.out.persistence.repositories.ActorRepositoryImp;
import io.quarkus.hibernate.reactive.panache.Panache;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class GetOrCreateActorUseCaseImp {

    @Inject ActorQueryImp actorQuery;
    @Inject ActorRepositoryImp actorRepo;

    public Uni<ActorEntity> execute(CreateActorCommand.Record command) {
        return actorQuery.findByUserId(command.userId())
            .chain(actor -> {
                if (actor != null) {
                    return Uni.createFrom().item(actor);
                }
                // Si no existe, lo crea dentro de su propia transacción
                return Panache.withTransaction(() -> actorRepo.create(command));
            });
    }

    public Uni<ActorEntity> execute(UUID userId) {
        return actorQuery.findByUserId(userId)
        .chain(actor -> {
            if (actor != null) {
                return Uni.createFrom().item(actor);
            }
            // Si no existe, lo crea dentro de su propia transacción
            return Panache.withTransaction(() -> actorRepo.create(userId));
        });
    }
}