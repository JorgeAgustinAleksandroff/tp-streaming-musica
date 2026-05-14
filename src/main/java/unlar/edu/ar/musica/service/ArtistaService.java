
package unlar.edu.ar.musica.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import unlar.edu.ar.musica.model.Artista;
import unlar.edu.ar.musica.model.Cancion;

@Service
public class ArtistaService {

    private List<Artista> artistas = new ArrayList<>();

    public List<Artista> listarTodos() {
        return artistas;
    }

    public void agregarArtista(Artista artista) {
        artistas.add(artista);
    }

    public Artista buscarPorId(String id) {

        return artistas.stream()
                .filter(a -> a.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public List<Artista> buscarPorNombre(String nombre) {

        return artistas.stream()
                .filter(a -> a.getNombre()
                        .toLowerCase()
                        .contains(nombre.toLowerCase()))
                .collect(Collectors.toList());
    }

    public Optional<Artista> artistaMasPopular(List<Cancion> canciones) {

        return canciones.stream()
                .collect(Collectors.groupingBy(
                        Cancion::getArtista,
                        Collectors.summingInt(Cancion::getCantidadReproducciones)
                ))
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey);
    }

    public List<Artista> ordenarPorNombre() {

        return artistas.stream()
                .sorted(Comparator.comparing(Artista::getNombre))
                .collect(Collectors.toList());

    }
}
