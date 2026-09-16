package org.example.workoutplan.PlanClasses.Muscles;

public class LowerBack implements MuscleInt {
    private LowerBack() {}

    private static final LowerBack instance = new LowerBack();

    public static LowerBack get() {
        return instance;
    }

    @Override
    public String getName() {
        return "Lower back / Spinal erectors";
    }
}
