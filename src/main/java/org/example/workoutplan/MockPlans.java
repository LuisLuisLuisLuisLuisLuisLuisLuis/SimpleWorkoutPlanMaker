package org.example.workoutplan;

import org.example.workoutplan.DB.Services.ExerciseRepoService;
import org.example.workoutplan.PlanClasses.Exercises.Exercise;
import org.example.workoutplan.PlanClasses.Exercises.Exercises;
import org.example.workoutplan.PlanClasses.PlanLevels.*;
import org.example.workoutplan.PlanClasses.Techniques.*;
import org.example.workoutplan.PlanClasses.WaysOfProgress.Progress;

import java.util.List;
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

        StraightSet pushups = new StraightSet(60, pushpus, 3);
        pushups.getWorkingSets().add(new WorkingSet(12, 10, new Progress(1, Progress.ProgressUnit.REPS)));

        StraightSet pseudoPSU = new StraightSet(60, pseudoPsu,3);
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

    public static Mesocycle ppls(ExerciseRepoService exerciseRepoService) {

        Exercise DBInc = exerciseRepoService.findByName(Exercises.DBIncBench.name()).orElseThrow();
        Exercise BBOHP = exerciseRepoService.findByName(Exercises.BBOHP.name()).orElseThrow();
        Exercise DIA = exerciseRepoService.findByName(Exercises.DiamondPSU.name()).orElseThrow();
        Exercise SR = exerciseRepoService.findByName(Exercises.SR.name()).orElseThrow();
        Exercise VW = exerciseRepoService.findByName(Exercises.VW.name()).orElseThrow();

        StraightSet dbInc = new StraightSet(90, DBInc, 4);
        StraightSet bbohp = new StraightSet(90, BBOHP, 4);
        StraightSet dias = new StraightSet(90, DIA, 3);
        MayoSet sr = new MayoSet(SR, 15, 15, 2,new WorkingSet(14, 5, new Progress(1, Progress.ProgressUnit.REPS)));
        StraightSet vw = new StraightSet(30, VW, 2);
        TrainingDay pushA = new TrainingDay("Push A", List.of(dbInc, bbohp, dias, sr, vw));


        Exercise FLRow = exerciseRepoService.findByName(Exercises.FLRow.name()).orElseThrow();
        Exercise HammerPLU = exerciseRepoService.findByName(Exercises.NeutralPullup.name()).orElseThrow();
        Exercise DBCurl = exerciseRepoService.findByName(Exercises.DBCurl.name()).orElseThrow();
        Exercise RvFly = exerciseRepoService.findByName(Exercises.RvFly.name()).orElseThrow();
        Exercise Deadhang = exerciseRepoService.findByName(Exercises.LegRaise.name()).orElseThrow();

        StraightSet flrow = new StraightSet(90, FLRow, 2);
        StraightSet hplu = new StraightSet(60, HammerPLU, 3);
        MayoSet dbcurl = new MayoSet(DBCurl, 15, 15, 1, new WorkingSet(14, 10, new Progress(1, Progress.ProgressUnit.REPS)));
        MayoSet rvfly = new MayoSet(RvFly, 15, 15, 2, new WorkingSet(14,2, new Progress(1, Progress.ProgressUnit.REPS)));
        StraightSet dead = new StraightSet(60, Deadhang, List.of(new WorkingSet(70, 0, new Progress(2, Progress.ProgressUnit.SECONDS))));

        TrainingDay pulla = new TrainingDay("Pull A", List.of(flrow, hplu, dbcurl, rvfly, dead));


        Exercise RDL = exerciseRepoService.findByName(Exercises.RDL.name()).orElseThrow();
        Exercise BSS = exerciseRepoService.findByName(Exercises.BSS.name()).orElseThrow();
        Exercise FrontSquat = exerciseRepoService.findByName(Exercises.FrontSquat.name()).orElseThrow();
        Exercise BackSquat = exerciseRepoService.findByName(Exercises.BackSquat.name()).orElseThrow();
        Exercise CalveSquat = exerciseRepoService.findByName(Exercises.CalveSquat.name()).orElseThrow();

        StraightSet rdl = new StraightSet(90, RDL, 3);
        StraightSet bss = new StraightSet(60, BSS, 3);
        SuperSet squatss = new SuperSet(List.of(FrontSquat, BackSquat),
                List.of(new SetList(List.of(new WorkingSet(10, 70, new Progress(1, Progress.ProgressUnit.REPS)), new WorkingSet(8, 70, new Progress(1, Progress.ProgressUnit.REPS)))),
                        new SetList(List.of(new WorkingSet(5,70, new Progress(1, Progress.ProgressUnit.REPS)), new WorkingSet(4, 70, new Progress(1, Progress.ProgressUnit.REPS))))));
        MayoSet calvesquat = new MayoSet(CalveSquat, 5,5,2, new WorkingSet(20, 10, new Progress(1, Progress.ProgressUnit.REPS)));
        TrainingDay legsa = new TrainingDay("Legs A", List.of(rdl, bss, squatss, calvesquat));

        Exercise PseudoRaise = exerciseRepoService.findByName(Exercises.PseudoPlanchePress.name()).orElseThrow();
        Exercise FLLift = exerciseRepoService.findByName(Exercises.FLLift.name()).orElseThrow();
        Exercise Depress = exerciseRepoService.findByName(Exercises.Depression.name()).orElseThrow();
        Exercise ScapPLU = exerciseRepoService.findByName(Exercises.ActiveHang.name()).orElseThrow();
        Exercise Ninety = exerciseRepoService.findByName(Exercises.NinetyCrunch.name()).orElseThrow();

        StraightSet pseudoraise = new StraightSet(90, PseudoRaise, 4);
        StraightSet fllift = new StraightSet(90, FLLift, 4);
        MayoSet depress = new MayoSet(Depress, 15, 15, 2, new WorkingSet(15, 0, new Progress(1, Progress.ProgressUnit.REPS)));
        StraightSet scapplu = new StraightSet(60, ScapPLU, 3);
        StraightSet ninety = new StraightSet(60, Ninety, 3);
        TrainingDay straighta = new TrainingDay("Straight arm A", List.of(pseudoraise, fllift, depress, scapplu, ninety));


        Exercise ArcherPSU = exerciseRepoService.findByName(Exercises.ArcherPSU.name()).orElseThrow();
        Exercise Fly = exerciseRepoService.findByName(Exercises.Fly.name()).orElseThrow();
        Exercise DBOHE = exerciseRepoService.findByName(Exercises.OHE.name()).orElseThrow();
        Exercise SRly = exerciseRepoService.findByName(Exercises.SRLying.name()).orElseThrow();
        Exercise AD = exerciseRepoService.findByName(Exercises.AD.name()).orElseThrow();

        StraightSet apsu = new StraightSet(90, ArcherPSU, 3);
        StraightSet fly = new StraightSet(60, Fly, 4);
        StraightSet ohe = new StraightSet(60, DBOHE, 4);
        StraightSet srly = new StraightSet(45, SRly, 4);
        MayoSet ad = new MayoSet(AD, 5, 5, 2, new WorkingSet(15, 2, new Progress(1, Progress.ProgressUnit.REPS)));
        TrainingDay pushb = new TrainingDay("Push B", List.of(apsu, fly, ohe, srly, ad));


        Exercise Chins = exerciseRepoService.findByName(Exercises.Chinup.name()).orElseThrow();
        Exercise DBRow = exerciseRepoService.findByName(Exercises.DBRow.name()).orElseThrow();
        Exercise HCurl = exerciseRepoService.findByName(Exercises.HammerCurl.name()).orElseThrow();
        Exercise BBTwist = exerciseRepoService.findByName(Exercises.BBTwist.name()).orElseThrow();

        StraightSet chins = new StraightSet(90, Chins, 4);
        StraightSet dbrow = new StraightSet(60, DBRow, 3);
        StraightSet hcurl = new StraightSet(60, HCurl, 4);
        StraightSet rvfly2 = new StraightSet(45, RvFly, 3);
        MayoSet bbtwist = new MayoSet(BBTwist, 10, 10, 1, new WorkingSet(40, 10, new Progress(2, Progress.ProgressUnit.REPS)));
        TrainingDay pullb = new TrainingDay("Pull B", List.of(chins, dbrow, hcurl, rvfly2, bbtwist));


        Exercise DL = exerciseRepoService.findByName(Exercises.BackSquat.name()).orElseThrow();
        Exercise Legex = exerciseRepoService.findByName(Exercises.BWlegex.name()).orElseThrow();
        Exercise Sprinter = exerciseRepoService.findByName(Exercises.RvSprinter.name()).orElseThrow();
        Exercise CalveUni = exerciseRepoService.findByName(Exercises.CalveRaise_unilat.name()).orElseThrow();

        StraightSet dl = new StraightSet(120, DL, 4);
        StraightSet legex = new StraightSet(60, Legex, 4);
        StraightSet sprinter = new StraightSet(60, Sprinter, 2);
        StraightSet calveuni = new StraightSet(60, CalveUni, 4);
        TrainingDay legsb = new TrainingDay("Legs B", List.of(dl, legex, sprinter, calveuni));


        Exercise PLPSU = exerciseRepoService.findByName(Exercises.PlanchePSU.name()).orElseThrow();
        Exercise ScapPSU = exerciseRepoService.findByName(Exercises.ScapPSU.name()).orElseThrow();
        Exercise Legraise = exerciseRepoService.findByName(Exercises.LegRaise.name()).orElseThrow();

        StraightSet plpsu = new StraightSet(90, PLPSU, 4);
        StraightSet fllift2 = new StraightSet(90, FLLift, 4);
        SuperSet scaps = new SuperSet(List.of(ScapPSU, ScapPLU),
                List.of(new SetList(List.of(new WorkingSet(14, 10, new Progress(1, Progress.ProgressUnit.REPS)), new WorkingSet(12, 10, new Progress(1, Progress.ProgressUnit.REPS)))),
                        new SetList(List.of(new WorkingSet(14, 10, new Progress(1, Progress.ProgressUnit.REPS)),new WorkingSet(12, 10, new Progress(1, Progress.ProgressUnit.REPS))))));
        StraightSet legraise = new StraightSet(60, Legraise, 3);
        TrainingDay straightb = new TrainingDay("Straight arm B", List.of(plpsu, fllift2, scaps, legraise));


        Exercise PSU = exerciseRepoService.findByName(Exercises.Pushup.name()).orElseThrow();
        Exercise IncFly = exerciseRepoService.findByName(Exercises.Fly_Upper.name()).orElseThrow();
        Exercise DBOHP = exerciseRepoService.findByName(Exercises.DBOHP.name()).orElseThrow();
        Exercise BWOHE = exerciseRepoService.findByName(Exercises.BWTricEx.name()).orElseThrow();
        Exercise UROW = exerciseRepoService.findByName(Exercises.DB_UprightRow.name()).orElseThrow();
        Exercise ExtRot = exerciseRepoService.findByName(Exercises.ExRt.name()).orElseThrow();

        StraightSet psu = new StraightSet(90, PSU, 3);
        StraightSet infly = new StraightSet(60, IncFly, 4);
        StraightSet dbohp = new StraightSet(60, DBOHP, 3);
        StraightSet bwohe = new StraightSet(60, BWOHE, 3);
        StraightSet urow = new StraightSet(45, UROW, 3);
        StraightSet exrt = new StraightSet(45, ExtRot, 3);
        TrainingDay pushc = new TrainingDay("Push C", List.of(psu, infly, dbohp, bwohe, urow, exrt));


        Exercise PLU = exerciseRepoService.findByName(Exercises.Pullups.name()).orElseThrow();
        Exercise BBROW = exerciseRepoService.findByName(Exercises.BBRow.name()).orElseThrow();
        Exercise IncCurl = exerciseRepoService.findByName(Exercises.IncCurl.name()).orElseThrow();
        Exercise Dead1 = exerciseRepoService.findByName(Exercises.Dead1Arm.name()).orElseThrow();

        StraightSet plu = new StraightSet(60, PLU, 4);
        StraightSet bbrow = new StraightSet(60, BBROW, 3);
        StraightSet inccurl = new StraightSet(60, IncCurl, 3);
        MayoSet rvfly3 = new MayoSet(RvFly, 15, 15, 2, new WorkingSet(10, 10, new Progress(1, Progress.ProgressUnit.REPS)));
        StraightSet dead1 = new StraightSet(60, Dead1, List.of(new WorkingSet(45, 0, new Progress(1, Progress.ProgressUnit.SECONDS))));
        TrainingDay pullc = new TrainingDay("Pull C", List.of(plu, bbrow, inccurl, rvfly3, dead1));


        Exercise Stepup = exerciseRepoService.findByName(Exercises.SlowStepUp.name()).orElseThrow();
        Exercise Calve = exerciseRepoService.findByName(Exercises.CalveRaise.name()).orElseThrow();
        Exercise Glutelunge = exerciseRepoService.findByName(Exercises.RvGluteLunge.name()).orElseThrow();

        StraightSet stepup = new StraightSet(90, Stepup, 3);
        StraightSet glutelunge = new StraightSet(60, Glutelunge, 3);
        MayoSet squats = new MayoSet(BackSquat, 5,5,2,new WorkingSet(30, 10, new Progress(1, Progress.ProgressUnit.REPS)));
        MayoSet calve = new MayoSet(Calve, 5,5,2,new WorkingSet(36, 0, new Progress(1, Progress.ProgressUnit.REPS)));
        TrainingDay legsc = new TrainingDay("Legs C", List.of(stepup, glutelunge, squats, calve));


        Exercise PLLift = exerciseRepoService.findByName(Exercises.PlancheLifts.name()).orElseThrow();
        Exercise FLRaise = exerciseRepoService.findByName(Exercises.FLRaise.name()).orElseThrow();
        Exercise Tucks = exerciseRepoService.findByName(Exercises.HandsBackTucks.name()).orElseThrow();
        Exercise LyingLegs = exerciseRepoService.findByName(Exercises.LyingLegRaise.name()).orElseThrow();
        StraightSet pllift = new StraightSet(90, PLLift, 5);
        StraightSet flraise = new StraightSet(90, FLRaise, 5);
        StraightSet scapplu2 = new StraightSet(60, ScapPLU, 3);
        StraightSet depress2 = new StraightSet(60, Depress, 3);
        SuperSet tucks = new SuperSet(List.of(LyingLegs, Tucks),
                List.of(new SetList(List.of(new WorkingSet(10, 0, new Progress(1, Progress.ProgressUnit.REPS)), new WorkingSet(9, 0, new Progress(1, Progress.ProgressUnit.REPS)))),
                        new SetList(List.of(new WorkingSet(10, 0, new Progress(1, Progress.ProgressUnit.REPS)), new WorkingSet(9, 0, new Progress(1, Progress.ProgressUnit.REPS))))));

        TrainingDay straightc = new TrainingDay("Straight arm C", List.of(pllift, flraise, scapplu2, depress2, tucks));

        TrainingUnit unitA = new TrainingUnit("Unit A");
        TrainingUnit unitB = new TrainingUnit("Unit B");
        TrainingUnit unitC = new TrainingUnit("Unit C");

        unitA.addTrainingDay(pushA);
        unitA.addTrainingDay(pulla);
        unitA.addTrainingDay(legsa);
        unitA.addTrainingDay(straighta);
        unitA.addTrainingDay(new TrainingDay("Rest A"));
        unitB.addTrainingDay(pushb);
        unitB.addTrainingDay(pullb);
        unitB.addTrainingDay(legsb);
        unitB.addTrainingDay(straightb);
        unitB.addTrainingDay(new TrainingDay("Rest B"));
        unitC.addTrainingDay(pushc);
        unitC.addTrainingDay(pullc);
        unitC.addTrainingDay(legsc);
        unitC.addTrainingDay(straightc);
        unitC.addTrainingDay(new TrainingDay("Rest C"));

        Microcycle microcycle1 = new Microcycle("Micro 1");
        microcycle1.getTrainingUnits().addAll(List.of(unitA, unitB, unitC));

        Mesocycle mesocycle = new Mesocycle("PPLS");
        mesocycle.setDescription("""
                Push, Pull, Legs, Straight Arm skills. Mix between weights and calisthenics.
                Perform all days of a unit (Push A, Pull A, Legs A, Straight Arm A, Rest A) before moving onto the next unit.
                After you have completed Unit C, start again with Unit A but progress each exercise as indicated (weight, reps, seconds). Also add 1 set to all exercises.
                """);
        mesocycle.getMicrocycles().add(microcycle1);

        return mesocycle;
    }
}