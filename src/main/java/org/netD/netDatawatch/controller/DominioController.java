package org.netD.netDatawatch.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.netD.netDatawatch.model.Cliente;
import org.netD.netDatawatch.model.Dominio;
import org.netD.netDatawatch.service.ClienteService;
import org.netD.netDatawatch.service.DominioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Tag( name = "Dominios", description = "Operaciones Lectura para la administración de dominios")
@RestController
@RequestMapping("/api/alumnos")
@RequiredArgsConstructor
public class DominioController {
private final DominioService domserv;
    @Operation(summary = "Consultar todos los dominios", description = "Obtiene la lista completa de alumnos registrados")
    @GetMapping
    public ResponseEntity<List<Dominio>> findAll()
    {
        List<Dominio> domi = domserv.findAll( );
        return ResponseEntity.ok(domi);
    }
    @Operation(summary = "Consultar un dominio por ID", description = "Obtiene un dominio por su ID")
    @GetMapping("/{id}")
    public ResponseEntity<Dominio> findById(@PathVariable Long id)
    {
        return domserv.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

}
