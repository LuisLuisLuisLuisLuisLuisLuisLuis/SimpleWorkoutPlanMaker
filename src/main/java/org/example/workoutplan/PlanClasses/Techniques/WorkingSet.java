package org.example.workoutplan.PlanClasses.Techniques;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import org.example.workoutplan.PlanClasses.WaysOfProgress.Progress;

@Entity
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public class WorkingSet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Constructor for the case when no weight or reps are specified.
     */
    public WorkingSet() {}

    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    private Progress progress;
    private int reps = 0;
    private double weight = 0;

    public WorkingSet(int reps, double weight, Progress Progress) {
        this.reps = reps;
        this.weight = weight;
        this.progress = Progress;
    }

    public int getReps() {
        return reps;
    }

    public double getWeight() {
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
