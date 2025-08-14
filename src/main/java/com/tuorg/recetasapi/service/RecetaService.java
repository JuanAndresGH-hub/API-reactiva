package com.tuorg.recetasapi.service;

import com.tuorg.recetasapi.domain.model.Receta;
import com.tuorg.recetasapi.domain.repo.RecetaRepository;
import com.tuorg.recetasapi.web.dto.RecetaCreateDTO;
import com.tuorg.recetasapi.web.dto.RecetaUpdateDTO;
import com.tuorg.recetasapi.web.mapper.RecetaMapper;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class RecetaService {

    private final RecetaRepository repo;

    public RecetaService(RecetaRepository repo) {
        this.repo = repo;
    }

    public Mono<Receta> crear(RecetaCreateDTO dto) {
        return repo.save(RecetaMapper.fromCreate(null, dto));
    }

    public Flux<Receta> listar(String q) {
        if (q == null || q.isBlank()) return repo.findAll();
        return repo.findByNombreContainingIgnoreCase(q);
    }

    public Mono<Receta> buscarPorId(Long id) {
        return repo.findById(id);
    }

    public Mono<Receta> actualizar(Long id, RecetaUpdateDTO dto) {
        return repo.findById(id)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("Receta no encontrada: " + id)))
                .flatMap(old -> repo.save(RecetaMapper.fromUpdate(id, old, dto)));
    }

    public Mono<Void> eliminar(Long id) {
        return repo.deleteById(id);
    }
}
