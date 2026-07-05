package com.stefano.java_real_time_sse.service;

import org.springframework.stereotype.Service;
import redis.clients.jedis.Jedis;
import redis.clients.jedis.JedisPool;

import static com.stefano.java_real_time_sse.util.Contants.REDIS_CHANNEL_NOTIFICACOES;

@Service
public class RedisPublisherService {

    private final JedisPool jedisPool;

    public RedisPublisherService(JedisPool jedisPool) {
        this.jedisPool = jedisPool;
    }

    public void publicar(String mensagem) {

        try (Jedis jedis = jedisPool.getResource()) {
            jedis.publish(REDIS_CHANNEL_NOTIFICACOES, mensagem);
            System.out.println("Mensagem publicada no canal Redis: " + mensagem);
        }
    }
}
