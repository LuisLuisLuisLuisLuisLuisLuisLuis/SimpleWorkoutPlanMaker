package org.example.workoutplan.PlanClasses.Exercises;

import org.example.workoutplan.PlanClasses.Muscles.Muscles;

import java.util.List;

public final class Exercises {
    public static final Exercise LegRaise = new Exercise("Leg raise", "Hang from a bar and raise your straight legs up. To make it easier, only raise your knees up. At the top, your hips should be bent by at least 90 degrees.", List.of(Muscles.LowerAbs), List.of());
    public static final Exercise AD = new Exercise("Angels and Devils", "Perform snow angels but lying on your belly instead. Let the hands touch at the top and also behind your back.", List.of(Muscles.RotatorCuff, Muscles.LowerTraps), List.of());
    public static final Exercise Acrossbodycurl = new Exercise("DB across body curls", "Stand with a pair of dumbbells in your hand. Touch the dumbbell to your upper chest on the opposite side. One rep is left + right side.", List.of(Muscles.Brachioradialis, Muscles.Brachialis), List.of());
    public static final Exercise BBRow = new Exercise("Bent over barbell rows", "Bend over as far as is comfortable for the exercise. Row with a barbell, keeping your back straight.", List.of(Muscles.Lats, Muscles.UpperBack_exclLats), List.of(Muscles.LowerBack, Muscles.RearDelt, Muscles.Brachialis, Muscles.Brachioradialis));
    public static final Exercise CalveRaise = new Exercise("Calve raise", "Stand on the edge of a stair or something similar. Stand on the ball of your feet so that your heels can drop down. Drop down your heels slowly. Pause at the bottom, then come back up. You don't need to come up so much that you stand on your toes. Lifting to a neutral position suffices.", List.of(Muscles.Calves), List.of());
    public static final Exercise CalveRaise_unilat = new Exercise("Calve raises, unilateral", "Perform calve raises but standing on one leg.", List.of(Muscles.Calves), List.of());
    public static final Exercise BW_Fly = new Exercise("Bodyweight Fly", "Hang rings from a bar. Hold them as if you were to do pushpus on them but instead, move your arms like you do in dumbbell flys.", List.of(Muscles.Pecs), List.of(Muscles.FrontDelt));
    public static final Exercise BWRow = new Exercise("Bodyweight rows", "Keeping your feet on the ground and your body in a straight line throughout, pull yourself to a bar, aiming to touch it with your chest, although touching is not needed.", List.of(Muscles.Lats, Muscles.UpperBack_exclLats), List.of(Muscles.Brachioradialis, Muscles.Brachialis, Muscles.RearDelt));
    public static final Exercise BWTricEx = new Exercise("BW Triceps extensions", "Find a low bar. Perform skullcrushers with your bodyweight, but lower down so that the bar clears your head, stretching the triceps more.", List.of(Muscles.Triceps), List.of());
    public static final Exercise DBCurl = new Exercise("DB bicep curl", "Dumbbell bicep curl. Keep hands supinated throughout.", List.of(Muscles.Biceps), List.of());
    public static final Exercise DB_UprightRow = new Exercise("Dumbbell upright rows", "Hold a pair of dumbbells in front of your hips or slightly to the side. Pull them straight up to the level of your shoulders, then let them down. You can do this a bit explosively, but not extensively.", List.of(Muscles.SideDelt), List.of());
    public static final Exercise Deadlift = new Exercise("Deadlift", "Deadlift. Watch a detailed technique guide for this.", List.of(Muscles.Hams, Muscles.Glutes), List.of(Muscles.Quads, Muscles.LowerBack, Muscles.Traps));
    public static final Exercise DiamondPSU = new Exercise("Diamond pushups", "Perform pushups. Place the hands as far together as is still comfortable and keep them at about chest level or slightly below.", List.of(Muscles.Triceps), List.of(Muscles.FrontDelt, Muscles.Pecs));
    public static final Exercise Fly = new Exercise("Flys", "Lie on a bench (alternatively on floor). Hold a pair of dumbells in front of you with almost straight arms. Retract and pack your scapulas to expose the pectoral muscles. Turn your hands so that the insides face each other. With slightly bent arms, lower the dumbbells down to the sides, opening up the chest. Lower them as far down as is comfortableThen bring them back up using the chest. It's not necessary to bring them up all the way.", List.of(Muscles.Pecs), List.of(Muscles.FrontDelt));
    public static final Exercise Fly_Upper = new Exercise("Flys, focus on upper chest", "Perform flys, focusing on the upper chest.", List.of(Muscles.Pecs, Muscles.UpperChest), List.of(Muscles.FrontDelt));
    public static final Exercise Pullups = new Exercise("Pullups", "Pullups. Use an overhand grip. Start with straight arms at the bottom. Pull up until your chin clears the bar, then come down again.", List.of(Muscles.Lats), List.of(Muscles.Brachialis, Muscles.Brachioradialis));
    public static final Exercise PseudoplPSU = new Exercise("Pseudo planche pushups", "Get into a planche lean and perform pushups.", List.of(Muscles.FrontDelt), List.of(Muscles.UpperChest, Muscles.SerratusAnt));
    public static final Exercise Pushup_Pecs = new Exercise("Pushup", "Perform pushups with at least shoulder wide hand placement. Keep the shoulder blades retracted throughout, exposing the pectoral muscles. Press using the chest.", List.of(Muscles.Pecs), List.of(Muscles.Triceps, Muscles.FrontDelt));
    public static final Exercise RDL = new Exercise("RDL", "Romanian Deadlift (RDL). Watch a technique guide for more information.", List.of(Muscles.Hams), List.of(Muscles.LowerBack, Muscles.Glutes));
    public static final Exercise RvGluteLunge = new Exercise("Reverse Lunge with elevated front foot", "Perform a reverse lunge but elevate your front foot slightly (~10cm)", List.of(Muscles.Glutes), List.of());
    public static final Exercise RvLunge = new Exercise("Reverse Lunge", "Perform a lunge but step backwards instead of forwards.", List.of(Muscles.Quads), List.of(Muscles.Glutes));
    public static final Exercise RvSprinter = new Exercise("Reverse sprinter lunge", "Perform a reverse lunge but lean forward until your hands are at least as far forward as your toes. Then come back up.", List.of(Muscles.Glutes), List.of());
    public static final Exercise Squat = new Exercise("Squat", "Squat. Watch technique guide for more information.", List.of(Muscles.Quads), List.of(Muscles.Glutes));
    public static final Exercise VW = new Exercise("Vs and Ws", "V: Bend at the hips until your upper body is almost parallel to the ground. Let your arms hang down. Then, lift your arms in front of you as high as you can while keeping them straight. Your upper body and arms should form a 'Y' shape at the top. Don't shrug your shoulders up but keep them down and back.\nW: Bend at the hips until your upper body is almost parallel to the ground. Let your arms hang down. Then, lift your hands and arms up to form a 'W' shape with your head and hands until your hands are at the height of your head. At the top, your elbows should have a 90 degree bend and your palms should face your head.\nFirst, perform a set of Vs, then perform a set of Ws.", List.of(Muscles.RotatorCuff, Muscles.LowerTraps), List.of(Muscles.LowerBack));

    public static final List<Exercise> allExercises = List.of(
            LegRaise,
            AD,
            Acrossbodycurl,
            BBRow,
            CalveRaise,
            CalveRaise_unilat,
            BW_Fly,
            BWRow,
            BWTricEx,
            DBCurl,
            DB_UprightRow,
            Deadlift,
            DiamondPSU,
            Fly,
            Fly_Upper,
            Pullups,
            PseudoplPSU,
            Pushup_Pecs,
            RDL,
            RvGluteLunge,
            RvLunge,
            RvSprinter,
            Squat,
            VW
    );
}
