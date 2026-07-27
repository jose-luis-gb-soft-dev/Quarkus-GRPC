package com.ejemplo.chat.infrastructure.adapters.in.grpc.services;

import com.ejemplo.chat.application.use_cases.CreateDirectChatUseCaseImp;
import com.ejemplo.chat.application.use_cases.DeleteChatUseCaseImp;
import com.ejemplo.chat.application.use_cases.GetOrCreateActorUseCaseImp;
import com.ejemplo.chat.application.use_cases.UpdateTitleChatUseCaseImp;
import com.ejemplo.chat.infrastructure.adapters.in.grpc.ActorResponse;
import com.ejemplo.chat.infrastructure.adapters.in.grpc.ChatResponse;
import com.ejemplo.chat.infrastructure.adapters.in.grpc.CreateDirectChatRequest;
import com.ejemplo.chat.infrastructure.adapters.in.grpc.DeleteChatRequest;
import com.ejemplo.chat.infrastructure.adapters.in.grpc.DeleteChatResponse;
import com.ejemplo.chat.infrastructure.adapters.in.grpc.MutinyChatServiceGrpc;
import com.ejemplo.chat.infrastructure.adapters.in.grpc.RegisterActorRequest;
import com.ejemplo.chat.infrastructure.adapters.in.grpc.UpdateChatTitleRequest;
import com.ejemplo.chat.infrastructure.adapters.in.grpc.mappers.CreateActorGrpcMapper;
import com.ejemplo.chat.infrastructure.adapters.in.grpc.mappers.CreateDirectChatGrpcMapper;

import static com.ejemplo.chat.infrastructure.adapters.in.grpc.validators.RequestStringValidators.validateUuid;

import io.grpc.Status;
import io.quarkus.grpc.GrpcService;
import io.quarkus.hibernate.reactive.panache.common.WithSession;
import io.smallrye.mutiny.Uni;
import jakarta.inject.Inject;

@GrpcService
public class ChatGrpcService extends MutinyChatServiceGrpc.ChatServiceImplBase {

    @Inject CreateActorGrpcMapper createActorGrpcMapper;
    @Inject CreateDirectChatGrpcMapper createDirectChatGrpcMapper;

    @Inject GetOrCreateActorUseCaseImp getOrCreateActorUseCase;
    @Inject CreateDirectChatUseCaseImp createDirectChatUseCase;
    @Inject UpdateTitleChatUseCaseImp updateChatTitleUseCase;
    @Inject DeleteChatUseCaseImp deleteChatUseCase;

    @Override
    @WithSession
    public Uni<ActorResponse> registerActor(RegisterActorRequest request) {
        validateUuid("user_id", request.getUserId());
        var command = createActorGrpcMapper.toCommand(request.getUserId());
        return getOrCreateActorUseCase.execute(command)
            .map(actor -> createActorGrpcMapper.toResponse(actor))
            .onFailure(IllegalArgumentException.class).transform(err -> 
                Status.INVALID_ARGUMENT.withDescription(err.getMessage()).asRuntimeException()
            );
    }

    @Override
    @WithSession
    public Uni<ChatResponse> createDirectChat(CreateDirectChatRequest request) {
        validateUuid("creator_user_id", request.getCreatorUserId());
        validateUuid("target_user_id", request.getTargetUserId());

        var command = createDirectChatGrpcMapper.toCommand(request);
        return createDirectChatUseCase.execute(command)
            .map(createDirectChatGrpcMapper::toResponse)
            .onFailure(IllegalArgumentException.class).transform(err -> 
                Status.INVALID_ARGUMENT.withDescription(err.getMessage()).asRuntimeException()
            );
    }

    @Override
    @WithSession
    public Uni<ChatResponse> updateChatTitle(UpdateChatTitleRequest request) {
        return updateChatTitleUseCase.execute(request.getChatId(), request.getNewTitle())
            .map(chat -> {
                return ChatResponse.newBuilder()
                    .setChatId(chat.id)
                    .setChatType(chat.chatType.toString())
                    .build();
            })
            .onFailure(IllegalArgumentException.class).transform(err -> 
                Status.INVALID_ARGUMENT.withDescription(err.getMessage()).asRuntimeException()
            );
    }

    @Override
    @WithSession
    public Uni<DeleteChatResponse> deleteChat(DeleteChatRequest request) {
        return deleteChatUseCase.execute(request.getChatId())
            .map((ok) -> DeleteChatResponse.newBuilder()
                .setMessage("La Eliminación se ha completado")
                .build()
            )
            .onFailure(IllegalArgumentException.class).transform(err -> 
                Status.INVALID_ARGUMENT.withDescription(err.getMessage()).asRuntimeException()
            );
    }
}