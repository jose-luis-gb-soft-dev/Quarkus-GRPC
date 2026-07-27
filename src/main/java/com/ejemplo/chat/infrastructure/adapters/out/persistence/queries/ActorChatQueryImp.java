package com.ejemplo.chat.infrastructure.adapters.out.persistence.queries;

import com.ejemplo.chat.infrastructure.entities.ActorChatModel;
import com.ejemplo.chat.infrastructure.entities.ActorChatId;
import io.quarkus.hibernate.reactive.panache.PanacheRepositoryBase;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.List;

@ApplicationScoped
public class ActorChatQueryImp implements PanacheRepositoryBase<ActorChatModel, ActorChatId> {

    public Uni<List<ActorChatModel>> findChatsByActorId(Long actorId) {
        return list("actor.id", actorId);
    }

    public Uni<List<ActorChatModel>> findActorsByChatId(Long chatId) {
        return list("chat.id", chatId);
    }

    public Uni<Boolean> isActorInChat(Long actorId, Long chatId) {
        return count("actor.id = ?1 and chat.id = ?2", actorId, chatId)
                .map(count -> count > 0);
    }
}
