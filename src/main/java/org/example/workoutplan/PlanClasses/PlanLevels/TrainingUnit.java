package org.example.workoutplan.PlanClasses.PlanLevels;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.util.ArrayList;
import java.util.List;

@Entity
/**
 * Corresponds to a week or unit of a split.
 * Contains multiple training days.
 */
public class TrainingUnit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    protected TrainingUnit() {}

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
