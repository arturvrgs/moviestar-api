package com.moviestar.moviestar.service;

import com.moviestar.moviestar.exceptions.NotFoundResourceException;
import com.moviestar.moviestar.model.Genre;
import com.moviestar.moviestar.model.Movie;
import com.moviestar.moviestar.repository.GenreRepository;
import com.moviestar.moviestar.repository.MovieRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class MovieService {

    private final MovieRepository movieRepository;
    private final GenreRepository genreRepository;

    public MovieService(MovieRepository movieRepository, GenreRepository genreRepositor) {
        this.movieRepository = movieRepository;
        this.genreRepository = genreRepositor;
    }

    public List<Movie> getMovies() {
        return movieRepository.findAll();
    }

    public Movie getMovieById(Long id) {
        return movieRepository.findById(id)
                .orElseThrow(() -> new NotFoundResourceException("Movie with ID ["+id+"] not found."));
    }

    public Movie createMovie(Movie movie) {
        if(movie.getGenres() != null && !movie.getGenres().isEmpty()) {

            List<Genre> genres = new ArrayList<>();

            for(Genre genre : movie.getGenres()) {
                Genre existingGenre =  genreRepository.findById(genre.getId())
                        .orElseThrow(() -> new NotFoundResourceException("Genre with ID ["+genre.getId()+"] not found."));

                genres.add(existingGenre);
            }

            movie.setGenres(genres);
        }

        return movieRepository.save(movie);
    }

    public void deleteMovie(Long id) {

        if(!movieRepository.existsById(id)) {
            throw new NotFoundResourceException("Movie with ID ["+id+"] not found.");
        }

        movieRepository.deleteById(id);
    }
}
