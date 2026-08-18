package com.example.exercise;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "EXERCISES")
public class Exercise {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@JsonProperty(access = JsonProperty.Access.READ_ONLY)
	private Long id;

	@NotBlank
	@Size(max = 100)
	@Column(name = "EXERCISE_NAME", nullable = false, length = 100)
	private String exerciseName;

	@NotNull
	@DecimalMin("0.00")
	@Digits(integer = 8, fraction = 2)
	@Column(name = "WEIGHT", nullable = false, precision = 10, scale = 2)
	private BigDecimal weight;

	@NotNull
	@Min(1)
	@Column(name = "REPS", nullable = false)
	private Integer reps;

	@NotNull
	@Min(1)
	@Column(name = "SETS", nullable = false)
	private Integer sets;

	protected Exercise() {
	}

	public Long getId() {
		return id;
	}

	public String getExerciseName() {
		return exerciseName;
	}

	public void setExerciseName(String exerciseName) {
		this.exerciseName = exerciseName;
	}

	public BigDecimal getWeight() {
		return weight;
	}

	public void setWeight(BigDecimal weight) {
		this.weight = weight;
	}

	public Integer getReps() {
		return reps;
	}

	public void setReps(Integer reps) {
		this.reps = reps;
	}

	public Integer getSets() {
		return sets;
	}

	public void setSets(Integer sets) {
		this.sets = sets;
	}
}
