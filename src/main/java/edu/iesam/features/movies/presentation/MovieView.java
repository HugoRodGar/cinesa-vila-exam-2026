package edu.iesam.features.movies.presentation;

import edu.iesam.features.movies.data.MovieDataRepository;
import edu.iesam.features.movies.data.MovieMemLocalDataSource;
import edu.iesam.features.movies.domain.*;

import java.util.ArrayList;

public class MovieView {

    //Funcion 1
    public static void getMovies() {

        GetMoviesUseCase getMoviesUseCase = new GetMoviesUseCase(
                new MovieDataRepository(MovieMemLocalDataSource.newInstance())
        );

        //Visualizarlos
        ArrayList<Movie> movies = getMoviesUseCase.execute();
        System.out.println(movies);

    }

    //Funcion 2
    public static void saveMovie() {

        SaveMovieUseCase saveMovieUseCase = new SaveMovieUseCase(
                new MovieDataRepository(MovieMemLocalDataSource.newInstance())
        );

        // List Movies before
        System.out.println("List Movies before");
        getMovies();

        // Creating
        System.out.println("Creating...");
        Movie newMovie = new Movie("tt0133096","AAAA","123","Cosmic","2025");
        saveMovieUseCase.execute(newMovie);

        // List Movies after
        System.out.println("List Movies after");
        getMovies();

    }

    //Funcion 3
    public static void deleteMovie() {

        DeleteMovieUseCase deleteMovieUseCase = new DeleteMovieUseCase(
                new MovieDataRepository(MovieMemLocalDataSource.newInstance())
        );

        // List Movies before
        System.out.println("List Movies before");
        getMovies();

        // Deleting
        System.out.println("Deleting...");
        deleteMovieUseCase.execute("tt0133095");

        // List Movies after
        System.out.println("List Movies after");
        getMovies();

    }

}