package unlar.edu.ar.musica.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import unlar.edu.ar.musica.model.Cancion;
import unlar.edu.ar.musica.service.CancionService;
import unlar.edu.ar.musica.service.RecomendacionService;
import unlar.edu.ar.musica.strategy.RecomendacionDescubrimiento;
import unlar.edu.ar.musica.strategy.RecomendacionPorGenero;
import unlar.edu.ar.musica.strategy.RecomendacionPorPopularidad;

import java.util.List;

@RestController
@RequestMapping("/api/recomendaciones")
public class RecomendacionController {

    private final CancionService cancionService;
    private final RecomendacionService recomendacionService;

    public RecomendacionController(
            CancionService cancionService,
            RecomendacionService recomendacionService
    ) {
        this.cancionService = cancionService;
        this.recomendacionService = recomendacionService;
    }

    @GetMapping("/{tipo}/{idCancion}")
    public ResponseEntity<List<Cancion>> recomendar(
            @PathVariable String tipo,
            @PathVariable String idCancion
    ) {
        Cancion base = cancionService.buscarPorId(idCancion);

        if (base == null) {
            return ResponseEntity.notFound().build();
        }

        if (tipo.equalsIgnoreCase("genero")) {
            recomendacionService.setEstrategia(new RecomendacionPorGenero());
        } else if (tipo.equalsIgnoreCase("popularidad")) {
            recomendacionService.setEstrategia(new RecomendacionPorPopularidad());
        } else if (tipo.equalsIgnoreCase("descubrimiento")) {
            recomendacionService.setEstrategia(new RecomendacionDescubrimiento());
        } else {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok(
                recomendacionService.recomendar(
                        cancionService.listarTodas(),
                        base
                )
        );
    }
}
