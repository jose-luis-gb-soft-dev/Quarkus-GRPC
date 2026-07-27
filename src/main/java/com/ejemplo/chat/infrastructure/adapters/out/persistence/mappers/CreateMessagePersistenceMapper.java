package com.ejemplo.chat.infrastructure.adapters.out.persistence.mappers;

import com.ejemplo.chat.domain.entities.ActorEntity;
import com.ejemplo.chat.domain.entities.ChatEntity;
import com.ejemplo.chat.domain.entities.MessageEntity;
import com.ejemplo.chat.infrastructure.entities.MessageModel;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class CreateMessagePersistenceMapper {

    @Inject CreateActorChatPersistenceMapper actorChatPersistenceMapper;

    public MessageModel toEntity(ChatEntity chat, ActorEntity sender, String content) {
        var message = new MessageModel();
        message.chat = actorChatPersistenceMapper.partChatToEntity(chat);
        message.sender = actorChatPersistenceMapper.partActorToEntity(sender);
        message.content = content;
        return message;
    }

    public MessageEntity toDomain(MessageModel messageModel) {
        if (messageModel == null) return null;

        return MessageEntity.reconstruct(
            messageModel.id,
            messageModel.chat != null ? messageModel.chat.id : null,
            messageModel.sender != null ? messageModel.sender.id : null,
            messageModel.content,
            messageModel.sentAt
        );
    }
}
