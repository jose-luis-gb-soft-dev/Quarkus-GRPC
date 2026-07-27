package com.ejemplo.chat.application.use_queries;

import com.ejemplo.chat.infrastructure.adapters.out.persistence.queries.MessageQueryImp;
import com.ejemplo.chat.infrastructure.entities.MessageModel;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.List;

@ApplicationScoped
public class GetChatHistoryUseQueryImp {

    @Inject MessageQueryImp messageQuery;

    public Uni<List<MessageModel>> execute(Long chatId, int pageIndex, int pageSize) {
        // Operación pura de consulta: Hibernate Reactive administra la sesión en modo lectura
        return messageQuery.findPagedByChatId(chatId, pageIndex, pageSize);
    }
}
