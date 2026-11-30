package org.example.workoutplan.PlanClasses.PlanLevels;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public class Microcycle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    protected Microcycle() {}

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    private String name = "";
    private String description = "";

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderColumn(name = "unitOrder")
    @JoinColumn(name = "microcycle_id")
    private final List<TrainingUnit> trainingUnits = new ArrayList<>(3);

    public List<TrainingUnit> getTrainingUnits() {
        return trainingUnits;
    }

    public Microcycle(String name) {this.name = name;}

    @JsonCreator
    public Microcycle(@JsonProperty("name") String name, @JsonProperty("description") String description, @JsonProperty("trainingUnits") List<TrainingUnit> trainingUnits) {
        this.name = name;
        this.description = description;
        this.trainingUnits.addAll(trainingUnits);
    }
}
