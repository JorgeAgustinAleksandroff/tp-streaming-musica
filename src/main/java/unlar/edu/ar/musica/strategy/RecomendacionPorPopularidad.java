
package unlar.edu.ar.musica.strategy;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import unlar.edu.ar.musica.model.Cancion;

public class RecomendacionPorPopularidad implements EstrategiaRecomendacion {

    @Override
    public List<Cancion> recomendar(
            List<Cancion> catalogo,
            Cancion base
    ) {

        return catalogo.stream()
                .sorted(
                        Comparator.comparingInt(
                                Cancion::getCantidadReproducciones
                        ).reversed()
                )
                .limit(5)
                .collect(Collectors.toList());
    }
}
