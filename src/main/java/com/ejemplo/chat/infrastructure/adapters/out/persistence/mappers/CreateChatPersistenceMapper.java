package com.ejemplo.chat.infrastructure.adapters.out.persistence.mappers;

import com.ejemplo.chat.application.commands.CreateChatCommand;
import com.ejemplo.chat.domain.entities.ChatEntity;
import com.ejemplo.chat.domain.types.ChatTypes;
import com.ejemplo.chat.infrastructure.entities.ChatModel;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class CreateChatPersistenceMapper {
  public ChatModel toEntity(CreateChatCommand.Record body, ChatTypes domainChatType) {
      var chat = new ChatModel();

      chat.title = body.title();
      chat.chatType = toEntityEnum(domainChatType);

      return chat;
  }

  private ChatModel.ChatType toEntityEnum(ChatTypes domainChatType) {
      if (domainChatType == null) {
          return ChatModel.ChatType.DIRECT; // Valor por defecto seguro
      }

      return switch (domainChatType) {
          case DIRECT -> ChatModel.ChatType.DIRECT;
          case GROUP -> ChatModel.ChatType.GROUP;
      };
  }

  // --- ENTITY TO DOMAIN (CHAT) ---
  public ChatEntity toDomain(ChatModel chatModel) {
      if (chatModel == null) return null;

      return ChatEntity.reconstruct(
          chatModel.id,
          toDomainEnum(chatModel.chatType),
          chatModel.title,
          chatModel.createdAt
      );
  }

  private ChatTypes toDomainEnum(ChatModel.ChatType entityChatType) {
      if (entityChatType == null) {
          return ChatTypes.DIRECT;
      }

      return switch (entityChatType) {
          case DIRECT -> ChatTypes.DIRECT;
          case GROUP -> ChatTypes.GROUP;
      };
  }
}
