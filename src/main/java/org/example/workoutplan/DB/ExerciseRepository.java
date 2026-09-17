package org.example.workoutplan.DB;

import org.example.workoutplan.PlanClasses.Exercises.Exercise;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExerciseRepository extends JpaRepository<Exercise, Long> {}