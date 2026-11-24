package org.example.workoutplan.PlanClasses.Exercises;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import org.example.workoutplan.PlanClasses.Muscles.Muscle;

import java.util.ArrayList;
import java.util.List;

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
@Entity()
public class Exercise {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name = "";
    @Column(length = 1200)
    private String description = "";
    @ManyToMany
    private final List< Muscle> primaryTargets = new ArrayList<>();
    @ManyToMany
    private final List<Muscle> secondaryTargets = new ArrayList<>();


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

    protected Exercise() {}

    @JsonCreator
    public Exercise (@JsonProperty("name") String name, @JsonProperty("description") String description, @JsonProperty("primaryTargets") List<Muscle> primaryTargets, @JsonProperty("secondaryTargets") List<Muscle> secondaryTargets) {
        this.name = name;
        this.description = description;
        this.primaryTargets.addAll(primaryTargets);
        this.secondaryTargets.addAll(secondaryTargets);
    }

}