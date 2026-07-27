package com.ejemplo.chat.domain.entities;

import java.time.LocalDateTime;
import java.util.Objects;

import com.ejemplo.chat.domain.types.ChatTypes;

public class ChatEntity {

    private final Long id;
    private final ChatTypes chatType;
    private String title;
    private final LocalDateTime createdAt;

    private ChatEntity(Long id, ChatTypes chatType, String title, LocalDateTime createdAt) {
        this.id = id;
        this.chatType = Objects.requireNonNull(chatType, "El tipo de chat no puede ser nulo");
        this.title = title;
        this.createdAt = createdAt != null ? createdAt : LocalDateTime.now();
    }

    // Fábrica para un Chat Directo (1 a 1) -> No requiere título obligatoriamente
    public static ChatEntity createDirect() {
        return new ChatEntity(null, ChatTypes.DIRECT, null, LocalDateTime.now());
    }

    // Fábrica para un Chat Grupal -> Requiere título
    public static ChatEntity createGroup(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Un chat grupal requiere un título válido");
        }
        return new ChatEntity(null, ChatTypes.GROUP, title.trim(), LocalDateTime.now());
    }

    // Fábrica para reconstruir un Chat existente desde la BD
    public static ChatEntity reconstruct(Long id, ChatTypes chatType, String title, LocalDateTime createdAt) {
        return new ChatEntity(id, chatType, title, createdAt);
    }

    // Regla de negocio de dominio
    public void updateTitle(String newTitle) {
        if (this.chatType == ChatTypes.DIRECT) {
            throw new IllegalStateException("No se puede cambiar el título a un chat directo");
        }
        if (newTitle == null || newTitle.isBlank()) {
            throw new IllegalArgumentException("El título no puede estar vacío");
        }
        this.title = newTitle.trim();
    }

    // Getters
    public Long getId() {
        return id;
    }

    public ChatTypes getChatType() {
        return chatType;
    }

    public String getTitle() {
        return title;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ChatEntity chatModel = (ChatEntity) o;
        return Objects.equals(id, chatModel.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
