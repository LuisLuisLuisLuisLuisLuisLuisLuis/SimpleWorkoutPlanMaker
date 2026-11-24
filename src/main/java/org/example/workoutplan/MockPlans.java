package org.example.workoutplan;

import org.example.workoutplan.DB.Services.ExerciseRepoService;
import org.example.workoutplan.PlanClasses.Exercises.Exercise;
import org.example.workoutplan.PlanClasses.Exercises.Exercises;
import org.example.workoutplan.PlanClasses.Muscles.Muscle;
import org.example.workoutplan.PlanClasses.PlanLevels.*;
import org.example.workoutplan.PlanClasses.Techniques.MayoSet;
import org.example.workoutplan.PlanClasses.Techniques.StraightSet;
import org.example.workoutplan.PlanClasses.Techniques.WorkingSet;
import org.example.workoutplan.PlanClasses.WaysOfProgress.Progress;
import org.reflections.Reflections;
import org.slf4j.LoggerFactory;

import java.lang.reflect.InvocationTargetException;
import java.util.*;
import java.util.logging.Logger;

public class MockPlans {

    private static final Logger logger = Logger.getLogger(MockPlans.class.getName());

    private static final org.slf4j.Logger log = LoggerFactory.getLogger(MockPlans.class);

    public static Mesocycle makeMockPlan(ExerciseRepoService exerciseRepoService) {

        Microcycle microcycle = new Microcycle("Microcycle 1");

        TrainingUnit trainingUnit_A = new TrainingUnit("Unit A");

        Exercise pushpus = exerciseRepoService.findByName(Exercises.Pushup_Pecs.name()).orElseThrow();
        Exercise pseudoPsu = exerciseRepoService.findByName(Exercises.PseudoplPSU.name()).orElseThrow();
        Exercise curls = exerciseRepoService.findByName(Exercises.DBCurl.name()).orElseThrow();

        TrainingDay push_A = new TrainingDay("Push A");

        StraightSet pushups = new StraightSet(60, pushpus);
        pushups.getWorkingSets().add(new WorkingSet(12, 10, new Progress(1, Progress.ProgressUnit.REPS)));

        StraightSet pseudoPSU = new StraightSet(60, pseudoPsu);
        pseudoPSU.getWorkingSets().add(new WorkingSet(6, 0, new Progress(1, Progress.ProgressUnit.KILOS)));

        MayoSet tric = new MayoSet(exerciseRepoService.findByName(Exercises.BWTricEx.name()).orElseThrow(), 5, 5, 2, new WorkingSet(14, 10, new Progress(1, Progress.ProgressUnit.REPS)));
        push_A.getWork().add(pushups);
        push_A.getWork().add(pseudoPSU);
        push_A.getWork().add(tric);

        TrainingDay pullA = new TrainingDay("Pull A");
        MayoSet mayoCurlsA = new MayoSet(curls, 10,10,2,new WorkingSet(20,7.5,new Progress(1,Progress.ProgressUnit.REPS)));
        pullA.getWork().add(mayoCurlsA);

        trainingUnit_A.getTrainingDays().add(push_A);
        trainingUnit_A.getTrainingDays().add(pullA);

        microcycle.getTrainingUnits().add(trainingUnit_A);

        TrainingUnit trainingUnit_B = new TrainingUnit("Unit B");
        TrainingDay push_B = new TrainingDay("Push B");
        MayoSet pushups_mayo_b = new MayoSet(pushpus, 10, 10, 2, new WorkingSet(20, 0, new Progress(1, Progress.ProgressUnit.REPS)));
        push_B.getWork().add(pushups_mayo_b);

        microcycle.getTrainingUnits().add(trainingUnit_B);
        trainingUnit_B.getTrainingDays().add(push_B);

        Mesocycle mesocycle = new Mesocycle("Test_meso_3");
        mesocycle.getMicrocycles().add(microcycle);
        return mesocycle;
    }



    /**
     * Looks up all Exercises in the given package and populates a map of Exercise.primaryTarget() : Exercise
     * so that you can look up which exercises primarily target a muscle.
     * @return the map.
     * @param packageToSearch Package to search. For example "org.example.workoutplan.PlanClasses.Exercises" to look up all Exercises.
     */
    private static Map<Muscle, Collection<Exercise>> createrMuscleToExerciseMap(String packageToSearch) {
        HashMap<Muscle, Collection<Exercise>> muscleToExercises = new HashMap<>();
        Reflections reflections = new Reflections(packageToSearch);
        Set<Class<? extends Exercise>> classes = reflections.getSubTypesOf(Exercise.class);
        for (Class<? extends Exercise> exerciseClass : classes) {
            try {
                Exercise exercise = exerciseClass.getConstructor().newInstance();
                for (Muscle muscle : exercise.primaryTargets()) {
                    if (muscleToExercises.containsKey(muscle)) muscleToExercises.get(muscle).add(exercise);
                    else muscleToExercises.put(muscle, new ArrayList<>(List.of(exercise)));
                }
            } catch (NoSuchMethodException | InvocationTargetException | InstantiationException | IllegalAccessException e) {
                System.err.println("Exception when mapping " + exerciseClass.getName() + " : " + e.getMessage());
                continue;
            }

        }
        return muscleToExercises;
    }
}
