package org.example.workoutplan.DB;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DBService {

    private final ExerciseRepository exerciseRepository;

    public ExerciseRepository getExerciseRepository() {
        return exerciseRepository;
    }

    @Autowired
    public DBService(ExerciseRepository exerciseRepository) {
        this.exerciseRepository = exerciseRepository;
    }
}