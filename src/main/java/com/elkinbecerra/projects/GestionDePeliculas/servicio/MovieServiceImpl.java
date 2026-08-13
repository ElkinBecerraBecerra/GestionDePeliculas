package com.elkinbecerra.projects.GestionDePeliculas.servicio;

import com.elkinbecerra.projects.GestionDePeliculas.entidad.Movie;
import com.elkinbecerra.projects.GestionDePeliculas.exception.ObjectNotFoundException;
import com.elkinbecerra.projects.GestionDePeliculas.repositorio.MovieRepository;
import com.elkinbecerra.projects.GestionDePeliculas.util.MovieGenre;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MovieServiceImpl implements MovieService {

    private final MovieRepository movieRepository;

    @Override
    public List<Movie> findAll() {
        return movieRepository.findAll();
    }

    @Override
    public List<Movie> findAllByTitle(String title) {
        return movieRepository.findByTitleContaining(title);
    }

    @Override
    public List<Movie> findAllByGenre(MovieGenre genre) {
        return movieRepository.findByGenre(genre);
    }

    @Override
    public List<Movie> findAllByGenreAndTitle(MovieGenre genre, String title) {
        return movieRepository.findByGenreAndTitle(genre, title);
    }

    @Override
    public Movie createOne(Movie movie) {
        return movieRepository.save(movie);
    }

    @Override
    public Movie updateOneById(Long id, Movie newMovie) {
        Movie oldMovie = this.findOneById(id);
        oldMovie.setGenre(newMovie.getGenre());
        oldMovie.setReleaseYear(newMovie.getReleaseYear());
        oldMovie.setTitle(newMovie.getTitle());
        oldMovie.setDirector(newMovie.getDirector());

        return movieRepository.save(oldMovie);
    }

    @Override
    public void deleteOneById(Long id) {
        Movie movie = this.findOneById(id);
        movieRepository.delete(movie);
    }

    @Override
    public Movie findOneById(Long id) {
        return movieRepository.findById(id)
                .orElseThrow(() -> new ObjectNotFoundException("movie: " + Long.toString(id)));
    }

}
