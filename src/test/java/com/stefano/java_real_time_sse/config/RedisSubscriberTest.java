package com.stefano.java_real_time_sse.config;

import com.stefano.java_real_time_sse.config.RedisSubscriber;
import org.junit.jupiter.api.Test;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

class RedisSubscriberTest {

    @Test
    void onMessageShouldSendEventToRegisteredEmitter() throws IOException {
        RedisSubscriber subscriber = new RedisSubscriber();
        SseEmitter emitter = mock(SseEmitter.class);

        subscriber.addEmitter(emitter);
        subscriber.onMessage("notificacoes", "evento de teste");

        verify(emitter).send(any(SseEmitter.SseEventBuilder.class));
    }
}
