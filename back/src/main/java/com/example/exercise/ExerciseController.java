package com.example.exercise;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/exercises")
public class ExerciseController {

	private final ExerciseRepository exerciseRepository;

	public ExerciseController(ExerciseRepository exerciseRepository) {
		this.exerciseRepository = exerciseRepository;
	}

	@PostMapping
	public ResponseEntity<Exercise> create(@Valid @RequestBody Exercise exercise) {
		Exercise savedExercise = exerciseRepository.save(exercise);
		return ResponseEntity.status(HttpStatus.CREATED).body(savedExercise);
	}
}
