package com.ejemplo.chat.infrastructure.adapters.out.persistence.repositories;

import com.ejemplo.chat.application.commands.CreateChatCommand;
import com.ejemplo.chat.domain.entities.ChatEntity;
import com.ejemplo.chat.domain.types.ChatTypes;
import com.ejemplo.chat.infrastructure.adapters.out.persistence.mappers.CreateChatPersistenceMapper;
import com.ejemplo.chat.infrastructure.entities.ChatModel;

import io.quarkus.hibernate.reactive.panache.PanacheRepository;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ChatRepositoryImp implements PanacheRepository<ChatModel> {
    @Inject CreateChatPersistenceMapper chatPersistenceMapper;

    public Uni<ChatEntity> create(CreateChatCommand.Record data, ChatTypes chatType) {
        ChatModel chat = chatPersistenceMapper.toEntity(data, chatType);
        return persist(chat)
            .replaceWith(chat)
            .map(chatPersistenceMapper::toDomain);
    }

    public Uni<ChatModel> updateTitle(Long chatId, String newTitle) {
        return findById(chatId).onItem().ifNotNull().transform(chat -> {
            chat.title = newTitle;
            return chat;
        });
    }

    public Uni<Boolean> deleteById(Long chatId) {
        return deleteById(chatId);
    }
}
