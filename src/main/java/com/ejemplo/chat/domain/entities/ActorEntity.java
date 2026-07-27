package com.ejemplo.chat.domain.entities;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

public class ActorEntity {

    private final Long id;          // ID primario interno del dominio/BD
    private final UUID userId;      // UUID del usuario externo
    private final LocalDateTime createdAt;

    // Constructor privado para forzar el uso de constructores de fábrica o Builders
    private ActorEntity(Long id, UUID userId, LocalDateTime createdAt) {
        this.id = id;
        this.userId = Objects.requireNonNull(userId, "El userId no puede ser nulo");
        this.createdAt = createdAt != null ? createdAt : LocalDateTime.now();
    }

    // Fábrica para crear un nuevo Actor (aún no persistido, sin ID)
    public static ActorEntity createNew(UUID userId) {
        return new ActorEntity(null, userId, LocalDateTime.now());
    }

    // Fábrica para reconstruir un Actor existente desde la BD/Infraestructura
    public static ActorEntity reconstruct(Long id, UUID userId, LocalDateTime createdAt) {
        return new ActorEntity(id, userId, createdAt);
    }

    // Getters
    public Long getId() {
        return id;
    }

    public UUID getUserId() {
        return userId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ActorEntity that = (ActorEntity) o;
        return Objects.equals(id, that.id) || Objects.equals(userId, that.userId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, userId);
    }
}
