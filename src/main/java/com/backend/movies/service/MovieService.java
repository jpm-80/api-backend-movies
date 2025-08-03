package com.backend.movies.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.backend.movies.dto.MovieDto;
import com.backend.movies.entity.MovieEntity;
import com.backend.movies.repository.MovieRepository;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class MovieService {
	
	private final MovieRepository repository;

	public MovieDto getMovieById(Long id) {	
		log.info("getMovieById, where id:" + id);
		return repository.findById(id)
				.map(e -> {
					log.info("se encontro esta entidad:" + e.toString());
					MovieDto dtoReturn = new MovieDto();
					dtoReturn.setId(e.getId());
					dtoReturn.setTitle(e.getTitle());
					dtoReturn.setReleaseYear(e.getReleaseYear());
					return dtoReturn;
				}).orElseThrow(() -> new EntityNotFoundException("Movie not found"));
	}

	public List<MovieDto> searchMovie(String title, String releaseYear) {
		log.info("searchMovies: title:" + title + " releaseYear: " + releaseYear);
        if (title != null && releaseYear != null) {
        	return repository.findByTitleContainingIgnoreCaseAndReleaseYear(title, releaseYear).stream()
        			.map(e -> {
        				log.info("searchMovies 2 datos " + e.toString());
        				MovieDto dtoReturn = new MovieDto();
			        	dtoReturn.setId(e.getId());
						dtoReturn.setTitle(e.getTitle());
						dtoReturn.setReleaseYear(e.getReleaseYear());
			            return dtoReturn;
        			}).toList();
        } else if (title != null) {
            return repository.findByTitleContainingIgnoreCase(title).stream()
        			.map(e -> {
        				log.info("searchMovies 1 dato, title " + e.toString());
        				MovieDto dtoReturn = new MovieDto();
			        	dtoReturn.setId(e.getId());
						dtoReturn.setTitle(e.getTitle());
						dtoReturn.setReleaseYear(e.getReleaseYear());
			            return dtoReturn;
        			}).toList();
        } else if (releaseYear != null) {
            return repository.findByReleaseYear(releaseYear).stream()
        			.map(e -> {
        				log.info("searchMovies 1 dato, releaseYear " + e.toString());
        				MovieDto dtoReturn = new MovieDto();
			        	dtoReturn.setId(e.getId());
						dtoReturn.setTitle(e.getTitle());
						dtoReturn.setReleaseYear(e.getReleaseYear());
			            return dtoReturn;
        			}).toList();
        } else {
            return repository.findAll().stream()
        			.map(e -> {
        				log.info("searchMovies sin datos" + e.toString());
        				MovieDto dtoReturn = new MovieDto();
			        	dtoReturn.setId(e.getId());
						dtoReturn.setTitle(e.getTitle());
						dtoReturn.setReleaseYear(e.getReleaseYear());
			            return dtoReturn;
        			}).toList();
        }
    }
		
	public MovieDto updateMovie(Long id, MovieDto dto) {				
		return repository.findById(id)
			.map(e -> {
				e.setTitle(dto.getTitle());
				e.setReleaseYear(dto.getReleaseYear());
				MovieEntity entity = repository.save(e);
				
				MovieDto returnMovie = new MovieDto();
				returnMovie.setId(entity.getId());
				returnMovie.setTitle(entity.getTitle());
				returnMovie.setReleaseYear(entity.getReleaseYear());
				
				return returnMovie;
			}).orElseThrow(() -> new RuntimeException("Movie not found"));
	}

	public MovieDto createMovie(MovieDto dto) {
		MovieEntity entity = new MovieEntity();
		entity.setId(dto.getId());
		entity.setTitle(dto.getTitle());
		entity.setReleaseYear(dto.getReleaseYear());
		MovieEntity entitySaved = repository.save(entity);
		
		MovieDto dtoSaved = new MovieDto();
		dtoSaved.setId(entitySaved.getId());
		dtoSaved.setTitle(entitySaved.getTitle());
		dtoSaved.setReleaseYear(entitySaved.getReleaseYear());
		return dtoSaved;
	}
	
	public void deleteById(Long id) {
		repository.deleteById(id);
	}
	
}
