package org.example.workoutplan.PlanClasses.PlanLevels;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Mesocycle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public Mesocycle() {}

    public Mesocycle(String name) {
        this.name = name;
    }

    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    private final List<Microcycle> microcycles = new ArrayList<>(4);

    public List<Microcycle> getMicrocycles() {
        return microcycles;
    }


}
