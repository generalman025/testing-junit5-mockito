package guru.springframework.sfgpetclinic.services.springdatajpa;

import guru.springframework.sfgpetclinic.model.Visit;
import guru.springframework.sfgpetclinic.repositories.VisitRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class VisitSDJpaServiceTest {

    @Mock
    VisitRepository repository;

    @InjectMocks
    VisitSDJpaService service;

    @Test
    void findAll() {
        // arrange
        Set<Visit> visits = new HashSet<>();
        visits.add(new Visit());
        visits.add(new Visit());
        when(repository.findAll()).thenReturn(visits);

        // act
        Set<Visit> results = service.findAll();

        // assert
        assertNotNull(results);
        assertThat(results).isEqualTo(visits);
        assertThat(results.size()).isEqualTo(visits.size());
    }

    @Test
    void findById() {
        // arrange
        Visit visit = new Visit();
        when(repository.findById(1L)).thenReturn(Optional.of(visit));

        // act
        Visit result = service.findById(1L);

        // assert
        verify(repository, times(1)).findById(1L);
        assertEquals(visit, result);
    }

    @Test
    void save() {
        // arrange
        Visit visit = new Visit();
        Visit visit2 = new Visit();
        visit2.setId(1L);
        visit2.setDescription("Visit Description");
        when(repository.save(visit)).thenReturn(visit2);

        // act
        Visit result = service.save(visit);

        // assert
        verify(repository, times(1)).save(visit);
        assertEquals(visit2, result);
    }

    @Test
    void delete() {
        // arrange & act
        service.delete(new Visit());

        // assert
        verify(repository, times(1)).delete(any(Visit.class));
    }

    @Test
    void deleteById() {
        // arrange & act
        service.deleteById(1L);

        // assert
        verify(repository, times(1)).deleteById(anyLong());
    }
}