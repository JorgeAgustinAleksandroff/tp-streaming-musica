package unlar.edu.ar.musica.service;

import org.springframework.stereotype.Service;
import unlar.edu.ar.musica.model.Productora;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductoraService {

    private List<Productora> productoras = new ArrayList<>();

    public List<Productora> listarTodas() {
        return productoras;
    }

    public void agregarProductora(Productora productora) {
        productoras.add(productora);
    }

    public Productora buscarPorId(String id) {
        return productoras.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public List<Productora> buscarPorNombre(String nombre) {
        return productoras.stream()
                .filter(p -> p.getNombre().toLowerCase().contains(nombre.toLowerCase()))
                .collect(Collectors.toList());
    }
}
