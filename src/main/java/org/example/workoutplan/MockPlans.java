package org.example.workoutplan;

import org.example.workoutplan.DB.DBService;
import org.example.workoutplan.PlanClasses.Exercises.Exercise;
import org.example.workoutplan.PlanClasses.Exercises.Exercises;
import org.example.workoutplan.PlanClasses.Muscles.Biceps;
import org.example.workoutplan.PlanClasses.Muscles.Muscle;
import org.example.workoutplan.PlanClasses.Muscles.MuscleInt;
import org.example.workoutplan.PlanClasses.PlanLevels.*;
import org.example.workoutplan.PlanClasses.Techniques.StraightSet;
import org.example.workoutplan.PlanClasses.WaysOfProgress.Progress;
import org.reflections.Reflections;
import org.slf4j.LoggerFactory;

import java.lang.reflect.InvocationTargetException;
import java.util.*;
import java.util.logging.Logger;

public class MockPlans {

    private static final Logger logger = Logger.getLogger(MockPlans.class.getName());

    private static final org.slf4j.Logger log = LoggerFactory.getLogger(MockPlans.class);

    private Mesocycle mesocycle = new Mesocycle();

    public static void initialize() {
        System.err.println("initialize");
        Microcycle microcycle = new Microcycle("Microcycle 1");
        TrainingUnit trainingUnit_A = new TrainingUnit("Unit A");
        TrainingDay push_A = new TrainingDay("Push A");
        StraightSet pushups = new StraightSet(60, Exercises.Pushup_Pecs);
        pushups.getWorkingSets().add(new WorkingSet(12, 10, new Progress(1, Progress.ProgressUnit.REPS,1)));



//        Map<Muscle, Collection<Exercise>> legmusclesToExercises = createrMuscleToExerciseMap("org.example.workoutplan.PlanClasses.Exercises.Legs");
//        Map<Muscle, Collection<Exercise>> pushmusclesToExercises = createrMuscleToExerciseMap("org.example.workoutplan.PlanClasses.Exercises.Upper.Push");
//        Map<Muscle, Collection<Exercise>> pullmusclesToExercises = createrMuscleToExerciseMap("org.example.workoutplan.PlanClasses.Exercises.Upper.Pull");
//        Map<Muscle, Collection<Exercise>> correctivemusclesToExercises = createrMuscleToExerciseMap("org.example.workoutplan.PlanClasses.Exercises.Upper.Corrective");
//        Map<Muscle, Collection<Exercise>> flmusclesToExercises = createrMuscleToExerciseMap("org.example.workoutplan.PlanClasses.Exercises.Upper.StraightArm.FrontLever");
//        Map<Muscle, Collection<Exercise>> planchemusclesToExercises = createrMuscleToExerciseMap("org.example.workoutplan.PlanClasses.Exercises.Upper.StraightArm.Planche");
//        for (Muscle muscle : muscleToExercises.keySet()) System.err.println(muscle.getName() + ": " + muscleToExercises.get(muscle).stream().map(Exercise::getName).collect(Collectors.joining(", ")));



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
