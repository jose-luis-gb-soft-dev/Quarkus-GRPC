package com.ejemplo.chat.infrastructure.adapters.out.persistence.queries;

import com.ejemplo.chat.infrastructure.entities.MessageModel;
import io.quarkus.hibernate.reactive.panache.PanacheRepository;
import io.smallrye.mutiny.Uni;
import io.quarkus.panache.common.Page;
import io.quarkus.panache.common.Sort;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.List;

@ApplicationScoped
public class MessageQueryImp implements PanacheRepository<MessageModel> {

  public Uni<List<MessageModel>> findByChatId(Long chatId) {
    return list("chat.id", Sort.ascending("sentAt"), chatId);
  }

  public Uni<List<MessageModel>> findPagedByChatId(Long chatId, int pageIndex, int pageSize) {
    return find("chat.id", Sort.descending("sentAt"), chatId)
            .page(Page.of(pageIndex, pageSize))
            .list();
  }
}
