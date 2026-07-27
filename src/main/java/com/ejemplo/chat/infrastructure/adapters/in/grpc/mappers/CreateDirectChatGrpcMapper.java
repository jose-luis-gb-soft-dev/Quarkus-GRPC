package com.ejemplo.chat.infrastructure.adapters.in.grpc.mappers;

import com.ejemplo.chat.application.commands.CreateChatCommand;
import com.ejemplo.chat.domain.entities.ChatEntity;
import com.ejemplo.chat.infrastructure.adapters.in.grpc.ChatResponse;
import com.ejemplo.chat.infrastructure.adapters.in.grpc.CreateDirectChatRequest;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class CreateDirectChatGrpcMapper {
  public CreateChatCommand.Record toCommand(CreateDirectChatRequest data) {
    return new CreateChatCommand.Record(
      data.getCreatorUserId(),
      data.getTargetUserId(),
      data.getTitle()
    );
  }

  public ChatResponse toResponse(ChatEntity chat) {
    return ChatResponse.newBuilder()
    .setChatId(chat.getId())
    .setChatType(chat.getChatType().toString())
    .build();
  }
}
