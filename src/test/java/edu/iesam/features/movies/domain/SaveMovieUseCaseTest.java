package edu.iesam.features.movies.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SaveMovieUseCaseTest {

    @Test
    public void shouldCallSaveMethodWhenUseCaseExecuted() {

        // Given
        edu.iesam.mocks.MovieMockRepository mockRepo = new edu.iesam.mocks.MovieMockRepository();
        SaveMovieUseCase useCase = new SaveMovieUseCase(mockRepo);
        Movie movie = new Movie("tt0133097", "AAAA", "123", "Cosmic", "2025");

        // When
        useCase.execute(movie);

        // Then
        assertEquals(1, mockRepo.countSaveMethod);

    }

}