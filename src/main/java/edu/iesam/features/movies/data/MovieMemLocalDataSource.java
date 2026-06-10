package edu.iesam.features.movies.data;

import edu.iesam.features.movies.domain.Movie;
import java.util.ArrayList;
import java.util.Objects;

public class MovieMemLocalDataSource {

    private static MovieMemLocalDataSource instance = null;

    private ArrayList<Movie> storage = new ArrayList<>();

    public MovieMemLocalDataSource() {
        storage.add(new Movie("tt0133093","EU","123","Terror","2025"));
        storage.add(new Movie("tt0133094","Tree 2","138","Ciencia ficción","2025"));
        storage.add(new Movie("tt0133095","Oreon","71","Animación","2026"));
    }

    public ArrayList<Movie> findAll() {
        return storage;
    }

    public void save(Movie movie) {
        storage.add(movie);
    }

    public void delete(String id) {
        storage.removeIf(s -> Objects.equals(s.getId(), id));
    }

    public static MovieMemLocalDataSource newInstance() {
        if (instance == null) {
            instance = new MovieMemLocalDataSource();
        }
        return instance;
    }

}