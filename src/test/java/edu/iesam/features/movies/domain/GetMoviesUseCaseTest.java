package edu.iesam.features.movies.domain;

import edu.iesam.mocks.MovieMockRepository;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNull;

public class GetMoviesUseCaseTest {

    // Test 1: devuelve lista con datos
    @Test
    public void shouldReturnStudentListWhenExecuteUseCase() {
        // Given
        MoviesMockRepository mockRepo = new MovieMockRepository();
        GetMoviessUseCase useCase = new GetStudentsUseCase(mockRepo);

        // When
        ArrayList<Student> students = useCase.execute();

        // Then
        assertEquals(3, students.size()); assertEquals("1", students.get(0).getId());
        assertEquals("Ana", students.get(0).getNombre());
    }

    // Test 2: devuelve lista vacia
    @Test public void shouldReturnEmptyStudentListWhenExecuteUseCase() {
        // Given
        EmptyStudentMockRepository emptyRepo = new EmptyStudentMockRepository();
        GetStudentsUseCase useCase = new GetStudentsUseCase(emptyRepo);

        // When
        ArrayList<Student> students = useCase.execute();

        // Then
        assertEquals(0, students.size());
    }

    // Test 3: devuelve null
    @Test public void shouldReturnNullStudentListWhenExecuteUseCase() {
        // Given
        NullStudentMockRepository nullRepo = new NullStudentMockRepository();
        GetStudentsUseCase useCase = new GetStudentsUseCase(nullRepo);

        // When
        ArrayList<Student> students = useCase.execute();

        // Then
        assertNull(students);
    }