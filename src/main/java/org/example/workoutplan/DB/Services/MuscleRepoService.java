package org.example.workoutplan.DB.Services;

import org.example.workoutplan.DB.Repositories.MuscleRepository;
import org.example.workoutplan.PlanClasses.Muscles.Muscle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class MuscleRepoService {

    public void save(Muscle muscle) {muscleRepository.save(muscle);}

    public Optional<Muscle> findByName(String name) {
        return muscleRepository.findByName(name);
    }

    private final MuscleRepository muscleRepository;

    @Autowired
    public MuscleRepoService(MuscleRepository muscleRepository) {
        this.muscleRepository = muscleRepository;
    }
}