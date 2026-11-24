package org.example.workoutplan.PlanClasses.PlanLevels;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import jakarta.persistence.*;
import org.example.workoutplan.PlanClasses.Techniques.Technique;

import java.util.ArrayList;
import java.util.List;

@Entity
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public class TrainingDay {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    protected TrainingDay() {}

    public TrainingDay(String name) {this.name = name;}

    @JsonCreator
    public TrainingDay(@JsonProperty("name") String name, @JsonProperty("work") List<Technique> work) {
        this.name = name;
        this.work.addAll(work);
    }

    private String name = "";

    public List<Technique> getWork() {
        return work;
    }

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderColumn(name = "techniqueOrder")
    private final List<Technique> work = new ArrayList<>(5);

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
