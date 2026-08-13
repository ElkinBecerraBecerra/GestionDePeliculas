package com.elkinbecerra.projects.GestionDePeliculas.servicio;

import com.elkinbecerra.projects.GestionDePeliculas.entidad.Rating;
import com.elkinbecerra.projects.GestionDePeliculas.exception.ObjectNotFoundException;
import com.elkinbecerra.projects.GestionDePeliculas.repositorio.RatingRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RatingServiceImpl implements RantingService{
    
    private final RatingRepository ratingRepository;
    
    @Override
    public List<Rating> findAll() {
        return ratingRepository.findAll();
    }

    @Override
    public List<Rating> findAllByMovieId(Long movieId) {
        return ratingRepository.findByMovieId(movieId);
    }

    @Override
    public List<Rating> findAllByUserName(String userName) {
        return ratingRepository.findByUserUserName(userName);
    }

    @Override
    public Rating findOneById(Long id) {
        return ratingRepository.findById(id)
                .orElseThrow(()-> new ObjectNotFoundException("[rating: "+Long.toString(id) + "]"));
    }

    @Override
    public Rating createOne(Rating rating) {
        return ratingRepository.save(rating);
    }

    @Override
    public Rating updateOneById(Long id, Rating rating) {
        Rating oldRating = this.findOneById(id);
        
        oldRating.setUserId(rating.getUserId());
        oldRating.setMovieId(rating.getMovieId());
        
        return ratingRepository.save(oldRating);
    }

    @Override
    public void deleteOneById(Long id) {
        if(ratingRepository.existsById(id)){
            ratingRepository.deleteById(id);
            return;
        }
        throw new ObjectNotFoundException("[rating: "+Long.toString(id) + "]");
    }
    
}
