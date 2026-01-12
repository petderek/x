package com.chatbot.api;

import com.chatbot.model.Message;
import com.chatbot.service.ChatbotService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/chat")
public class ChatbotController {

    private final ChatbotService chatbotService;

    public ChatbotController(ChatbotService chatbotService) {
        this.chatbotService = chatbotService;
    }

    /**
     * REST endpoint to send a message and get a single response
     */
    @PostMapping("/message")
    public Mono<Message> sendMessage(@RequestBody Message message) {
        return Mono.fromCompletionStage(
            chatbotService.processMessage(message)
                .toCompletionStage()
        );
    }

    /**
     * REST endpoint with Server-Sent Events for streaming responses
     */
    @PostMapping(value = "/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<Message> streamMessages(@RequestBody Message message) {
        return Flux.from(
            org.reactivestreams.adapters.RxJava3Adapter.observableToPublisher(
                chatbotService.processMessageStream(message)
            )
        ).delayElements(Duration.ofSeconds(1));
    }

    /**
     * REST endpoint to analyze a message and return keywords
     */
    @PostMapping("/analyze")
    public Mono<List<String>> analyzeMessage(@RequestBody Message message) {
        return Mono.fromCompletionStage(
            chatbotService.analyzeMessage(message)
                .toList()
                .toCompletionStage()
        );
    }

    /**
     * Health check endpoint
     */
    @GetMapping("/health")
    public Mono<String> health() {
        return Mono.just("Chatbot API is running!");
    }
}
