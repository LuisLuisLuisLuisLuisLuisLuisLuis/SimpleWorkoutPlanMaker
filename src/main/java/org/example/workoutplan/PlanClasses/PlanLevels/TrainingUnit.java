package org.example.workoutplan.PlanClasses.PlanLevels;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
/**
 * Corresponds to a week or unit of a split.
 * Contains multiple training days.
 */
public class TrainingUnit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonIgnore
    private Long id;

    protected TrainingUnit() {}

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    private final List<TrainingDay> trainingDays = new ArrayList<>(4);

    private String name = "";

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public List<TrainingDay> getTrainingDays() {
        return trainingDays;
    }

    public TrainingUnit(String name) {
        this.name = name;
    }


}
