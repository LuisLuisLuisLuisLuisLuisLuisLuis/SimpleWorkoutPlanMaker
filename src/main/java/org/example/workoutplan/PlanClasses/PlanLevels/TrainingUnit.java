package org.example.workoutplan.PlanClasses.PlanLevels;

import com.fasterxml.jackson.annotation.*;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
/**
 * Corresponds to a unit (like week) of a split.
 * Contains multiple training days.
 */
public class TrainingUnit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    protected TrainingUnit() {}

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)//, mappedBy = "trainingUnit")
    @OrderColumn(name = "dayOrder")
    @JoinColumn(name = "training_unit_id")
    private final List<TrainingDay> trainingDays = new ArrayList<>(4);

    private String name = "";

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void addTrainingDay(TrainingDay trainingDay) {
        this.trainingDays.add(trainingDay);
    }

    public TrainingDay getTrainingDay(int n) {return this.trainingDays.get(n);}

    public int getNTrainingDays() {return this.trainingDays.size();}

    public TrainingUnit(String name) {
        this.name = name;
    }

    @JsonCreator
    public TrainingUnit(@JsonProperty("name") String name, @JsonProperty("trainingDays") List<TrainingDay> trainingDays) {
        this.name = name;
        this.trainingDays.addAll(trainingDays);
    }


}
