package org.example.workoutplan.PlanClasses.Techniques;

import jakarta.persistence.*;
import org.example.workoutplan.PlanClasses.Exercises.Exercise;
import org.example.workoutplan.PlanClasses.PlanLevels.WorkingSet;

@Entity
public class MayoSet implements Technique{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public MayoSet() {}

    @Override
    public String getName() {
        return "Mayo set";
    }

    @Override
    public String getDescription() {
        return "Perform 1 regular set. Rest " + initialRest + " seconds. Then perform " + multiplier +
                " times as many reps as you performed in the first set, resting for " + rest + " seconds each time you reach failure.";
    }


    private int initialRest = 10;

    public int getInitialRest() {
        return initialRest;
    }

    public void setInitialRest(int initialRest) {
        this.initialRest = initialRest;
    }

    public int getRest() {
        return rest;
    }

    public void setRest(int rest) {
        this.rest = rest;
    }

    public int getMultiplier() {
        return multiplier;
    }

    public void setMultiplier(int multiplier) {
        this.multiplier = multiplier;
    }

    private int rest = 10;

    private int multiplier = 2;

    @ManyToOne
    private Exercise exercise;

    public Exercise getExcercise() {
        return exercise;
    }

    /** The initial set, serving as factor for the multiplier.*/

    @OneToOne
    private WorkingSet workingSet;

    public WorkingSet getWorkingSet() {
        return workingSet;
    }

    public void setWorkingSet(WorkingSet workingSet) {
        this.workingSet = workingSet;
    }

    public MayoSet(Exercise exercise, int rest, int initialRest, int multiplier, WorkingSet initialSet) {
        this.exercise = exercise;
        this.rest = rest;
        this.initialRest = initialRest;
        this.multiplier = multiplier;
    }
}
