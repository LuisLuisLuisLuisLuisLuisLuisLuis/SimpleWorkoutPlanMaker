package org.example.workoutplan.PlanClasses.Techniques;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import org.example.workoutplan.PlanClasses.Exercises.Exercise;

import java.util.ArrayList;
import java.util.List;

@Entity
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public class SuperSet extends Technique {

    public static final String typeName = "Super set";

    public SuperSet() {
        super.name = typeName;
        super.description = "Perform different exercises after each other.";
    }

    @ManyToMany
    @OrderColumn(name = "exerciseOrder")
    private final List<Exercise> exercises = new ArrayList<>(2);

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderColumn(name = "setListOrder")
    @JoinColumn(name = "superset_id")
    private final List<SetList> setMatrix = new ArrayList<>(4);

    public List<SetList> getSetMatrix() {
        return setMatrix;
    }

    public List<Exercise> getExercises() {
        return exercises;
    }

    @JsonCreator
    public SuperSet(@JsonProperty("exercises") List<Exercise> exercises, @JsonProperty("setMatrix") List<SetList> setMatrix) {
        this();
        this.exercises.addAll(exercises);
        this.setMatrix.addAll(setMatrix);
    }

}
