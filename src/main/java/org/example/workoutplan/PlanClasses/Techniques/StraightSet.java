package org.example.workoutplan.PlanClasses.Techniques;

import jakarta.persistence.*;
import org.example.workoutplan.PlanClasses.Exercises.Exercise;
import org.example.workoutplan.PlanClasses.PlanLevels.WorkingSet;

import java.util.ArrayList;
import java.util.List;

@Entity
public class StraightSet implements Technique{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    protected StraightSet() {}

    @Override
    public String getName() {
        return "Straight set";
    }

    @Override
    public String getDescription() {
        return "Sets performed with equal rest in between.";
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

    private final List<WorkingSet> workingSets = new ArrayList<>(3);

    public List<WorkingSet> getWorkingSets() {
        return workingSets;
    }

    public StraightSet(int rest, Exercise exercise){
        this.exercise = exercise;
        this.rest = rest;
    }
}
