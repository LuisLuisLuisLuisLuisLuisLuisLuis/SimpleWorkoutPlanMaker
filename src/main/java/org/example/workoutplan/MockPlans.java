package org.example.workoutplan;

import org.example.workoutplan.DB.Services.ExerciseRepoService;
import org.example.workoutplan.PlanClasses.Exercises.Exercise;
import org.example.workoutplan.PlanClasses.Exercises.Exercises;
import org.example.workoutplan.PlanClasses.PlanLevels.*;
import org.example.workoutplan.PlanClasses.Techniques.MayoSet;
import org.example.workoutplan.PlanClasses.Techniques.StraightSet;
import org.example.workoutplan.PlanClasses.Techniques.WorkingSet;
import org.example.workoutplan.PlanClasses.WaysOfProgress.Progress;

import java.util.logging.Logger;

public class MockPlans {

    private static final Logger logger = Logger.getLogger(MockPlans.class.getName());

    public static Mesocycle makeMockPlan(ExerciseRepoService exerciseRepoService) {

        Microcycle microcycle = new Microcycle("Microcycle 1");
        TrainingUnit trainingUnit_A = new TrainingUnit("Unit A");

        Exercise pushpus = exerciseRepoService.findByName(Exercises.Pushup.name()).orElseThrow();
        Exercise pseudoPsu = exerciseRepoService.findByName(Exercises.PseudoplPSU.name()).orElseThrow();
        Exercise curls = exerciseRepoService.findByName(Exercises.DBCurl.name()).orElseThrow();

        TrainingDay push_A = new TrainingDay("Push A");

        StraightSet pushups = new StraightSet(60, pushpus);
        pushups.getWorkingSets().add(new WorkingSet(12, 10, new Progress(1, Progress.ProgressUnit.REPS)));

        StraightSet pseudoPSU = new StraightSet(60, pseudoPsu);
        pseudoPSU.getWorkingSets().add(new WorkingSet(6, 0, new Progress(1, Progress.ProgressUnit.KILOS)));

        MayoSet tric = new MayoSet(exerciseRepoService.findByName(Exercises.BWTricEx.name()).orElseThrow(), 5, 5, 2, new WorkingSet(14, 10, new Progress(1, Progress.ProgressUnit.REPS)));
        push_A.addWork(pushups);
        push_A.addWork(pseudoPSU);
        push_A.addWork(tric);

        TrainingDay pullA = new TrainingDay("Pull A");
        MayoSet mayoCurlsA = new MayoSet(curls, 10,10,2,new WorkingSet(20,7.5,new Progress(1,Progress.ProgressUnit.REPS)));
        pullA.addWork(mayoCurlsA);

        trainingUnit_A.addTrainingDay(push_A);
        trainingUnit_A.addTrainingDay(pullA);

        microcycle.getTrainingUnits().add(trainingUnit_A);

        TrainingUnit trainingUnit_B = new TrainingUnit("Unit B");
        TrainingDay push_B = new TrainingDay("Push B");
        MayoSet pushups_mayo_b = new MayoSet(pushpus, 10, 10, 2, new WorkingSet(20, 0, new Progress(1, Progress.ProgressUnit.REPS)));
        push_B.addWork(pushups_mayo_b);

        microcycle.getTrainingUnits().add(trainingUnit_B);
        trainingUnit_B.addTrainingDay(push_B);

        Mesocycle mesocycle = new Mesocycle("Test_meso_3");
        mesocycle.getMicrocycles().add(microcycle);
        return mesocycle;
    }

    public static Mesocycle ppls1(ExerciseRepoService exerciseRepoService) {

        //first collect all exercises with orElseThrow("exercise missing")

        Mesocycle mesocycle = new Mesocycle("PPLS1");
        mesocycle.setDescription("Push, Pull, Legs, Straight Arm skills. Mix between weights and calisthenics.");

        Microcycle microcycle1 = new Microcycle("Micro 1");

        TrainingUnit unitA = new TrainingUnit("Unit A");
        TrainingUnit unitB = new TrainingUnit("Unit B");
        TrainingUnit unitC = new TrainingUnit("Unit C");

        TrainingDay pushA = new TrainingDay("Push A");
        return null;
    }


}