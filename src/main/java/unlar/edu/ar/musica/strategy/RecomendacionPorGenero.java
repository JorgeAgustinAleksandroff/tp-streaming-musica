package unlar.edu.ar.musica.strategy;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import unlar.edu.ar.musica.model.Cancion;

public class RecomendacionPorGenero implements EstrategiaRecomendacion {

    @Override
    public List<Cancion> recomendar(
            List<Cancion> catalogo,
            Cancion base
    ) {

        return catalogo.stream()
                .filter(c -> c.getGenero() == base.getGenero())
                .filter(c -> !c.getId().equals(base.getId()))
                .sorted(
                        Comparator.comparing(
                                Cancion::getRating
                        ).reversed()
                )
                .collect(Collectors.toList());
    }
}