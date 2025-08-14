package com.tuorg.recetasapi.domain.repo;

import com.tuorg.recetasapi.domain.model.Receta;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

public interface RecetaRepository extends ReactiveCrudRepository<Receta, Long> {
    Flux<Receta> findByNombreContainingIgnoreCase(String nombre);
}
