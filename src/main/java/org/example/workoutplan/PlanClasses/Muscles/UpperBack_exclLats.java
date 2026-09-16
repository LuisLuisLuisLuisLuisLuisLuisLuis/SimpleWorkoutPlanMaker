package org.example.workoutplan.PlanClasses.Muscles;

public class UpperBack_exclLats implements MuscleInt {

    private static final UpperBack_exclLats instance = new UpperBack_exclLats();

    public static UpperBack_exclLats get() {
        return instance;
    }

    @Override
    public String getName() {
        return "Upper back aside from the lats";
    }
}
