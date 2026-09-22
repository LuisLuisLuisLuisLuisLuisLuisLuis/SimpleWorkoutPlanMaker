package org.example.workoutplan.DB.Repositories;

import org.example.workoutplan.PlanClasses.Muscles.Muscle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MuscleRepository extends JpaRepository<Muscle, Long> {
    Optional<Muscle> findByName(String name);
}