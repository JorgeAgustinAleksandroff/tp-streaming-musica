package unlar.edu.ar.musica.service;

import java.util.List;

import org.springframework.stereotype.Service;

import unlar.edu.ar.musica.model.Cancion;
import unlar.edu.ar.musica.strategy.EstrategiaRecomendacion;


@Service
public class RecomendacionService {

     private EstrategiaRecomendacion estrategia;

    public void setEstrategia(EstrategiaRecomendacion estrategia) {
        this.estrategia = estrategia;
    }

    public List<Cancion> recomendar(
            List<Cancion> catalogo,
            Cancion base
    ) {

        return estrategia.recomendar(catalogo, base);
    }

}
