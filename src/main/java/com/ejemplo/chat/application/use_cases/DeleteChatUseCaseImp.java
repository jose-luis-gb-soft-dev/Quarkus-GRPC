package com.ejemplo.chat.application.use_cases;

import com.ejemplo.chat.infrastructure.adapters.out.persistence.repositories.ChatRepositoryImp;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class DeleteChatUseCaseImp {
  @Inject ChatRepositoryImp chatRepositoryImp;
  
  public Uni<Boolean> execute(Long id) {
    return chatRepositoryImp.deleteById(id);
  }
}