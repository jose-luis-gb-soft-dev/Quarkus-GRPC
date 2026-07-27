package com.ejemplo.chat.application.use_cases;

import com.ejemplo.chat.domain.entities.MessageEntity;
import com.ejemplo.chat.infrastructure.adapters.out.persistence.queries.ChatQueryImp;
import com.ejemplo.chat.infrastructure.adapters.out.persistence.repositories.MessageRepositoryImp;
import io.quarkus.hibernate.reactive.panache.Panache;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.UUID;

@ApplicationScoped
public class SendMessageUseCaseImp {

    @Inject GetOrCreateActorUseCaseImp getOrCreateActorUseCase;
    @Inject ChatQueryImp chatQuery;
    @Inject MessageRepositoryImp messageRepo;

    public Uni<MessageEntity> execute(Long chatId, String senderUserIdStr, String content) {
        UUID senderUserId = UUID.fromString(senderUserIdStr);

        // 1. Garantizamos el emisor (fuera de la Tx del mensaje si ya existe)
        return getOrCreateActorUseCase.execute(senderUserId)
            .chain(senderActor -> 
                // 2. Transacción atómica: Buscar Chat y Guardar Mensaje
                Panache.withTransaction(() -> 
                    chatQuery.findByIdCustom(chatId)
                        .onItem().ifNull().failWith(() -> new IllegalArgumentException("El chat no existe"))
                        .chain(chat -> messageRepo.create(chat, senderActor, content))
                )
            );
    }
}