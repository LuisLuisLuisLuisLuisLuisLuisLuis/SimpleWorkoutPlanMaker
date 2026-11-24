package org.example.workoutplan.DB.Repositories;

import org.example.workoutplan.PlanClasses.PlanLevels.Mesocycle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface MesocycleRepository extends JpaRepository<Mesocycle, Long> {
    Optional<Mesocycle> findByName(String name);

//    void merge(Mesocycle mesocycle);
}
