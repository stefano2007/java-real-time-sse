package com.stefano.java_real_time_sse.config;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;
import redis.clients.jedis.Jedis;
import redis.clients.jedis.JedisPool;

import static com.stefano.java_real_time_sse.util.Contants.REDIS_CHANNEL_NOTIFICACOES;

@Component
public class RedisListener {

    private final JedisPool jedisPool;
    private final RedisSubscriber subscriber;

    public RedisListener(JedisPool jedisPool,
                         RedisSubscriber subscriber) {
        this.jedisPool = jedisPool;
        this.subscriber = subscriber;
    }

    @PostConstruct
    public void start() {

        Thread.startVirtualThread(() -> {
            try (Jedis jedis = jedisPool.getResource()) {
                jedis.subscribe(subscriber, REDIS_CHANNEL_NOTIFICACOES);
            }
        });
    }
}