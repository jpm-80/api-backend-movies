package com.backend.movies.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.backend.movies.dto.MovieDto;
import com.backend.movies.service.MovieService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/movies")
@RequiredArgsConstructor
@Slf4j
public class MovieController {
	
	private final MovieService service;
	
	@GetMapping("/{id}")
	public ResponseEntity<MovieDto> getMovieById(@PathVariable Long id) {
		log.info("getMovieById: buscando movie con id:" + id);
		MovieDto responseDto = service.getMovieById(id);
		return ResponseEntity.ok(responseDto);
	}
	
	@GetMapping
    public List<MovieDto> searchMovie(@RequestParam(required = false) String title, 
    		@RequestParam(required = false) String releaseYear) {
		log.info("searchMovies: entrando al controller y llamando al servicio");
        return service.searchMovie(title, releaseYear);
    }
	
	@PostMapping
	public ResponseEntity<MovieDto>	createMovie(@RequestBody MovieDto dto){
		MovieDto responseDto = service.createMovie(dto);
		return ResponseEntity.status(HttpStatus.CREATED).body(responseDto);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<MovieDto> update(@PathVariable Long id, 
			@RequestBody MovieDto requesDto){
		MovieDto responseDto = service.updateMovie(id, requesDto);
		return ResponseEntity.ok(responseDto);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteMovie(@PathVariable Long id) {
		service.deleteById(id);
		return ResponseEntity.noContent().build();
	}
	
}
