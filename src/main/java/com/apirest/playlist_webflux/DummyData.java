package com.apirest.playlist_webflux;

import com.apirest.playlist_webflux.document.Playlist;
import com.apirest.playlist_webflux.repository.PlaylistRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class DummyData implements CommandLineRunner {

    private final PlaylistRepository repository;

    @Override
    public void run(String... args) throws Exception {
        repository.deleteAll()
                .thenMany(Flux.just("devdojo","decoder","alura")
                        .map(nome -> new Playlist(UUID.randomUUID().toString(), nome))
                        .flatMap(repository::save))
                .subscribe(System.out::println);
    }

}
