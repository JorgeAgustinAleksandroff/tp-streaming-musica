package unlar.edu.ar.musica.model;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Artista {

    private String id;
    private String nombre;
    private String nacionalidad;
    private List<Album> albumes;

    public Artista() {
        this.id = UUID.randomUUID().toString();
        this.albumes = new ArrayList<>();
    }

    public Artista(String nombre, String nacionalidad) {
        this.id = UUID.randomUUID().toString();
        this.nombre = nombre;
        this.nacionalidad = nacionalidad;
        this.albumes = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public List<Album> getAlbumes() {
        return albumes;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setNacionalidad(String nacionalidad) {
        this.nacionalidad = nacionalidad;
    }

    public void setAlbumes(List<Album> albumes) {
        this.albumes = albumes;
    }

    public void agregarAlbum(Album album) {
        this.albumes.add(album);
    }

}
