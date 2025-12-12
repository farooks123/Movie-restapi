
package com.example.Movie_restapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Movie_restapi.entity.Movie;

public interface MovieRepository extends JpaRepository<Movie, Long> {

	boolean existsByName(String name);

}
