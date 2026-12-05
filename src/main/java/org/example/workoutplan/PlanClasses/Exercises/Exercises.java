package org.example.workoutplan.PlanClasses.Exercises;

import org.example.workoutplan.PlanClasses.Muscles.Muscles;

import java.util.List;

public final class Exercises {

    //pull
    public static Exercise Shrug = new Exercise("Shrugs", "Shrug", List.of(Muscles.Traps), List.of());
    public static Exercise DBRow = new Exercise("Bent over dumbbell rows", "Bend over as far as is comfortable for the exercise. Row with dumbbells, keeping your back straight.", List.of(Muscles.Lats), List.of(Muscles.LowerBack, Muscles.RearDelt, Muscles.Brachialis, Muscles.Brachioradialis));
    public static Exercise Tripod = new Exercise("Tripod rows", "One arm dumbbell rows, using the other arm to lean on a bench.", List.of(Muscles.Lats), List.of(Muscles.RearDelt, Muscles.Brachialis, Muscles.Brachioradialis));
    public static Exercise BBRow = new Exercise("Bent over barbell rows", "Bend over as far as is comfortable for the exercise. Row with a barbell, keeping your back straight.", List.of(Muscles.Lats), List.of(Muscles.LowerBack, Muscles.RearDelt, Muscles.Brachialis, Muscles.Brachioradialis));
    public static Exercise Acrossbodycurl = new Exercise("DB across body curls", "Stand with a pair of dumbbells in your hand. Touch the dumbbell to your upper chest on the opposite side. One rep is left + right side.", List.of(Muscles.Brachioradialis, Muscles.Brachialis), List.of());
    public static Exercise BWRow = new Exercise("Bodyweight rows", "Keeping your feet on the ground and your body in a straight line throughout, pull yourself to a bar, aiming to touch it with your chest, although touching is not needed.", List.of(Muscles.Lats), List.of(Muscles.Brachioradialis, Muscles.Brachialis, Muscles.RearDelt));
    public static Exercise DBCurl = new Exercise("DB bicep curl", "Dumbbell bicep curl. Keep hands supinated throughout.", List.of(Muscles.Biceps), List.of());
    public static Exercise HammerCurl = new Exercise("DB hammer curl", "Dumbbell hammer curl. Keep hands neutral throughout.", List.of(Muscles.Brachialis, Muscles.Brachioradialis), List.of());
    public static Exercise Pullups = new Exercise("Pullups", "Pullups. Use an overhand grip. Start with straight arms at the bottom. Pull up until your chin clears the bar, then come down again.", List.of(Muscles.Lats), List.of(Muscles.Brachialis, Muscles.Brachioradialis));
    public static Exercise Chinup = new Exercise("Chinups", "Pullups. Use an underhand grip. Start with straight arms at the bottom. Pull up until your chin clears the bar, then come down again.", List.of(Muscles.Lats), List.of(Muscles.Biceps));
    public static Exercise NeutralPullup = new Exercise("Neutral Pullups", "Pullups. Use parallel bars for grip. Start with straight arms at the bottom. Pull up until your chin clears the bar, then come down again.", List.of(Muscles.Lats), List.of(Muscles.Brachialis, Muscles.Brachioradialis));
    public static Exercise FLLift = new Exercise("Front Lever Lift", "From a dead hang, lift into a front lever progression of your choice, then come down again.", List.of(Muscles.Lats), List.of());
    public static Exercise FLRaise = new Exercise("Front Lever Raises", "From a front lever progression of your choice, lift into an inverted hang. Then lower into your front lever progression.", List.of(Muscles.Lats), List.of());
    public static Exercise FLRow = new Exercise("Front Lever Row", "Perform rows in a front lever progression of your choice.", List.of(Muscles.Lats), List.of());
    public static Exercise ArcherPLU = new Exercise("Archer Pullup", "Perform pullups but keep one arm straight", List.of(Muscles.Lats, Muscles.Brachialis, Muscles.Brachioradialis), List.of());
    public static Exercise RvFly = new Exercise("Reverse Fly", "Reverse Fly", List.of(Muscles.RearDelt), List.of());
    public static Exercise IncCurl = new Exercise("Incline curl", "Perform dumbbell curls lying on an incline but ideally flat bench.", List.of(Muscles.Biceps), List.of());
    public static List<Exercise> pull = List.of(Shrug, DBRow, Tripod, BBRow, Acrossbodycurl, BWRow, DBCurl, HammerCurl, Pullups, Chinup, NeutralPullup, FLLift, FLRaise, FLRow, ArcherPLU, RvFly, IncCurl);


    //push
    public static Exercise BW_Fly = new Exercise("Bodyweight Fly", "Hang rings from a bar. Hold them as if you were to do pushpus on them but instead, move your arms like you do in dumbbell flys.", List.of(Muscles.Pecs), List.of(Muscles.FrontDelt));
    public static Exercise BWTricEx = new Exercise("BW Triceps extensions", "Find a low bar. Perform skullcrushers with your bodyweight, but lower down so that the bar clears your head, stretching the triceps more.", List.of(Muscles.Triceps), List.of());
    public static Exercise BenchDips = new Exercise("Bench dips", "Place your hands on a bench standing behind you. With straight legs, perform dips without rounding the shoulders forward.", List.of(Muscles.Triceps), List.of());
    public static Exercise DiamondPSU = new Exercise("Diamond pushups", "Perform pushups. Place the hands as far together as is still comfortable and keep them at about chest level or slightly below.", List.of(Muscles.Triceps), List.of(Muscles.FrontDelt, Muscles.Pecs));
    public static Exercise Fly = new Exercise("Flys", "Lie on a bench (alternatively on floor). Hold a pair of dumbells in front of you with almost straight arms. Retract and pack your scapulas to expose the pectoral muscles. Turn your hands so that the insides face each other. With slightly bent arms, lower the dumbbells down to the sides, opening up the chest. Lower them as far down as is comfortableThen bring them back up using the chest. It's not necessary to bring them up all the way.", List.of(Muscles.Pecs), List.of(Muscles.FrontDelt));
    public static Exercise Fly_Upper = new Exercise("Incline flys", "Perform flys on an incline bench.", List.of(Muscles.Pecs, Muscles.UpperChest), List.of(Muscles.FrontDelt));
    public static Exercise PseudoplPSU = new Exercise("Pseudo planche pushups", "Get into a planche lean and perform pushups.", List.of(Muscles.FrontDelt), List.of(Muscles.UpperChest, Muscles.SerratusAnt));
    public static Exercise PlancheLifts = new Exercise("Planche Lifts", "From an L-Sit, lean into a planche progression of your choice. Hold for 1-3 seconds, then come back down.", List.of(Muscles.FrontDelt), List.of(Muscles.UpperChest, Muscles.SerratusAnt));
    public static Exercise PlanchePress = new Exercise("Planche Press", "From a planche progression of your choice, press into a handstand, then lower back into your planche progression.", List.of(Muscles.FrontDelt), List.of(Muscles.UpperChest, Muscles.SerratusAnt));
    public static Exercise PseudoPlanchePress = new Exercise("Pseudo Planche Press", "From a planche lean, press into a pike handstand, then lower back into the planche lean.", List.of(Muscles.FrontDelt), List.of(Muscles.UpperChest, Muscles.SerratusAnt));
    public static Exercise PlanchePSU = new Exercise("Planche PSU", "Perform pushups in a planche progression of your choice.", List.of(Muscles.FrontDelt), List.of(Muscles.UpperChest, Muscles.SerratusAnt));
    public static Exercise Pushup = new Exercise("Pushup", "Shoulder wide hands, go deep. If possible, elevate your hands so you can go deeper. Keep the shoulder blades retracted throughout, exposing the pectoral muscles. Lean slightly forward when going down and press back when going up.", List.of(Muscles.Pecs), List.of(Muscles.Triceps, Muscles.FrontDelt));
    public static Exercise DB_UprightRow = new Exercise("Dumbbell upright rows", "Hold a pair of dumbbells in front of your hips or slightly to the side. Pull them straight up to the level of your shoulders, then let them down. You can do this a bit explosively, but not extensively.", List.of(Muscles.SideDelt), List.of());
    public static Exercise DBTricEx = new Exercise("Triceps extensions", "Lie down on a bench and lift a pair of dumbbells over your head. Then lower them down to the sides and behind your head", List.of(Muscles.Triceps), List.of());
    public static Exercise OHE = new Exercise("Overhead triceps extensions", "Hold a pair of dumbbells (or only one at a time) over your head. Then lower them down behind your head", List.of(Muscles.Triceps), List.of());
    public static Exercise DBBench = new Exercise("Dumbbell bench press", "DB Bench press", List.of(Muscles.Triceps, Muscles.Pecs, Muscles.FrontDelt), List.of());
    public static Exercise DBIncBench = new Exercise("Incline Dumbbell press", "Perform dumbbell bench press on an incline bench.", List.of(Muscles.Triceps, Muscles.UpperChest, Muscles.Pecs, Muscles.FrontDelt), List.of());
    public static Exercise BBIncBench = new Exercise("Incline barbell press", "Perform barbell bench press on an incline bench.", List.of(Muscles.Triceps, Muscles.UpperChest, Muscles.Pecs, Muscles.FrontDelt), List.of());
    public static Exercise BBBench = new Exercise("Barbell bench press", "Barbell Bench press", List.of(Muscles.Triceps, Muscles.Pecs, Muscles.FrontDelt), List.of());
    public static Exercise BBOHP = new Exercise("Barbell overhead press", "Barbell overhead press", List.of(Muscles.Triceps, Muscles.FrontDelt), List.of());
    public static Exercise DBOHP = new Exercise("Dumbbell overhead press", "Dumbbell overhead press", List.of(Muscles.Triceps, Muscles.FrontDelt), List.of());
    public static Exercise SR = new Exercise("Dumbbell side raises", "Hold a pair of dumbbells at your sides. Raise them up at least until shoulder heigt, then lower down.", List.of(Muscles.SideDelt), List.of());
    public static Exercise SRLying = new Exercise("Lying dumbbell side raises", "Perform side raises unilaterally while lying on your side.", List.of(Muscles.SideDelt), List.of());
    public static Exercise ArcherPSU = new Exercise("Archer pushup", "Perform pushups but keep one arm straight", List.of(Muscles.FrontDelt, Muscles.Triceps, Muscles.Pecs), List.of());
    public static List<Exercise> push = List.of(BW_Fly, BWTricEx, BenchDips, DiamondPSU, Fly, Fly_Upper, PseudoplPSU, PlancheLifts, PlanchePress, PseudoPlanchePress,
            PlanchePSU, Pushup, DB_UprightRow, DBTricEx, OHE, DBBench, DBIncBench, BBIncBench, BBBench, BBOHP, DBOHP, SR, ArcherPSU, SRLying);

    //corrective
    public static Exercise AD = new Exercise("Angels and Devils", "Perform snow angels but lying on your belly instead. Let the hands touch at the top and also behind your back.", List.of(Muscles.RotatorCuff, Muscles.LowerTraps), List.of());
    public static Exercise VW = new Exercise("Vs and Ws", "V: Bend at the hips until your upper body is almost parallel to the ground. Let your arms hang down. Then, lift your arms in front of you as high as you can while keeping them straight. Your upper body and arms should form a 'Y' shape at the top. Don't shrug your shoulders up but keep them down and back.\nW: Bend at the hips until your upper body is almost parallel to the ground. Let your arms hang down. Then, lift your hands and arms up to form a 'W' shape with your head and hands until your hands are at the height of your head. At the top, your elbows should have a 90 degree bend and your palms should face your head.\nFirst, perform a set of Vs, then perform a set of Ws.", List.of(Muscles.RotatorCuff, Muscles.LowerTraps), List.of(Muscles.LowerBack));
    public static Exercise ExRt = new Exercise("DB external rotations", "Lie on one side with a dumbbell in your upper hand, elbow bent 90 degrees. Rotate your arm outward.", List.of(Muscles.RotatorCuff), List.of());
    public static Exercise ActiveHang = new Exercise("Scapular pullups", "From a dead hang, bring your shoulders down and back. Then lower down again into a dead hang", List.of(Muscles.RotatorCuff, Muscles.LowerTraps, Muscles.Rhomboids), List.of());
    public static Exercise DeadHang = new Exercise("Dead hang", "Hang from a bar", List.of(Muscles.Grip), List.of());
    public static Exercise Dead1Arm = new Exercise("1 Arm hang", "Hang with 1 arm from a bar", List.of(Muscles.Grip), List.of());
    public static Exercise BBTwist = new Exercise("Barbell twists", "Pick up a barbell with some light weight (over or underhand grip). Rotate it backwards or forwards in your hands for as long as you can.", List.of(Muscles.Grip), List.of());
    public static Exercise Depression = new Exercise("Scapular depression", "Get on P-bars and push your scapulas down and forward", List.of(Muscles.SerratusAnt), List.of());
    public static Exercise ScapPSU = new Exercise("Scapular pushups", "Perform pushups but only move your scapulas", List.of(Muscles.SerratusAnt), List.of());
    public static List<Exercise> corrective = List.of(AD, VW, ExRt, ActiveHang, DeadHang, Depression, ScapPSU, BBTwist, Dead1Arm);

    //legs
    public static Exercise CalveRaise = new Exercise("Calve raise", "Stand on the edge of a stair or something similar. Stand on the ball of your feet so that your heels can drop down. Drop down your heels slowly. Pause at the bottom, then come back up. You don't need to come up so much that you stand on your toes. Lifting to a neutral position suffices.", List.of(Muscles.Calves), List.of());
    public static Exercise CalveSquat = new Exercise("Calve raise in squat", "Perform calve raises while in bottom position of a squat.", List.of(Muscles.Calves), List.of());
    public static Exercise CalveRaise_unilat = new Exercise("Calve raises, unilateral", "Perform calve raises but standing on one leg.", List.of(Muscles.Calves), List.of());
    public static Exercise Deadlift = new Exercise("Deadlift", "Deadlift. Watch a detailed technique guide for this.", List.of(Muscles.Hams, Muscles.Glutes), List.of(Muscles.Quads, Muscles.LowerBack, Muscles.Traps));
    public static Exercise RDL = new Exercise("RDL", "Romanian Deadlift (RDL). Watch a technique guide for more information.", List.of(Muscles.Hams), List.of(Muscles.LowerBack, Muscles.Glutes));
    public static Exercise RvGluteLunge = new Exercise("Reverse Lunge with elevated front foot", "Perform a reverse lunge but elevate your front foot slightly (~10cm)", List.of(Muscles.Glutes), List.of());
    public static Exercise RvLunge = new Exercise("Reverse Lunge", "Perform a lunge but step backwards instead of forwards.", List.of(Muscles.Quads), List.of(Muscles.Glutes));
    public static Exercise RvSprinter = new Exercise("Reverse sprinter lunge", "Perform a reverse lunge but lean forward until your hands are at least as far forward as your toes. Then come back up.", List.of(Muscles.Glutes), List.of());
    public static Exercise BackSquat = new Exercise("Squat", "Regular back squat (high or low bar). Watch technique guide for more information.", List.of(Muscles.Quads), List.of(Muscles.Glutes));
    public static Exercise FrontSquat = new Exercise("Front Squat", "Front squat. Watch technique guide for more information.", List.of(Muscles.Quads), List.of(Muscles.Glutes));
    public static Exercise Shrimp = new Exercise("Shrimp Squat", "Shrimp Squat. Perfrom squats on one leg until. Go as deep as you can until your other leg's knee touches the ground.", List.of(Muscles.Quads), List.of());
    public static Exercise SlowStepUp = new Exercise("Step up (slow)", "Step onto a bench with one leg, then lower back down but don't touch the ground.", List.of(Muscles.Quads), List.of(Muscles.Glutes));
    public static Exercise BSS = new Exercise("Bulgarian Split Squat", "Bulgarian Split Squat", List.of(Muscles.Quads, Muscles.Glutes), List.of());
    public static Exercise BWlegex = new Exercise("Leg extensions (bodyweight)", "Get on your knees and with straight hips, lean back until you touch your heels. Use a band for assistance if needed.", List.of(Muscles.Quads), List.of());
    public static List<Exercise> legs = List.of(CalveRaise_unilat, CalveRaise, CalveSquat, Deadlift, RDL, RvGluteLunge, RvLunge, RvSprinter, BackSquat, FrontSquat, Shrimp, SlowStepUp, BSS, BWlegex);

    public static Exercise LegRaise = new Exercise("Leg raise", "Hang from a bar and raise your straight legs up. To make it easier, only raise your knees up. At the top, your hips should be bent by at least 90 degrees.", List.of(Muscles.LowerAbs), List.of());
    public static Exercise LyingLegRaise = new Exercise("Leg raise (lying)", "Lie down on your back and raise your straight legs up. Don't arch your lower back.", List.of(Muscles.LowerAbs), List.of());
    public static Exercise NinetyCrunch = new Exercise("9090 Crunch", "Lie on your back. While keeping 90 degree angles at your hips and knees, perform crunches", List.of(Muscles.UpperAbs), List.of());
    public static Exercise HandsBackTucks = new Exercise("Hands back tucks", "Sit down on the ground and support yourself with your hands behind your back. Lift your legs off the ground. Make your legs straight, then bring them back in.", List.of(Muscles.LowerAbs), List.of());
    public static List<Exercise> abs = List.of(LegRaise, LyingLegRaise, NinetyCrunch, HandsBackTucks);

    public static List<Exercise> allExercises() {
        List<Exercise> all = new java.util.ArrayList<>(push);
        all.addAll(pull);
        all.addAll(legs);
        all.addAll(corrective);
        all.addAll(abs);
        return all;
    }
}
