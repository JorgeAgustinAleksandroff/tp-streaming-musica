package unlar.edu.ar.musica.model;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Productora {

     private String id;
    private String nombre;
    private String pais;
    private List<Album> albumes;

    public Productora() {
        this.id = UUID.randomUUID().toString();
        this.albumes = new ArrayList<>();
    }

    public Productora(String nombre, String pais) {
        this.id = UUID.randomUUID().toString();
        this.nombre = nombre;
        this.pais = pais;
        this.albumes = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getPais() {
        return pais;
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

    public void setPais(String pais) {
        this.pais = pais;
    }

    public void setAlbumes(List<Album> albumes) {
        this.albumes = albumes;
    }

    public void agregarAlbum(Album album) {
        this.albumes.add(album);
    }

}
