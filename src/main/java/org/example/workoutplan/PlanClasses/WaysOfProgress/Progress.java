package org.example.workoutplan.PlanClasses.WaysOfProgress;

public class Progress {
    private final double increment;
    private final int N;
    private final ProgressUnit progressUnit;

    public Progress(double increment, ProgressUnit progressUnit, int n) {
        this.increment = increment;
        this.N = n;
        this.progressUnit = progressUnit;
    }

    public double getIncrement() {
        return increment;
    }

    public int getN() {
        return N;
    }

    public ProgressUnit getProgressUnit() {
        return progressUnit;
    }

}
