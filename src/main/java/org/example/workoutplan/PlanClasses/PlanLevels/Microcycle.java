package org.example.workoutplan.PlanClasses.PlanLevels;

import java.util.ArrayList;
import java.util.List;

public class Microcycle {
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    private String name = "";
    private String description = "";

    private final List<TrainingUnit> trainingUnits = new ArrayList<>(3);

    public List<TrainingUnit> getTrainingUnits() {
        return trainingUnits;
    }

    public Microcycle(String name, String description) {
        this.name = name; this.description = description;
    }
}
