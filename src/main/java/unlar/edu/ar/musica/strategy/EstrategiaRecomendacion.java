package unlar.edu.ar.musica.strategy;

import java.util.List;

import unlar.edu.ar.musica.model.Cancion;

public interface EstrategiaRecomendacion {

    List<Cancion> recomendar(
            List<Cancion> catalogo,
            Cancion base
    );
}
