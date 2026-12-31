package com.workintech.s19d1.controller;

import com.workintech.s19d1.entity.Actor;
import com.workintech.s19d1.entity.Movie;
import com.workintech.s19d1.service.MovieService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import com.workintech.s19d1.util.HollywoodValidation;

import java.util.List;

@RestController
@RequestMapping("/movies")
@RequiredArgsConstructor
@Slf4j
public class MovieController {

    private final MovieService movieService;

    @GetMapping
    public List<Movie> findAll() {
        return movieService.findAll();
    }

    @GetMapping("/{id}")
    public Movie findById(@PathVariable Long id) {
        return movieService.findById(id);
    }

    @PostMapping
    public Movie save(@RequestBody Movie movie) {

        if (movie.getActors() != null) {
            for (Actor actor : movie.getActors()) {
                movie.addActor(actor);
            }
        }

        HollywoodValidation.validateMovie(movie);
        return movieService.save(movie);
    }

    @PutMapping("/{id}")
    public Movie update(
            @PathVariable Long id,
            @RequestBody Movie newMovie
    ) {

        Movie existingMovie = movieService.findById(id);

        existingMovie.setName(newMovie.getName());
        existingMovie.setDirectorName(newMovie.getDirectorName());
        existingMovie.setRating(newMovie.getRating());
        existingMovie.setReleaseDate(newMovie.getReleaseDate());

        HollywoodValidation.validateMovie(existingMovie);
        return movieService.save(existingMovie);
    }

    @DeleteMapping("/{id}")
    public Movie delete(@PathVariable Long id) {

        Movie movie = movieService.findById(id);

        movieService.delete(movie);

        return movie;
    }
}