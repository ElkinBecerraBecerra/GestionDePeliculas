package com.elkinbecerra.projects.GestionDePeliculas.repositorio;

import com.elkinbecerra.projects.GestionDePeliculas.entidad.Movie;
import com.elkinbecerra.projects.GestionDePeliculas.util.MovieGenre;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<Movie, Long>{
     
    List<Movie> findByTitleContaining(String title);
    
    List<Movie> findByGenre(MovieGenre genre);
    
    List<Movie> findByGenreAndTitle(MovieGenre genre, String title);
}
