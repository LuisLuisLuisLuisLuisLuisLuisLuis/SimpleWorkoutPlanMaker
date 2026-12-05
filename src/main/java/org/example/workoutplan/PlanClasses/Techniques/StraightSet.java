package org.example.workoutplan.PlanClasses.Techniques;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import org.example.workoutplan.PlanClasses.Exercises.Exercise;
import org.example.workoutplan.PlanClasses.WaysOfProgress.Progress;

import java.util.ArrayList;
import java.util.List;

@Entity
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public class StraightSet extends Technique{

    public static final String typeName = "Straight set";

    public StraightSet() {
        super.name = typeName;
        super.description = "Sets performed with equal rest in between.";
    }


    public int getRest() {
        return rest;
    }

    public void setRest(int rest) {
        this.rest = rest;
    }

    /** Rest between sets in seconds.*/
    private int rest = 60;

    public Exercise getExercise() {
        return exercise;
    }

    @ManyToOne
    private Exercise exercise;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderColumn(name = "setOrder")
    @JoinColumn(name = "straight_set_id")
    private final List<WorkingSet> workingSets = new ArrayList<>(3);

    public List<WorkingSet> getWorkingSets() {
        return workingSets;
    }

    /**
     * @param rest Rest between sets
     * @param exercise Exercise
     * @param workingsets Number of mock workingsets to initialize this with.
     */
    public StraightSet(int rest, Exercise exercise, int workingsets) {
        this();
        this.rest = rest;
        this.exercise = exercise;
        for (int i = 0; i < workingsets; i++) {
            this.workingSets.add(new WorkingSet(12,0,new Progress(1, Progress.ProgressUnit.KILOS)));
        }
    }

    @JsonCreator
    public StraightSet(@JsonProperty("rest") int rest, @JsonProperty("exercise") Exercise exercise, @JsonProperty("workingSets") List<WorkingSet> workingSets){
        this();
        this.exercise = exercise;
        this.rest = rest;
        this.workingSets.addAll(workingSets);
    }
}
