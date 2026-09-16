package org.example.workoutplan.PlanClasses.PlanLevels;

import java.util.ArrayList;
import java.util.List;

public class Mesocycle {
    private final List<Microcycle> microcycles = new ArrayList<>(4);

    public List<Microcycle> getMicrocycles() {
        return microcycles;
    }
}
