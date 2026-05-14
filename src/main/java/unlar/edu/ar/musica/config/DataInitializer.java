package unlar.edu.ar.musica.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import unlar.edu.ar.musica.model.*;
import unlar.edu.ar.musica.service.*;

import java.time.LocalDate;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(
            CancionService cancionService,
            ArtistaService artistaService,
            AlbumService albumService,
            ProductoraService productoraService
    ) {
        return args -> {

            Productora p1 = new Productora("Warner Music", "Estados Unidos");
            Productora p2 = new Productora("Sony Music", "Japón");

            Artista a1 = new Artista("Radiohead", "Reino Unido");
            Artista a2 = new Artista("Daft Punk", "Francia");

            Album album1 = new Album("OK Computer", LocalDate.of(1997, 5, 21), a1, p1);
            Album album2 = new Album("Random Access Memories", LocalDate.of(2013, 5, 17), a2, p2);

            Cancion c1 = new Cancion("Karma Police", a1, album1, p1, Genero.ROCK, 260, 4.8, LocalDate.of(1997, 5, 21));
            Cancion c2 = new Cancion("Paranoid Android", a1, album1, p1, Genero.ROCK, 380, 4.9, LocalDate.of(1997, 5, 21));
            Cancion c3 = new Cancion("Get Lucky", a2, album2, p2, Genero.ELECTRONICA, 360, 4.7, LocalDate.of(2013, 5, 17));

            c1.reproducir();
            c1.reproducir();

            c2.reproducir();

            c3.reproducir();
            c3.reproducir();
            c3.reproducir();

            productoraService.agregarProductora(p1);
            productoraService.agregarProductora(p2);

            artistaService.agregarArtista(a1);
            artistaService.agregarArtista(a2);

            albumService.agregarAlbum(album1);
            albumService.agregarAlbum(album2);

            cancionService.agregarCancion(c1);
            cancionService.agregarCancion(c2);
            cancionService.agregarCancion(c3);
        };
    }
}