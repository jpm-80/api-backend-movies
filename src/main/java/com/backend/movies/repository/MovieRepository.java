package com.backend.movies.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.backend.movies.entity.MovieEntity;

@Repository
public interface MovieRepository extends JpaRepository<MovieEntity, Long>{
	List<MovieEntity> findByTitleContainingIgnoreCase(String title);
    List<MovieEntity> findByReleaseYear(String releaseYear);
    List<MovieEntity> findByTitleContainingIgnoreCaseAndReleaseYear(String title, String releaseYear);
}
