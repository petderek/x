package com.chatbot.grpc;

import com.chatbot.model.Message;
import com.chatbot.service.ChatbotService;
import io.grpc.stub.StreamObserver;
import org.springframework.stereotype.Component;

@Component
public class ChatbotGrpcService extends ChatbotServiceGrpc.ChatbotServiceImplBase {

    private final ChatbotService chatbotService;

    public ChatbotGrpcService(ChatbotService chatbotService) {
        this.chatbotService = chatbotService;
    }

    @Override
    public void sendMessage(ChatRequest request, StreamObserver<ChatResponse> responseObserver) {
        Message message = new Message(request.getUserId(), request.getMessage(), request.getTimestamp());

        chatbotService.processMessage(message)
            .subscribe(
                response -> {
                    ChatResponse grpcResponse = ChatResponse.newBuilder()
                        .setBotId(response.getUserId())
                        .setMessage(response.getContent())
                        .setTimestamp(response.getTimestamp())
                        .setStatus("SUCCESS")
                        .build();

                    responseObserver.onNext(grpcResponse);
                    responseObserver.onCompleted();
                },
                error -> {
                    responseObserver.onError(error);
                }
            );
    }

    @Override
    public void streamMessages(ChatRequest request, StreamObserver<ChatResponse> responseObserver) {
        Message message = new Message(request.getUserId(), request.getMessage(), request.getTimestamp());

        chatbotService.processMessageStream(message)
            .subscribe(
                response -> {
                    ChatResponse grpcResponse = ChatResponse.newBuilder()
                        .setBotId(response.getUserId())
                        .setMessage(response.getContent())
                        .setTimestamp(response.getTimestamp())
                        .setStatus("SUCCESS")
                        .build();

                    responseObserver.onNext(grpcResponse);
                },
                error -> {
                    responseObserver.onError(error);
                },
                () -> {
                    responseObserver.onCompleted();
                }
            );
    }
}
