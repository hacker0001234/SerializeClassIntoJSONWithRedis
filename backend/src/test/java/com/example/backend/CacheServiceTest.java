package com.example.backend;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.GenericContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.utility.DockerImageName;
import reactor.test.StepVerifier;

import java.time.LocalDateTime;

@Testcontainers
@SpringBootTest
class CacheServiceTest {


    @Container
    static GenericContainer<?> redis =
            new GenericContainer<>(DockerImageName.parse("redis:7-alpine"))
                    .withExposedPorts(6379);


    @DynamicPropertySource
    static void redisProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.data.redis.host", redis::getHost);
        registry.add("spring.data.redis.port", () -> redis.getMappedPort(6379));
    }

    @Autowired
    CacheService cacheService;

    @Test
    void setAndGetUser() {
        UserDTO user = new UserDTO();
        user.setId(1L);
        user.setName("TestUser");
        user.setEmail("test@example.com");
        user.setCreatedAt(LocalDateTime.now());

        StepVerifier.create(
                        cacheService.setValue(user.getId(), user)
                                .flatMap(ok -> cacheService.getValue(user.getId()))
                )
                .expectNextMatches(u ->
                        u.getId().equals(1L) &&
                                u.getName().equals("TestUser") &&
                                u.getEmail().equals("test@example.com") &&
                                u.getCreatedAt() != null
                )
                .verifyComplete();
    }

    @Test
    void RemoveKey() {
        UserDTO user = new UserDTO();
        user.setId(2L);
        user.setName("ToDelete");
        user.setEmail("delete@example.com");
        user.setCreatedAt(LocalDateTime.now());

        StepVerifier.create(
                        cacheService.setValue(user.getId(), user)
                                .then(cacheService.deleteValue(user.getId()))
                                .then(cacheService.getValue(user.getId()))
                )
                .verifyComplete();
    }
}