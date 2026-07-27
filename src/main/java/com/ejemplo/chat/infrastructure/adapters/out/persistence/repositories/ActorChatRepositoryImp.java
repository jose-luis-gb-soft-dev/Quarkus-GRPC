package com.ejemplo.chat.infrastructure.adapters.out.persistence.repositories;

import com.ejemplo.chat.domain.entities.ActorEntity;
import com.ejemplo.chat.domain.entities.ChatEntity;
import com.ejemplo.chat.infrastructure.adapters.out.persistence.mappers.CreateActorChatPersistenceMapper;
import com.ejemplo.chat.infrastructure.entities.*;

import io.quarkus.hibernate.reactive.panache.PanacheRepositoryBase;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ActorChatRepositoryImp implements PanacheRepositoryBase<ActorChatModel, ActorChatId> {
    @Inject CreateActorChatPersistenceMapper createActorChatPersistenceMapper;

    public Uni<ActorChatModel> linkActorToChat(ActorEntity actor, ChatEntity chat, String role) {
        ActorChatModel actorChat = new ActorChatModel();
        actorChat.id = new ActorChatId(actor.getId(), chat.getId());
        actorChat.actor = createActorChatPersistenceMapper.partActorToEntity(actor);
        actorChat.chat = createActorChatPersistenceMapper.partChatToEntity(chat);
        actorChat.role = role != null ? role : "MEMBER";
        return persist(actorChat);
    }

    public Uni<Boolean> removeActorFromChat(Long actorId, Long chatId) {
        ActorChatId id = new ActorChatId(actorId, chatId);
        return deleteById(id);
    }
}
