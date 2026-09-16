package org.example.workoutplan.PlanClasses.Muscles;

public class LowerAbs implements MuscleInt {
    private LowerAbs() {}

    private static final LowerAbs instance = new LowerAbs();

    public static LowerAbs get() {
        return instance;
    }

    @Override
    public String getName() {
        return "Lower abs";
    }
}
