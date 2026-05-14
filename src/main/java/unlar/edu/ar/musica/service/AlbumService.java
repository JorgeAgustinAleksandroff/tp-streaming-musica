package unlar.edu.ar.musica.service;

import org.springframework.stereotype.Service;
import unlar.edu.ar.musica.model.Album;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AlbumService {

    private List<Album> albumes = new ArrayList<>();

    public List<Album> listarTodos() {
        return albumes;
    }

    public void agregarAlbum(Album album) {
        albumes.add(album);
    }

    public Album buscarPorId(String id) {
        return albumes.stream()
                .filter(a -> a.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public List<Album> buscarPorTitulo(String titulo) {
        return albumes.stream()
                .filter(a -> a.getTitulo().toLowerCase().contains(titulo.toLowerCase()))
                .collect(Collectors.toList());
    }
}