package com.stefano.java_real_time_sse.controller;

import com.stefano.java_real_time_sse.config.RedisSubscriber;
import com.stefano.java_real_time_sse.model.request.MensagemRequest;
import com.stefano.java_real_time_sse.service.RedisPublisherService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

@RestController
public class SseController {

    private final RedisSubscriber subscriber;
    private final RedisPublisherService publisherService;

    public SseController(RedisSubscriber subscriber, RedisPublisherService publisherService) {
        this.subscriber = subscriber;
        this.publisherService = publisherService;
    }

    @GetMapping(value = "/api/stream/redis",
            produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public SseEmitter streamEventsRedis() {

        SseEmitter emitter = new SseEmitter(0L);

        subscriber.addEmitter(emitter);

        return emitter;
    }

    @PostMapping(value = "/api/publisher/redis")
    public ResponseEntity<?> publishEventRedis(@RequestBody MensagemRequest request) {
        publisherService.publicar(request.mensagem());

        return ResponseEntity.ok("Mensagem publicada com sucesso");
    }
}