package com.moviestar.moviestar.service;

import com.moviestar.moviestar.exceptions.NotFoundResourceException;
import com.moviestar.moviestar.model.Genre;
import com.moviestar.moviestar.repository.GenreRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GenreService {

    public final GenreRepository genreRepository;

    public GenreService(GenreRepository genreRepository) {
        this.genreRepository = genreRepository;
    }

    public List<Genre> getGenres() {
        return genreRepository.findAll();
    }

    public Genre getMovieGenreById(Long id) {
        return genreRepository.findById(id)
                .orElseThrow(() -> new NotFoundResourceException("Genre with ID ["+id+"] not found."));
    }

    public Genre createGenre(Genre genre) {
        return genreRepository.save(genre);
    }

    public void deleteMovie(Long id) {
        if(genreRepository.existsById(id)) {
            throw new NotFoundResourceException("Genre with ID ["+id+"] not found.");
        }

        genreRepository.deleteById(id);
    }

}
