package com.ejemplo.chat.domain.entities;

import java.time.LocalDateTime;
import java.util.Objects;

public class MessageEntity {

    private final Long id;
    private final Long chatId;
    private final Long senderId;
    private final String content;
    private final LocalDateTime sentAt;

    private MessageEntity(Long id, Long chatId, Long senderId, String content, LocalDateTime sentAt) {
        this.chatId = Objects.requireNonNull(chatId, "El chatId no puede ser nulo");
        this.senderId = Objects.requireNonNull(senderId, "El senderId no puede ser nulo");
        this.content = Objects.requireNonNull(content, "El contenido no puede ser nulo");
        this.sentAt = sentAt != null ? sentAt : LocalDateTime.now();
        this.id = id;
    }

    public static MessageEntity reconstruct(
            Long id, Long chatId, Long senderId, String content, LocalDateTime sentAt) {
        return new MessageEntity(id, chatId, senderId, content, sentAt);
    }

    public Long getId() {
        return id;
    }

    public Long getChatId() {
        return chatId;
    }

    public Long getSenderId() {
        return senderId;
    }

    public String getContent() {
        return content;
    }

    public LocalDateTime getSentAt() {
        return sentAt;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MessageEntity that = (MessageEntity) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
