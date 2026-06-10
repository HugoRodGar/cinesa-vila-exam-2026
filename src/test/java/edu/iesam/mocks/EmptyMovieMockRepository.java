package edu.iesam.mocks;

import edu.iesam.features.movies.domain.Movie;
import edu.iesam.features.movies.domain.MovieRepository;

import java.util.ArrayList;

public class EmptyMovieMockRepository implements MovieRepository {

    @Override public ArrayList<Movie> getMovies() {
        return new ArrayList<>();
    }

    @Override public void saveMovie(Movie movie) {}

    @Override public void deleteMovie(String id) {}

}


