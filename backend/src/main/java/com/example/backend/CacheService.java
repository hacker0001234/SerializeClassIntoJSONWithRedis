package com.example.backend;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.redis.core.ReactiveRedisTemplate;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class CacheService {

    private final ReactiveRedisTemplate<String, String> redisTemplate;
    private final UserJSONConverter userJSONConverter;

    public CacheService(@Qualifier("reactiveRedisTemplate") ReactiveRedisTemplate<String, String> redisTemplate, UserJSONConverter userJSONConverter) {
        this.redisTemplate = redisTemplate;
        this.userJSONConverter = userJSONConverter;
    }

    public Mono<Boolean> setValue(Long id, UserDTO value) {
        String key = "user:" + id;
        return userJSONConverter.toJson(value)
                .flatMap(json ->
                        redisTemplate.opsForValue().set(key, json)
                );
    }

    public Mono<UserDTO> getValue(Long id) {
        String key = "user:" + id;
        return redisTemplate.opsForValue().get(key)
                .flatMap(userJSONConverter::fromJson);
    }

    public Mono<Boolean> deleteValue(Long id) {
        String key = "user:" + id;
        return redisTemplate.opsForValue().delete(key);
    }

}
