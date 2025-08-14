package com.tuorg.recetasapi.web;

import com.tuorg.recetasapi.domain.model.Receta;
import com.tuorg.recetasapi.service.RecetaService;
import com.tuorg.recetasapi.web.dto.RecetaCreateDTO;
import com.tuorg.recetasapi.web.dto.RecetaUpdateDTO;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Validated
@RestController
@RequestMapping("/api/recetas")
public class RecetaController {

    private final RecetaService service;

    public RecetaController(RecetaService service) {
        this.service = service;
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public Mono<Receta> crear(@Valid @RequestBody RecetaCreateDTO dto) {
        return service.crear(dto);
    }

    @GetMapping
    public Flux<Receta> listar(@RequestParam(value = "q", required = false) String q) {
        return service.listar(q);
    }

    @GetMapping("/{id}")
    public Mono<Receta> porId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public Mono<Receta> actualizar(@PathVariable Long id, @Valid @RequestBody RecetaUpdateDTO dto) {
        return service.actualizar(id, dto);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public Mono<Void> eliminar(@PathVariable Long id) {
        return service.eliminar(id);
    }
}
