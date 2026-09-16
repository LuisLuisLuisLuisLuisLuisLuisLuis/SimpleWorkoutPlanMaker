package org.example.workoutplan.PlanClasses.Exercises;

import org.example.workoutplan.PlanClasses.Muscles.Muscle;

import java.util.List;

public interface Exercise {

    List<Muscle> getSecondaryTargets();

    String getName();

    String getDescription();

    List<Muscle> getPrimaryTargets();
}

