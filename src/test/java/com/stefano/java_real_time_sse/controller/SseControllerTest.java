package com.stefano.java_real_time_sse.controller;

import com.stefano.java_real_time_sse.config.RedisSubscriber;
import com.stefano.java_real_time_sse.controller.SseController;
import com.stefano.java_real_time_sse.model.request.MensagemRequest;
import com.stefano.java_real_time_sse.service.RedisPublisherService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

class SseControllerTest {

    private RedisSubscriber subscriber;
    private RedisPublisherService publisherService;
    private SseController controller;

    @BeforeEach
    void setUp() {
        subscriber = mock(RedisSubscriber.class);
        publisherService = mock(RedisPublisherService.class);
        controller = new SseController(subscriber, publisherService);
    }

    @Test
    void streamEventsRedisShouldRegisterEmitterInSubscriber() {
        SseEmitter emitter = controller.streamEventsRedis();

        assertNotNull(emitter);
        verify(subscriber).addEmitter(emitter);
    }

    @Test
    void publishEventRedisShouldCallPublisherService() {
        MensagemRequest request = new MensagemRequest("mensagem de teste");

        ResponseEntity<?> response = controller.publishEventRedis(request);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Mensagem publicada com sucesso", response.getBody());
        verify(publisherService).publicar("mensagem de teste");
    }
}
