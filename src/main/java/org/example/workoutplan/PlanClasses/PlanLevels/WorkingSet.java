package org.example.workoutplan.PlanClasses.PlanLevels;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import org.example.workoutplan.PlanClasses.WaysOfProgress.Progress;

@Entity
public class WorkingSet {

    @Id
    private Long id;

    public WorkingSet() {}

    private int reps = 0;
    private int weight = 0;
    @ManyToOne
    private Progress progress;

    public WorkingSet(int reps, int weight, Progress Progress) {
        this.reps = reps;
        this.weight = weight;
        this.progress = Progress;
    }

    public int getReps() {
        return reps;
    }

    public int getWeight() {
        return weight;
    }

    public Progress getProgress() {
        return progress;
    }

    public void setReps(int reps) {
        this.reps = reps;
    }

    public void setProgress(Progress Progress) {
        this.progress = Progress;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

}
