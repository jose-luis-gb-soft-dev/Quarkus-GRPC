package com.ejemplo.chat.infrastructure.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class ActorChatId implements Serializable {

    @Column(name = "actor_id")
    public Long actorId;

    @Column(name = "chat_id")
    public Long chatId;

    public ActorChatId() {}

    public ActorChatId(Long actorId, Long chatId) {
        this.actorId = actorId;
        this.chatId = chatId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ActorChatId that = (ActorChatId) o;
        return Objects.equals(actorId, that.actorId) && Objects.equals(chatId, that.chatId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(actorId, chatId);
    }
}