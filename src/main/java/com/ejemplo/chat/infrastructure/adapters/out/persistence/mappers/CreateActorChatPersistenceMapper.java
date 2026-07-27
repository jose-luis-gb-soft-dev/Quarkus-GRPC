package com.ejemplo.chat.infrastructure.adapters.out.persistence.mappers;

import com.ejemplo.chat.domain.entities.ActorEntity;
import com.ejemplo.chat.domain.entities.ChatEntity;
import com.ejemplo.chat.domain.types.ChatTypes;
import com.ejemplo.chat.infrastructure.entities.ActorModel;
import com.ejemplo.chat.infrastructure.entities.ChatModel;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class CreateActorChatPersistenceMapper {

    // --- CHAT MAPPERS ---

    public ChatModel partChatToEntity(ChatEntity domainChat) {
        if (domainChat == null) return null;

        var entity = new ChatModel();
        entity.id = domainChat.getId();
        entity.title = domainChat.getTitle();
        entity.chatType = toEntityChatType(domainChat.getChatType());
        entity.createdAt = domainChat.getCreatedAt();
        return entity;
    }

    public ChatEntity partChatToDomain(ChatModel chatModel) {
        if (chatModel == null) return null;

        return ChatEntity.reconstruct(
            chatModel.id,
            toDomainChatType(chatModel.chatType),
            chatModel.title,
            chatModel.createdAt
        );
    }

    // --- ACTOR MAPPERS ---

    public ActorModel partActorToEntity(ActorEntity domainActor) {
        if (domainActor == null) return null;

        var entity = new ActorModel();
        entity.id = domainActor.getId();
        entity.userId = domainActor.getUserId();
        entity.createdAt = domainActor.getCreatedAt();
        return entity;
    }

    public ActorEntity partActorToDomain(ActorModel actorModel) {
        if (actorModel == null) return null;

        return ActorEntity.reconstruct(
            actorModel.id,
            actorModel.userId,
            actorModel.createdAt
        );
    }

    // --- ENUM CONVERTERS (PRIVATE HELPER METHODS) ---

    private ChatModel.ChatType toEntityChatType(ChatTypes domainType) {
        if (domainType == null) return ChatModel.ChatType.DIRECT;

        return switch (domainType) {
            case DIRECT -> ChatModel.ChatType.DIRECT;
            case GROUP -> ChatModel.ChatType.GROUP;
        };
    }

    private ChatTypes toDomainChatType(ChatModel.ChatType entityType) {
        if (entityType == null) return ChatTypes.DIRECT;

        return switch (entityType) {
            case DIRECT -> ChatTypes.DIRECT;
            case GROUP -> ChatTypes.GROUP;
        };
    }
}
