package com.ejemplo.chat.application.use_cases;

import com.ejemplo.chat.application.commands.CreateChatCommand;
import com.ejemplo.chat.domain.entities.ChatEntity;
import com.ejemplo.chat.domain.types.ChatTypes;
import com.ejemplo.chat.infrastructure.adapters.out.persistence.repositories.ActorChatRepositoryImp;
import com.ejemplo.chat.infrastructure.adapters.out.persistence.repositories.ChatRepositoryImp;
import io.quarkus.hibernate.reactive.panache.Panache;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.UUID;

@ApplicationScoped
public class CreateDirectChatUseCaseImp {

    @Inject GetOrCreateActorUseCaseImp getOrCreateActorUseCase;
    @Inject ChatRepositoryImp chatRepo;
    @Inject ActorChatRepositoryImp actorChatRepo;

    public Uni<ChatEntity> execute(CreateChatCommand.Record data) {
        UUID creatorUserId = UUID.fromString(data.creatorUserId());
        UUID targetUserId = UUID.fromString(data.targetUserId());
        ChatTypes types = ChatTypes.DIRECT;

        return Uni.combine().all().unis(
            getOrCreateActorUseCase.execute(creatorUserId),
            getOrCreateActorUseCase.execute(targetUserId)
        ).asTuple()
        .chain(tuple -> {
            var creatorActor = tuple.getItem1();
            var targetActor = tuple.getItem2();

            return Panache.withTransaction(() -> 
                chatRepo.create(data, types)
                    .chain(chat -> 
                        actorChatRepo.linkActorToChat(creatorActor, chat, "MEMBER")
                            .chain(() -> actorChatRepo.linkActorToChat(targetActor, chat, "MEMBER"))
                            .replaceWith(chat)
                    )
            );
        });
    }
}