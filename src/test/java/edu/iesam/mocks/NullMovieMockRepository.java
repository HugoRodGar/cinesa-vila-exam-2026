package edu.iesam.mocks;

import edu.iesam.features.movies.domain.Movie;
import edu.iesam.features.movies.domain.MovieRepository;
import java.util.ArrayList;

public class NullMovieMockRepository implements MovieRepository {

    @Override public ArrayList<Movie> getMovies() {
        return null;
    }

    @Override public void saveMovie(Movie movie) {}

    @Override public void deleteMovie(String id) {}

}
