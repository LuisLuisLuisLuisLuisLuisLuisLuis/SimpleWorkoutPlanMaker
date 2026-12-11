package org.example.workoutplan;

import org.example.workoutplan.DB.Services.ExerciseRepoService;
import org.example.workoutplan.DB.Services.MesoRepoService;
import org.example.workoutplan.DB.Services.MuscleRepoService;
import org.example.workoutplan.PlanClasses.Exercises.Exercise;
import org.example.workoutplan.PlanClasses.Exercises.Exercises;
import org.example.workoutplan.PlanClasses.Muscles.Muscle;
import org.example.workoutplan.PlanClasses.Muscles.Muscles;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
public class DBInitializer implements CommandLineRunner {

    private final ExerciseRepoService exerciseRepoService;
    private final MuscleRepoService muscleRepoService;
    private final MesoRepoService mesoRepoService;

    public DBInitializer(ExerciseRepoService exerciseRepoService, MuscleRepoService muscleRepoService, MesoRepoService mesoRepoService) {
        this.exerciseRepoService = exerciseRepoService;
        this.muscleRepoService = muscleRepoService;
        this.mesoRepoService = mesoRepoService;
    }

    @Override
    @Transactional
    public void run(String... args) {
        boolean present = false;
        for (Muscle muscle : Muscles.allMuscles) {
            if (muscleRepoService.findByName(muscle.name()).isPresent()) present = true;
            else muscleRepoService.save(muscle);
        }
        for (List<Exercise> list : new List[]{Exercises.pull, Exercises.push, Exercises.corrective, Exercises.abs, Exercises.legs}) {
            for (Exercise exercise : list) {
                if (exerciseRepoService.findByName(exercise.name()).isPresent()) continue;
                else exerciseRepoService.save(exercise);
            }
        }
        if (!present) mesoRepoService.save(MockPlans.ppls(exerciseRepoService));
    }
}