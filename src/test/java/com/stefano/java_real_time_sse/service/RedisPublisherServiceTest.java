package com.stefano.java_real_time_sse.service;

import com.stefano.java_real_time_sse.service.RedisPublisherService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import redis.clients.jedis.Jedis;
import redis.clients.jedis.JedisPool;

import static com.stefano.java_real_time_sse.util.Contants.REDIS_CHANNEL_NOTIFICACOES;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class RedisPublisherServiceTest {

    private JedisPool jedisPool;
    private Jedis jedis;
    private RedisPublisherService publisherService;

    @BeforeEach
    void setUp() {
        jedisPool = mock(JedisPool.class);
        jedis = mock(Jedis.class);
        when(jedisPool.getResource()).thenReturn(jedis);
        publisherService = new RedisPublisherService(jedisPool);
    }

    @Test
    void publicarShouldPublishMessageOnRedisChannel() {
        assertDoesNotThrow(() -> publisherService.publicar("teste"));

        verify(jedis).publish(REDIS_CHANNEL_NOTIFICACOES, "teste");
        verify(jedis).close();
    }
}
