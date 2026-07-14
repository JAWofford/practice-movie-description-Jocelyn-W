package com.example.movie_management.services;

import com.example.movie_management.models.Movie;
import com.example.movie_management.repositories.MovieRepository;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieService {
    @Autowired
    private MovieRepository movieRepository;
    private final ChatClient chatClient;

    public MovieService(MovieRepository movieRepository, ChatClient.Builder chatClientBuilder) {
        this.movieRepository = movieRepository;
        this.chatClient = chatClientBuilder.build();
    }

    public Movie saveMovie(String title, double rating) {

        String prompt= "You are a movie database assistant. Provide a concise, 2 to 3 sentence synopsis for the movie:" + title +
                "Do not include any introductory text or conversational filler. Return only the synopsis.";
        String description = this.chatClient.prompt(prompt).call().content();
        System.out.println(description);
        System.out.println("Getting ready to save movie");

        Movie newMovie = new Movie();
        newMovie.setTitle(title);
        newMovie.setRating(rating);
        newMovie.setDescription(description);

        return movieRepository.save(newMovie);

    }

    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

}
