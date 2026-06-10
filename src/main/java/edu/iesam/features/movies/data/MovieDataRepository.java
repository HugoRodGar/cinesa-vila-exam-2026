package edu.iesam.features.movies.data;

import edu.iesam.features.movies.domain.Movie;
import edu.iesam.features.movies.domain.MovieRepository;

import java.util.ArrayList;

public class MovieDataRepository implements MovieRepository {

    private MovieMemLocalDataSource movieMemLocalDataSource;

    public MovieDataRepository(MovieMemLocalDataSource movieMemLocalDataSource) {
        this.movieMemLocalDataSource = movieMemLocalDataSource;
    }

    @Override
    public ArrayList<Movie> getMovies() {
        return movieMemLocalDataSource.findAll();
    }

    @Override
    public void saveMovie(Movie movie) {
        movieMemLocalDataSource.save(movie);
    }

    @Override
    public void deleteMovie(String id) {
        movieMemLocalDataSource.delete(id);
    }

}