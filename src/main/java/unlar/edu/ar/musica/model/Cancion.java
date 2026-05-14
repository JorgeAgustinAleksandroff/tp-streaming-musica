package unlar.edu.ar.musica.model;

import java.time.LocalDate;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

public class Cancion {

     private String id;
    private String titulo;
    private Artista artista;
    private Album album;
    private Productora productora;
    private Genero genero;
    private int duracionSegundos;
    private AtomicInteger reproducciones;
    private double rating;
    private LocalDate fechaLanzamiento;

    public Cancion() {
        this.id = UUID.randomUUID().toString();
        this.reproducciones = new AtomicInteger(0);
    }

    public Cancion(String titulo, Artista artista, Album album, Productora productora,
                   Genero genero, int duracionSegundos, double rating, LocalDate fechaLanzamiento) {
        this.id = UUID.randomUUID().toString();
        this.titulo = titulo;
        this.artista = artista;
        this.album = album;
        this.productora = productora;
        this.genero = genero;
        this.duracionSegundos = duracionSegundos;
        this.reproducciones = new AtomicInteger(0);
        this.rating = rating;
        this.fechaLanzamiento = fechaLanzamiento;
    }

    public String getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public Artista getArtista() {
        return artista;
    }

    public Album getAlbum() {
        return album;
    }

    public Productora getProductora() {
        return productora;
    }

    public Genero getGenero() {
        return genero;
    }

    public int getDuracionSegundos() {
        return duracionSegundos;
    }

    public AtomicInteger getReproducciones() {
        return reproducciones;
    }

    public int getCantidadReproducciones() {
        return reproducciones.get();
    }

    public double getRating() {
        return rating;
    }

    public LocalDate getFechaLanzamiento() {
        return fechaLanzamiento;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setArtista(Artista artista) {
        this.artista = artista;
    }

    public void setAlbum(Album album) {
        this.album = album;
    }

    public void setProductora(Productora productora) {
        this.productora = productora;
    }

    public void setGenero(Genero genero) {
        this.genero = genero;
    }

    public void setDuracionSegundos(int duracionSegundos) {
        this.duracionSegundos = duracionSegundos;
    }

    public void setReproducciones(AtomicInteger reproducciones) {
        this.reproducciones = reproducciones;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public void setFechaLanzamiento(LocalDate fechaLanzamiento) {
        this.fechaLanzamiento = fechaLanzamiento;
    }

    public void reproducir() {
        this.reproducciones.incrementAndGet();
    }

}
