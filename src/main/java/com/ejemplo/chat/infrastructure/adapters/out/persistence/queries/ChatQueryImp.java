package com.ejemplo.chat.infrastructure.adapters.out.persistence.queries;

import com.ejemplo.chat.domain.entities.ChatEntity;
import com.ejemplo.chat.infrastructure.adapters.out.persistence.mappers.CreateChatPersistenceMapper;
import com.ejemplo.chat.infrastructure.entities.ChatModel;
import io.quarkus.hibernate.reactive.panache.PanacheRepository;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ChatQueryImp implements PanacheRepository<ChatModel> {

    @Inject CreateChatPersistenceMapper createChatPersistenceMapper;

    public Uni<ChatEntity> findByIdCustom(Long chatId) {
        return findById(chatId)
            .map(createChatPersistenceMapper::toDomain);
    }
}