package org.example.workoutplan.DB.Repositories;

import org.example.workoutplan.PlanClasses.PlanLevels.Mesocycle;
import org.springframework.data.jpa.repository.JpaRepository;


public interface MesocycleRepository extends JpaRepository<Mesocycle, Long> {
    Mesocycle findByName(String name);
}
