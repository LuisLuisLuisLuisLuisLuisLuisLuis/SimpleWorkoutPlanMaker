package org.example.workoutplan.PlanClasses.WaysOfProgress;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Progress {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double increment;
    private int N;
    private ProgressUnit progressUnit;

    public Progress(double increment, ProgressUnit progressUnit, int n) {
        this.increment = increment;
        this.N = n;
        this.progressUnit = progressUnit;
    }

    protected Progress() {}

    public double getIncrement() {
        return increment;
    }

    public int getN() {
        return N;
    }

    public ProgressUnit getProgressUnit() {
        return progressUnit;
    }

    public enum ProgressUnit {
        KILOS,
        REPS,
        SECONDS
    }

}
