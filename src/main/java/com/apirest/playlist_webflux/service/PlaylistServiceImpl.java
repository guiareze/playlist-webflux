package com.apirest.playlist_webflux.service;

import com.apirest.playlist_webflux.document.Playlist;
import com.apirest.playlist_webflux.repository.PlaylistRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;

@Service
@RequiredArgsConstructor
public class PlaylistServiceImpl implements PlaylistService{

    private final PlaylistRepository repository;

    @Override
    public Flux<Playlist> findAll() {
        return repository.findAll();
    }

    @Override
    public Mono<Playlist> findById(String id) {
        // testar a execução de threads simultâneas por ser funcional-reativo
        System.out.println("Chegou request simultânea");
        return Mono.delay(Duration.ofSeconds(5)).then(repository.findById(id));
    }

    @Override
    public Mono<Playlist> save(Playlist playlist) {
        return repository.save(playlist);
    }

}
