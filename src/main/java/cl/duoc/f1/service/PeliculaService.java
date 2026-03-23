package cl.duoc.f1.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import cl.duoc.f1.dto.PeliculaDTO;

@Service
public class PeliculaService {

    private List<PeliculaDTO> pelicula = new ArrayList<>();

    public PeliculaService()
    {
        pelicula.add(new PeliculaDTO(1, "Mi Película Favorita", 2020, "Director Ejemplo", "Drama", "Una breve descripción de la película."));
        pelicula.add(new PeliculaDTO(2, "El Padrino", 1972, "Francis Ford Coppola", "Crimen", "El patriarca de una dinastía del crimen organizado transfiere el control a su hijo."));
        pelicula.add(new PeliculaDTO(3, "Inception", 2010, "Christopher Nolan", "Ciencia Ficción", "Un ladrón roba secretos corporativos a través del uso de tecnología de sueños compartidos."));
        pelicula.add(new PeliculaDTO(4, "Forrest Gump", 1994, "Robert Zemeckis", "Drama", "La historia de Estados Unidos vista desde la perspectiva de un hombre noble y entrañable."));
        pelicula.add(new PeliculaDTO(5, "Matrix", 1999, "Lana Wachowski, Lilly Wachowski", "Acción", "Un hacker informático descubre la verdadera naturaleza de su realidad simulada."));
    }
    
    public List <PeliculaDTO> obtenerTodos()
    {
        return pelicula;
    }

    public PeliculaDTO obtenerPorID(int id) {
    for (PeliculaDTO pelicula : pelicula) { 
        if (pelicula.getId() == id) { 
            return pelicula; 
        }
    }
    return null; 
}

}
