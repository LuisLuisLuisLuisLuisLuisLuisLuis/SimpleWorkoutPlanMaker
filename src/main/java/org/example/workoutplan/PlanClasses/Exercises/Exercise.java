package org.example.workoutplan.PlanClasses.Exercises;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import org.example.workoutplan.PlanClasses.Muscles.Muscle;

import java.util.ArrayList;
import java.util.List;

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
@Entity()
public class Exercise {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonIgnore
    private Long id;

    private String name = "";
    @Column(length = 1200)
    private String description = "";
    @ManyToMany
    private List< Muscle> primaryTargets = new ArrayList<>();
    @ManyToMany
    private List<Muscle> secondaryTargets = new ArrayList<>();


    public String name() {
        return name;
    }
    public String description() {
        return description;
    }
    public List<Muscle> primaryTargets() {
        return primaryTargets;
    }
    public List<Muscle> secondaryTargets() {
        return secondaryTargets;
    }


    public Exercise() {}


    public Exercise (
            String name,
            String description,
            List<Muscle> primaryTargets,
            List<Muscle> secondaryTargets
    ) {
        this.name = name;
        this.description = description;
        this.primaryTargets.addAll(primaryTargets);
        this.secondaryTargets.addAll(secondaryTargets);
    }

}