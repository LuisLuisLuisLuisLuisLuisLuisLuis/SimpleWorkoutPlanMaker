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
    private Long id;

    private double increment;
    private ProgressUnit progressUnit;

    public Progress(double increment, ProgressUnit progressUnit) {
        this.increment = increment;
        this.progressUnit = progressUnit;
    }

    protected Progress() {}

    public double getIncrement() {
        return increment;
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
