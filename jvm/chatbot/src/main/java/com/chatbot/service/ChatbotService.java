package com.chatbot.service;

import com.chatbot.model.Message;
import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.core.Single;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

@Service
public class ChatbotService {

    private static final List<String> RESPONSES = Arrays.asList(
        "Hello! How can I help you today?",
        "That's an interesting question!",
        "I'm here to assist you.",
        "Let me think about that...",
        "Could you tell me more about that?",
        "I understand what you're saying.",
        "That's a great point!"
    );

    private final Random random = new Random();

    /**
     * Process a message and return a response using RxJava Single
     */
    public Single<Message> processMessage(Message message) {
        return Single.fromCallable(() -> {
            String response = RESPONSES.get(random.nextInt(RESPONSES.size()));
            return new Message("bot", response, System.currentTimeMillis());
        });
    }

    /**
     * Process a message and return multiple responses as a stream using RxJava Observable
     */
    public Observable<Message> processMessageStream(Message message) {
        return Observable.fromIterable(RESPONSES)
            .map(response -> new Message("bot", response, System.currentTimeMillis()))
            .delay(response -> Observable.timer(1, java.util.concurrent.TimeUnit.SECONDS));
    }

    /**
     * Demonstrate RxJava operators by transforming and filtering messages
     */
    public Observable<String> analyzeMessage(Message message) {
        return Observable.just(message.getContent())
            .map(String::toLowerCase)
            .flatMap(content -> Observable.fromArray(content.split(" ")))
            .filter(word -> word.length() > 3)
            .distinct();
    }
}
