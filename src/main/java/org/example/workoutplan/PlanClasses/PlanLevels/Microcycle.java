package org.example.workoutplan.PlanClasses.PlanLevels;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Microcycle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    protected Microcycle() {}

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

    public Microcycle(String name) {
        this.name = name;
    }
}
