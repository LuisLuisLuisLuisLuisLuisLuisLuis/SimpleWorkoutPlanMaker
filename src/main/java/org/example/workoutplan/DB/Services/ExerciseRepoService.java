package org.example.workoutplan.DB.Services;

import org.example.workoutplan.DB.Repositories.ExerciseRepository;
import org.example.workoutplan.PlanClasses.Exercises.Exercise;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ExerciseRepoService {

    public void save(Exercise exercise) {exerciseRepository.save(exercise);}

    public Optional<Exercise> findByName(String name) {
        return exerciseRepository.findByName(name);
    }

    public List<Exercise> findAll() {
        return exerciseRepository.findAll();
    }

    private final ExerciseRepository exerciseRepository;

    @Autowired
    public ExerciseRepoService(ExerciseRepository exerciseRepository) {
        this.exerciseRepository = exerciseRepository;
    }
}
