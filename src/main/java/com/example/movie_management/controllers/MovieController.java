package com.example.movie_management.controllers;


import com.example.movie_management.models.Movie;
import com.example.movie_management.repositories.MovieRepository;
import com.example.movie_management.services.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class MovieController {


    private MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    @GetMapping("/add")
    private String renderForm() {
        return """
                 <h1>Add a Movie</h1>
                
                <form method="post">
                <label>Movie Title:
                <input type="text" name="title" required>
                <label>Your rating 1 - 5:
                <input type="number" name="rating" min="1" max="5" step="any">
                <input type="submit">
                </form>
                """;
    }

    @PostMapping("/add")
    public String addMovie(@RequestParam String title, @RequestParam double rating ){
       Movie movie = movieService.saveMovie(title, rating);

       return """
            <h2>Movie Added</h2>
            Title: %s<br>
            Rating: %.1f<br>
            Description: %s
            """.formatted(
                movie.getTitle(),
                movie.getRating(),
                movie.getDescription()
        );
    }

    @GetMapping("/movies")
    public List<Movie> getAllMovies() {
        return movieService.getAllMovies();
    }
}
