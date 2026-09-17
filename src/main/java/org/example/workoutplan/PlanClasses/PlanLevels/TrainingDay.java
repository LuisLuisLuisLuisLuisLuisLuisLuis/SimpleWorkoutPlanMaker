package org.example.workoutplan.PlanClasses.PlanLevels;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import org.example.workoutplan.PlanClasses.Techniques.Technique;

import java.util.ArrayList;
import java.util.List;

@Entity
public class TrainingDay {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    protected TrainingDay() {}

    public TrainingDay(String name) {
        this.name = name;
    }

    private String name = "";

    public List<Technique> getWork() {
        return work;
    }

    private final List<Technique> work = new ArrayList<>(5);

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
