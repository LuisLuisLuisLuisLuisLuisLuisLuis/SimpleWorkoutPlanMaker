package org.example.workoutplan.PlanClasses.Techniques;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import org.example.workoutplan.PlanClasses.Exercises.Exercise;

@Entity
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public class MayoSet extends Technique{

    public static final String typeName = "Mayo set";

    public MayoSet() {
        super.name = typeName;
        super.description = "Perform 1 regular set. Rest " + initialRest + " seconds. Then perform " + multiplier +
                " times as many reps as you performed in the first set, resting for " + rest + " seconds each time you reach failure.";
    }

    private int initialRest = 10;

    private int rest = 10;

    private int multiplier = 2;

    @ManyToOne
    private Exercise exercise;

    public Exercise getExercise() {
        return exercise;
    }

    /** The initial set, serving as factor for the multiplier.*/

    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    private WorkingSet workingSet = new WorkingSet();

    @JsonCreator
    public MayoSet(@JsonProperty("exercise") Exercise exercise, @JsonProperty("rest") int rest, @JsonProperty("initialRest") int initialRest, @JsonProperty("multiplier") int multiplier, @JsonProperty("initialSet") WorkingSet initialSet) {
        this();
        this.exercise = exercise;
        this.rest = rest;
        this.initialRest = initialRest;
        this.multiplier = multiplier;
        this.workingSet = initialSet;
    }

    public WorkingSet getWorkingSet() {
        return workingSet;
    }

    public void setWorkingSet(WorkingSet workingSet) {
        this.workingSet = workingSet;
    }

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
}
