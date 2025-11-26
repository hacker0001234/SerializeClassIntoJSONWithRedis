package com.example.backend;

import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@RestController
public class Controller {

    private final CacheService cacheService;

    public Controller(CacheService cacheService) {
        this.cacheService = cacheService;
    }

    @PostMapping("/add")
    public Mono<Boolean> add(@RequestBody UserDTO userDTO){
        userDTO.setCreatedAt(LocalDateTime.now());
        return cacheService.setValue(userDTO.getId(), userDTO);
    }

    @GetMapping("/get/{id}")
    public Mono<UserDTO> get(@PathVariable String id){
        return cacheService.getValue(Long.parseLong(id));
    }
}
