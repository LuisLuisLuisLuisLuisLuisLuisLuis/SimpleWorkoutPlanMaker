package org.example.workoutplan.PlanClasses.PlanLevels;

import com.fasterxml.jackson.annotation.*;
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

    public TrainingDay(String name) {
        this.name = name;
    }

    @JsonCreator
    public TrainingDay(@JsonProperty("name") String name, @JsonProperty("work") List<Technique> work) {
        this.name = name;
        work.forEach(this::addWork);
    }

    private String name = "";

    public void addWork(Technique technique) {
        this.work.add(technique);
    }

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true) //, mappedBy = "trainingDay"
    @OrderColumn(name = "techniqueOrder")
    @JoinColumn(name = "training_day_id")   //ordering mit unidirectional relationship
    private final List<Technique> work = new ArrayList<>(5);

    public List<Technique> getWork() {
        return work;
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
