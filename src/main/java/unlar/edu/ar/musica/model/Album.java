package unlar.edu.ar.musica.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Album {

     private String id;
    private String titulo;
    private LocalDate fechaLanzamiento;
    private Artista artista;
    private Productora productora;
    private List<Cancion> canciones;

    public Album() {
        this.id = UUID.randomUUID().toString();
        this.canciones = new ArrayList<>();
    }

    public Album(String titulo, LocalDate fechaLanzamiento, Artista artista, Productora productora) {
        this.id = UUID.randomUUID().toString();
        this.titulo = titulo;
        this.fechaLanzamiento = fechaLanzamiento;
        this.artista = artista;
        this.productora = productora;
        this.canciones = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public LocalDate getFechaLanzamiento() {
        return fechaLanzamiento;
    }

    public Artista getArtista() {
        return artista;
    }

    public Productora getProductora() {
        return productora;
    }

    public List<Cancion> getCanciones() {
        return canciones;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setFechaLanzamiento(LocalDate fechaLanzamiento) {
        this.fechaLanzamiento = fechaLanzamiento;
    }

    public void setArtista(Artista artista) {
        this.artista = artista;
    }

    public void setProductora(Productora productora) {
        this.productora = productora;
    }

    public void setCanciones(List<Cancion> canciones) {
        this.canciones = canciones;
    }

    public void agregarCancion(Cancion cancion) {
        this.canciones.add(cancion);
    }

}
