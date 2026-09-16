package org.example.workoutplan.PlanClasses.Muscles;

public class SerratusAnt implements MuscleInt {
    private SerratusAnt() {}

    private static final SerratusAnt instance = new SerratusAnt();

    public static SerratusAnt get() {
        return instance;
    }

    @Override
    public String getName() {
        return "Serratus anterior";
    }
}
