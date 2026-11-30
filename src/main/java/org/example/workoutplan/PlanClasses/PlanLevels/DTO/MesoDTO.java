package org.example.workoutplan.PlanClasses.PlanLevels.DTO;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.example.workoutplan.PlanClasses.PlanLevels.Microcycle;

import java.util.ArrayList;
import java.util.List;

public class MesoDTO {
    private final Long id;
    private final String name;
    private final String description;
    private final List<Microcycle> microcycles = new ArrayList<>(4);

    public String getDescription() {
        return description;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<Microcycle> getMicrocycles() {
        return microcycles;
    }

    @JsonCreator
    public MesoDTO(@JsonProperty("id") Long id, @JsonProperty("name") String name, @JsonProperty("description") String description, @JsonProperty("microcycles") List<Microcycle> microcycles) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.microcycles.addAll(microcycles);
    }
}
