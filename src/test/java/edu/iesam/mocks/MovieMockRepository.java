package edu.iesam.mocks;

import edu.iesam.features.movies.domain.Movie;
import edu.iesam.features.movies.domain.MovieRepository;

import java.util.ArrayList;

public class MovieMockRepository implements MovieRepository {

    public Integer countSaveMethod = 0;
    public Integer countDeleteMethod = 0;

    @Override public ArrayList<Movie> getMovies() {
        ArrayList<Movie> movies = new ArrayList<>();
        movies.add(new Movie("tt0133097","AAAA","123","Cosmic","2025"));
        movies.add(new Movie("tt0133098","BBBB","123","Terror","2026"));
        movies.add(new Movie("tt0133099","CCCC","123","Cosmic","2026"));
        return movies;
    }

    @Override public void saveMovie(Movie movie) {
        countSaveMethod++;
    }

    @Override public void deleteMovie(String id) {
        countDeleteMethod++;
    }

}
