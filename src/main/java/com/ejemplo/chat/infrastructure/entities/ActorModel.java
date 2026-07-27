package com.ejemplo.chat.infrastructure.entities;

import io.quarkus.hibernate.reactive.panache.PanacheEntityBase;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "actors", schema = "chat")
public class ActorModel extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "actor_seq")
    @SequenceGenerator(
        name = "actor_seq", 
        sequenceName = "actors_seq", 
        schema = "chat", // <-- OBLIGATORIO: dile a Hibernate en qué esquema buscar la secuencia
        allocationSize = 50
    )
    public Long id;

    @NotNull
    @Column(name = "user_id", unique = true, nullable = false)
    public UUID userId;

    @Column(name = "created_at", nullable = false, updatable = false)
    public LocalDateTime createdAt = LocalDateTime.now();
}