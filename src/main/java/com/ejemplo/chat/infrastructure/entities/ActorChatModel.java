package com.ejemplo.chat.infrastructure.entities;

import io.quarkus.hibernate.reactive.panache.PanacheEntityBase;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "actor_chats", schema = "chat")
public class ActorChatModel extends PanacheEntityBase {

    @EmbeddedId
    public ActorChatId id = new ActorChatId();

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("actorId")
    @JoinColumn(name = "actor_id")
    public ActorModel actor;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("chatId")
    @JoinColumn(name = "chat_id")
    public ChatModel chat;

    @Column(name = "joined_at", nullable = false)
    public LocalDateTime joinedAt = LocalDateTime.now();

    @Column(name = "role")
    public String role = "MEMBER"; // Ej: ADMIN, MEMBER
}