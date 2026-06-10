package edu.iesam.features.movies.data;

import edu.iesam.features.movies.domain.Movie;
import java.util.ArrayList;
import java.util.Objects;

public class MovieMemLocalDataSource {

    private ArrayList<Movie> storage = new ArrayList<>();

    public ArrayList<Movie> findAll() {
        return storage;
    }

    public void save(Movie movie) {
        storage.add(movie);
    }

    public void delete(String movie) {
        storage.removeIf(movie ->
            Objects.equals(movie.getId(), movie)
        );
    }

}
