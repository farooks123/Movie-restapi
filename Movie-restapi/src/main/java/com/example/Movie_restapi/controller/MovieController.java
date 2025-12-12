package com.example.Movie_restapi.controller;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Movie_restapi.entity.Movie;
import com.example.Movie_restapi.service.MovieService;


@RestController
@RequestMapping("/api/movies")
public class MovieController {
	
	@Autowired
	MovieService movieService;
	
	 @PostMapping
	    public ResponseEntity<Movie> createMovie(@RequestBody Movie movie) {
	        Movie savedMovie = movieService.createMovie(movie);
	        // Return 201 Created with the saved movie in the body
	        return ResponseEntity.status(HttpStatus.CREATED).body(savedMovie);
	    }
	 
	 @GetMapping
	 public ResponseEntity<List<Movie>> getAllMovies() {
	     List<Movie> movies = movieService.getAllMovies();
	     return new ResponseEntity<>(movies, HttpStatus.OK);
	 }
	 
	 @GetMapping("/{id}")
	    public ResponseEntity<Movie> getMovieById(@PathVariable Long id) {
	        Movie movie = movieService.getMovieById(id);
	        return new ResponseEntity<>(movie, HttpStatus.OK);
	    }
	 
	 @PutMapping("/{id}")
	 public ResponseEntity<Movie> updateMovie(@PathVariable Long id, @RequestBody Movie movieDetails) {
	     Movie updatedMovie = movieService.updateMovie(id, movieDetails);
	     return ResponseEntity.ok(updatedMovie);
	 }
	 
	 @DeleteMapping("/{id}")
	 public ResponseEntity<String> deleteMovie(@PathVariable Long id) {
	     movieService.deleteMovie(id);
	     return ResponseEntity.ok("Movie with ID " + id + " deleted successfully");
	 }

	 @GetMapping("/{id}/image")
	 public ResponseEntity<Resource> getMovieImage(@PathVariable Long id) throws IOException {
	     Movie movie = movieService.getMovieById(id);

	     // Use the file path stored in DB, e.g. "src/main/resources/static/images/Django.jpg"
	     Path path = Paths.get(movie.getImageLink());
	     Resource resource = new UrlResource(path.toUri());

	     if (!resource.exists()) {
	         return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
	     }

	     return ResponseEntity.ok()
	             .contentType(MediaType.IMAGE_JPEG) // adjust if PNG
	             .body(resource);
	 }
	 
	 @GetMapping("/{id}/trailer")
	 public ResponseEntity<Resource> getMovieTrailer(@PathVariable Long id) throws IOException {
	     Movie movie = movieService.getMovieById(id);
	     Path path = Paths.get(movie.getTrailerLink()); // local file path
	     Resource resource = new UrlResource(path.toUri());

	     return ResponseEntity.ok()
	             .contentType(MediaType.valueOf("video/mp4")) // ✅ correct import
	             .body(resource);
	 }
	 
}