package edu.iesam.features.movies.domain;

public class DeleteMovieUseCase {

    private MovieRepository movieRepository;

    public DeleteMovieUseCase(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    public void execute(String id) {
        movieRepository.deleteMovie(id);
    }

}
