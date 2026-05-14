package unlar.edu.ar.musica.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import unlar.edu.ar.musica.model.Cancion;
import unlar.edu.ar.musica.model.Genero;

@Service
public class CancionService {

    private List<Cancion> canciones = new ArrayList<>();

    public List<Cancion> listarTodas() {
        return canciones;
    }

    public void agregarCancion(Cancion cancion) {
        canciones.add(cancion);
    }

    public Cancion buscarPorId(String id) {

        return canciones.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public List<Cancion> buscar(String titulo, String artista) {

        return canciones.stream()
                .filter(c -> titulo == null ||
                        c.getTitulo().toLowerCase().contains(titulo.toLowerCase()))
                .filter(c -> artista == null ||
                        c.getArtista().getNombre().toLowerCase().contains(artista.toLowerCase()))
                .collect(Collectors.toList());
    }

    public Cancion reproducir(String id) {

        Cancion cancion = buscarPorId(id);

        if (cancion != null) {
            cancion.reproducir();
        }

        return cancion;
    }

    public List<Cancion> top10MasReproducidas() {

        return canciones.stream()
                .sorted(
                        Comparator.comparingInt(
                                Cancion::getCantidadReproducciones
                        ).reversed()
                )
                .limit(10)
                .collect(Collectors.toList());
    }

    public Map<Genero, Double> promedioDuracionPorGenero() {

        return canciones.stream()
                .collect(Collectors.groupingBy(
                        Cancion::getGenero,
                        Collectors.averagingInt(Cancion::getDuracionSegundos)
                ));
    }

    public List<Cancion> ordenarPorArtistaYFecha() {

        return canciones.stream()
                .sorted(
                        Comparator.comparing(
                                (Cancion c) -> c.getArtista().getNombre()
                        )
                        .thenComparing(Cancion::getFechaLanzamiento)
                        .reversed()
                )
                .collect(Collectors.toList());
    }

    public List<Cancion> busquedaLineal(
            Genero genero,
            int anio,
            double rating
    ) {

        return canciones.stream()
                .filter(c -> c.getGenero() == genero)
                .filter(c -> c.getFechaLanzamiento().getYear() > anio)
                .filter(c -> c.getRating() > rating)
                .collect(Collectors.toList());
    }

    public Cancion busquedaBinariaPorTitulo(String titulo) {

        List<Cancion> ordenadas = canciones.stream()
                .sorted(Comparator.comparing(Cancion::getTitulo))
                .collect(Collectors.toList());

        int izquierda = 0;
        int derecha = ordenadas.size() - 1;

        while (izquierda <= derecha) {

            int medio = (izquierda + derecha) / 2;

            Cancion actual = ordenadas.get(medio);

            int comparacion = actual.getTitulo()
                    .compareToIgnoreCase(titulo);

            if (comparacion == 0) {
                return actual;
            }

            if (comparacion < 0) {
                izquierda = medio + 1;
            } else {
                derecha = medio - 1;
            }
        }

        return null;
    }

}
