package org.example.workoutplan.PlanClasses.Muscles;

import java.util.List;

public class Muscles {
    public static Muscle Biceps = new Muscle("Biceps");
    public static Muscle Brachialis = new Muscle("Brachialis");
    public static Muscle Brachioradialis = new Muscle("Brachioradialis");
    public static Muscle Calves = new Muscle("Calves");
    public static Muscle FrontDelt = new Muscle("FrontDelt");
    public static Muscle Glutes = new Muscle("Glutes");
    public static Muscle Hams = new Muscle("Hams");
    public static Muscle Lats = new Muscle("Lats");
    public static Muscle LowerAbs = new Muscle("LowerAbs");
    public static Muscle LowerBack = new Muscle("LowerBack");
    public static Muscle LowerTraps = new Muscle("LowerTraps");
    public static Muscle Obliques = new Muscle("Obliques");
    public static Muscle Pecs = new Muscle("Pecs");
    public static Muscle Quads = new Muscle("Quads");
    public static Muscle RearDelt = new Muscle("RearDelt");
    public static Muscle Rhomboids = new Muscle("Rhomboids");
    public static Muscle RotatorCuff = new Muscle("RotatorCuff");
    public static Muscle SerratusAnt = new Muscle("SerratusAnt");
    public static Muscle SideDelt = new Muscle("SideDelt");
    public static Muscle Traps = new Muscle("Traps");
    public static Muscle Triceps = new Muscle("Triceps");
    public static Muscle UpperAbs = new Muscle("UpperAbs");
    public static Muscle UpperBack_exclLats = new Muscle("UpperBack_exclLats");
    public static Muscle UpperChest = new Muscle("UpperChest");

    public static List<Muscle> allMuscles = List.of(
            Biceps,
            Brachialis,
            Brachioradialis,
            Calves,
            FrontDelt,
            Glutes,
            Hams,
            Lats,
            LowerAbs,
            LowerBack,
            LowerTraps,
            Obliques,
            Pecs,
            Quads,
            RearDelt,
            Rhomboids,
            RotatorCuff,
            SerratusAnt,
            SideDelt,
            Traps,
            Triceps,
            UpperAbs,
            UpperBack_exclLats,
            UpperChest
    );
}
