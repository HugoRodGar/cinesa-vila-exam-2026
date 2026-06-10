package edu.iesam.features.movies.domain;

import java.util.ArrayList;

public interface MovieRepository {

    ArrayList<Movie> getMovies();
    void saveMovie(Movie movie);
    void deleteMovie(String id);
    Movie getMovie(String id);

}