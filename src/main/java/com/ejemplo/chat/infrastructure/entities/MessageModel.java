package com.ejemplo.chat.infrastructure.entities;

import io.quarkus.hibernate.reactive.panache.PanacheEntityBase;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Entity
@Table(name = "messages", schema = "chat")
public class MessageModel extends PanacheEntityBase {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "message_seq")
    @SequenceGenerator(
        name = "message_seq", 
        sequenceName = "messages_seq", 
        schema = "chat", // <-- OBLIGATORIO: dile a Hibernate en qué esquema buscar la secuencia
        allocationSize = 50
    )
    public Long id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "chat_id", nullable = false)
    public ChatModel chat;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sender_id", nullable = false)
    public ActorModel sender;

    @NotNull
    @Column(name = "content", columnDefinition = "TEXT", nullable = false)
    public String content;

    @Column(name = "sent_at", nullable = false, updatable = false)
    public LocalDateTime sentAt = LocalDateTime.now();
}