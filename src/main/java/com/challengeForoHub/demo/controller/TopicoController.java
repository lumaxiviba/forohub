package com.challengeForoHub.demo.controller;

import com.challengeForoHub.demo.domain.topico.DatosActualizacionTopico;
import com.challengeForoHub.demo.domain.topico.DatosRegistroTopico;
import com.challengeForoHub.demo.domain.topico.Topico;
import com.challengeForoHub.demo.domain.topico.TopicoRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoRepository repository;

    @PostMapping
    @Transactional
    public ResponseEntity<Topico> registrar(@RequestBody @Valid DatosRegistroTopico datos, UriComponentsBuilder uriComponentsBuilder) {
        Topico topico = new Topico(datos);
        repository.save(topico);

        var uri = uriComponentsBuilder
                .path("/topicos/{id}")
                .buildAndExpand(topico.getId())
                .toUri();

        return ResponseEntity.created(uri).body(topico);
    }

    @GetMapping
    public List<Topico> listar() {
        return repository.findAll();
    }

    @PutMapping
    @Transactional
    public void actualizar(@RequestBody @Valid DatosActualizacionTopico datos) {
        Topico topico = repository.getReferenceById(datos.id());
        topico.actualizarInformaciones(datos);
    }

    @DeleteMapping("/{id}")
    @Transactional
    public void eliminar(@PathVariable Long id) {
        repository.deleteById(id);
    }
}