package org.example.workoutplan.PlanClasses.WaysOfProgress;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
@Entity
public class Progress {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonIgnore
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
