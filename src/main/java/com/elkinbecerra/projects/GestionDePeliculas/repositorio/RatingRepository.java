package com.elkinbecerra.projects.GestionDePeliculas.repositorio;

import com.elkinbecerra.projects.GestionDePeliculas.entidad.Rating;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RatingRepository extends JpaRepository<Rating, Long>{
    
    List<Rating> findByMovieId(Long id);
    
    List<Rating> findByUserUserName(String username);
}
