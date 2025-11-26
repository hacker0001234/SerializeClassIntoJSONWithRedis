package com.example.backend;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class UserJSONConverter {

    private static final ObjectMapper objectMapper = new ObjectMapper()
            .registerModule(new JavaTimeModule())
            .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);


    public Mono<String> toJson(UserDTO user) {
        return Mono.fromCallable(() -> objectMapper.writeValueAsString(user));
    }

    public Mono<UserDTO> fromJson(String json) {
        return Mono.fromCallable(() -> objectMapper.readValue(json, UserDTO.class));
    }
}
