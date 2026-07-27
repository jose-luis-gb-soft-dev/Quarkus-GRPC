package com.ejemplo.chat.infrastructure.entities;

import io.quarkus.hibernate.reactive.panache.PanacheEntityBase;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "chats", schema = "chat")
public class ChatModel extends PanacheEntityBase {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "chat_seq")
    @SequenceGenerator(
        name = "chat_seq", 
        sequenceName = "chats_seq", 
        schema = "chat", // <-- OBLIGATORIO: dile a Hibernate en qué esquema buscar la secuencia
        allocationSize = 50
    )
    public Long id;

    @Column(name = "title")
    public String title; // Opcional, útil para chats grupales

    @Enumerated(EnumType.STRING)
    @Column(name = "chat_type", nullable = false)
    public ChatType chatType = ChatType.DIRECT;

    @Column(name = "created_at", nullable = false, updatable = false)
    public LocalDateTime createdAt = LocalDateTime.now();

    public enum ChatType {
        DIRECT,
        GROUP
    }
}