package org.example.workoutplan.PlanClasses.Techniques;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import jakarta.persistence.*;
import org.example.workoutplan.PlanClasses.Exercises.Exercise;
import org.example.workoutplan.PlanClasses.PlanLevels.WorkingSet;

import java.util.ArrayList;
import java.util.List;

@Entity
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public class StraightSet extends Technique{

    protected StraightSet() {
        super.name = "Straight set";
        super.description = "Sets performed with equal rest in between.";
    }


    public int getRest() {
        return rest;
    }

    public void setRest(int rest) {
        this.rest = rest;
    }

    /** Rest between sets in seconds.*/
    private int rest = 60;

    public Exercise getExercise() {
        return exercise;
    }

    @ManyToOne
    private Exercise exercise;
    @OneToMany
    private final List<WorkingSet> workingSets = new ArrayList<>(3);

    public List<WorkingSet> getWorkingSets() {
        return workingSets;
    }

    public StraightSet(int rest, Exercise exercise){
        this();
        this.exercise = exercise;
        this.rest = rest;
    }
}
