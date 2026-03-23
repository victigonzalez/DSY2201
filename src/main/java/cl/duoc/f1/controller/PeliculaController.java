package cl.duoc.f1.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.duoc.f1.dto.PeliculaDTO;
import cl.duoc.f1.service.PeliculaService;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/microservicio/peliculas")
public class PeliculaController {

    private final PeliculaService service;

    public PeliculaController(PeliculaService service)
    {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity <List<PeliculaDTO>> readALL()
    {
        return ResponseEntity.ok(service.obtenerTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> read(@PathVariable("id")int id)
    {
        PeliculaDTO pelicula = service.obtenerPorID(id);
        if (pelicula == null) {

			return ResponseEntity.notFound().build();
		}

		return ResponseEntity.ok(pelicula);
    }
    
    

}
