package com.elkinbecerra.projects.GestionDePeliculas.controlador;

import com.elkinbecerra.projects.GestionDePeliculas.entidad.Movie;
import com.elkinbecerra.projects.GestionDePeliculas.servicio.MovieService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/movies")
@RequiredArgsConstructor
public class MovieController {
    
    private final MovieService movieService;
    
    @GetMapping
    public List<Movie> findAll(){
        return movieService.findAll();
    }
    
    @GetMapping("/{id}")
    public Movie findOneById(@PathVariable Long id){
        return movieService.findOneById(id);
    }
    
}
