package com.moviestar.moviestar.controller;

import com.moviestar.moviestar.model.Genre;
import com.moviestar.moviestar.service.GenreService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/genres")
public class GenreController {

    private final GenreService genreService;

    public GenreController(GenreService genreService) {
        this.genreService = genreService;
    }

    @GetMapping()
    public List<Genre> getMovieGenres() {
        return genreService.getGenres();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getMovieGenresById(@PathVariable Long id) {
        Genre genre = genreService.getMovieGenreById(id);

        return ResponseEntity.ok(genre);
    }

    @PostMapping()
    public Genre postMovieGenre(@RequestBody Genre genre) {
        return genreService.createGenre(genre);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMovieGenre(@PathVariable Long id) {
        genreService.deleteMovie(id);
        return ResponseEntity.noContent().build();
    }

}
