package com.ejemplo.chat.infrastructure.adapters.out.persistence.repositories;

import com.ejemplo.chat.domain.entities.ActorEntity;
import com.ejemplo.chat.domain.entities.ChatEntity;
import com.ejemplo.chat.domain.entities.MessageEntity;
import com.ejemplo.chat.infrastructure.adapters.out.persistence.mappers.CreateMessagePersistenceMapper;
import com.ejemplo.chat.infrastructure.entities.MessageModel;

import io.quarkus.hibernate.reactive.panache.PanacheRepository;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class MessageRepositoryImp implements PanacheRepository<MessageModel> {

    @Inject CreateMessagePersistenceMapper createMessagePersistenceMapper;

    public Uni<MessageEntity> create(ChatEntity chat, ActorEntity sender, String content) {
        MessageModel message = createMessagePersistenceMapper.toEntity(chat, sender, content);
        return persist(message)
            .replaceWith(message)
            .map(createMessagePersistenceMapper::toDomain);
    }
}