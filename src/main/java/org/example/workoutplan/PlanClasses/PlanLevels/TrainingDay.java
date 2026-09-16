package org.example.workoutplan.PlanClasses.PlanLevels;

import org.example.workoutplan.PlanClasses.Techniques.Technique;

import java.util.ArrayList;
import java.util.List;

public class TrainingDay {
    public List<Technique> getWork() {
        return work;
    }

    private final List<Technique> work = new ArrayList<>(5);

    public TrainingDay(List<Technique> techniques) {
        this.work.addAll(techniques);
    }
    public TrainingDay() {}
}
