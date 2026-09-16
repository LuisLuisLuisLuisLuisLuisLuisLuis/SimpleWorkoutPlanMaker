package org.example.workoutplan.PlanClasses.PlanLevels;

import java.util.ArrayList;
import java.util.List;

public class TrainingUnit {
    private final List<TrainingDay> trainingDays = new ArrayList<>(4);

    private String name = "";

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public List<TrainingDay> getTrainingDays() {
        return trainingDays;
    }

    public TrainingUnit(String name) {
        this.name = name;
    }


}
