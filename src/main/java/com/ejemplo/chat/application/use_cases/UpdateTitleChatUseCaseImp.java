package com.ejemplo.chat.application.use_cases;

import com.ejemplo.chat.infrastructure.adapters.out.persistence.repositories.ChatRepositoryImp;
import com.ejemplo.chat.infrastructure.entities.ChatModel;

import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class UpdateTitleChatUseCaseImp {
  @Inject ChatRepositoryImp chatRepositoryImp;
  
  public Uni<ChatModel> execute(Long id, String newTitle) {
    return chatRepositoryImp.updateTitle(id, newTitle);
  }
}
