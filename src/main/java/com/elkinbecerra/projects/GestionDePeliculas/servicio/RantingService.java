package com.elkinbecerra.projects.GestionDePeliculas.servicio;

import com.elkinbecerra.projects.GestionDePeliculas.entidad.Rating;
import java.util.List;

public interface RantingService{
    
    List<Rating> findAll();
    
    List<Rating> findAllByMovieId(Long movieId);
    
    List<Rating> findAllByUserName(String userName);
    
    Rating findOneById(Long id);
    
    Rating createOne(Rating rating);
    
    Rating updateOneById(Long id, Rating rating);
    
    void deleteOneById(Long id);
    
}
