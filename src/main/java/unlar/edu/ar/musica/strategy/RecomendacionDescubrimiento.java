package unlar.edu.ar.musica.strategy;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import unlar.edu.ar.musica.model.Cancion;

public class RecomendacionDescubrimiento implements EstrategiaRecomendacion {

    @Override
    public List<Cancion> recomendar(
            List<Cancion> catalogo,
            Cancion base
    ) {

        int anioActual = LocalDate.now().getYear();

        return catalogo.stream()
                .filter(c -> c.getCantidadReproducciones() < 1000)
                .filter(c ->
                        c.getFechaLanzamiento().getYear() >= anioActual - 2
                )
                .filter(c -> c.getGenero() != base.getGenero())
                .collect(Collectors.toList());
    }
}