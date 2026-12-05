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
public class Mesocycle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public Long getId() {
        return id;
    }

    protected Mesocycle() {}

    public Mesocycle(String name) {
        this.name = name;
    }

    @JsonCreator
    public Mesocycle(@JsonProperty("name") String name, @JsonProperty("description") String description, @JsonProperty("microcycles") List<Microcycle> microcycles) {
        this.name = name;
        this.description = description;
        this.microcycles.addAll(microcycles);
    }

    private String name;

    @Column(length = 2000)
    private String description;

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

    @OrderColumn(name = "microOrder")
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "mesocycle_id")
    private final List<Microcycle> microcycles = new ArrayList<>(4);

    public List<Microcycle> getMicrocycles() {
        return microcycles;
    }

}
