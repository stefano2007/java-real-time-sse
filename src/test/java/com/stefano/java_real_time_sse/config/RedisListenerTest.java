package com.stefano.java_real_time_sse.config;

import com.stefano.java_real_time_sse.config.RedisListener;
import com.stefano.java_real_time_sse.config.RedisSubscriber;
import org.junit.jupiter.api.Test;
import redis.clients.jedis.Jedis;
import redis.clients.jedis.JedisPool;

import static com.stefano.java_real_time_sse.util.Contants.REDIS_CHANNEL_NOTIFICACOES;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class RedisListenerTest {

    @Test
    void startShouldSubscribeToRedisChannel() throws InterruptedException {
        JedisPool jedisPool = mock(JedisPool.class);
        Jedis jedis = mock(Jedis.class);
        RedisSubscriber subscriber = mock(RedisSubscriber.class);

        when(jedisPool.getResource()).thenReturn(jedis);

        RedisListener listener = new RedisListener(jedisPool, subscriber);
        listener.start();

        Thread.sleep(200);

        verify(jedis).subscribe(subscriber, REDIS_CHANNEL_NOTIFICACOES);
    }
}
