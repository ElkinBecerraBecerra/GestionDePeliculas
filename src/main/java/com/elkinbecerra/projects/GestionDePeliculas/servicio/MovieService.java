package com.elkinbecerra.projects.GestionDePeliculas.servicio;

import com.elkinbecerra.projects.GestionDePeliculas.entidad.Movie;
import com.elkinbecerra.projects.GestionDePeliculas.util.MovieGenre;
import java.util.List;

public interface MovieService {
    
    List<Movie> findAll();
    
    List<Movie> findAllByTitle(String title);
    
    List<Movie> findAllByGenre(MovieGenre genre);
    
    List<Movie> findAllByGenreAndTitle(MovieGenre genre, String title);
    
    Movie createOne(Movie movie);
    
    Movie updateOneById(Long id, Movie movie);
    
    void deleteOneById(Long id);
    
    Movie findOneById(Long id);
}
