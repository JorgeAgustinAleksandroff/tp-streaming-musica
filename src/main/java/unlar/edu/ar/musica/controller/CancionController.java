package unlar.edu.ar.musica.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import unlar.edu.ar.musica.model.Cancion;
import unlar.edu.ar.musica.service.CancionService;

import java.util.List;

@RestController
@RequestMapping("/api/canciones")
public class CancionController {

    private final CancionService cancionService;

    public CancionController(CancionService cancionService) {
        this.cancionService = cancionService;
    }

    @GetMapping
    public ResponseEntity<List<Cancion>> listarTodas() {
        return ResponseEntity.ok(cancionService.listarTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cancion> buscarPorId(@PathVariable String id) {
        Cancion cancion = cancionService.buscarPorId(id);

        if (cancion == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(cancion);
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<Cancion>> buscar(
            @RequestParam(required = false) String titulo,
            @RequestParam(required = false) String artista
    ) {
        return ResponseEntity.ok(cancionService.buscar(titulo, artista));
    }

    @PostMapping("/{id}/reproducir")
    public ResponseEntity<Cancion> reproducir(@PathVariable String id) {
        Cancion cancion = cancionService.reproducir(id);

        if (cancion == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(cancion);
    }

    @GetMapping("/top10")
    public ResponseEntity<List<Cancion>> top10() {
        return ResponseEntity.ok(cancionService.top10MasReproducidas());
    }

    @GetMapping("/ordenadas")
    public ResponseEntity<List<Cancion>> ordenarPorArtistaYFecha() {
        return ResponseEntity.ok(cancionService.ordenarPorArtistaYFecha());
    }

    @GetMapping("/binaria")
    public ResponseEntity<Cancion> busquedaBinaria(@RequestParam String titulo) {
        Cancion cancion = cancionService.busquedaBinariaPorTitulo(titulo);

        if (cancion == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(cancion);
    }

}
