package edu.iesam;

import edu.iesam.features.movies.presentation.MovieView;

public class Main {

    static void main() {

        //Funtion 1
        System.out.println("Get all movies...");
        MovieView.getMovies();

        //Funtion 2
        MovieView.saveMovie();

        //Funtion 3
        MovieView.deleteMovie();

    }

}
