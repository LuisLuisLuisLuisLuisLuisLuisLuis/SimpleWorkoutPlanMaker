package org.example.workoutplan.PlanClasses.Techniques;

import com.fasterxml.jackson.annotation.*;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import jakarta.persistence.*;
import org.example.workoutplan.PlanClasses.PlanLevels.TrainingDay;

@Entity
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "name"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = StraightSet.class, name = StraightSet.typeName),
        @JsonSubTypes.Type(value = MayoSet.class, name =  MayoSet.typeName),
        @JsonSubTypes.Type(value = SuperSet.class, name = SuperSet.typeName)
})
public abstract class Technique {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    protected String name = "";
    protected String description = "";

    protected Technique() {}

    public String getName() {return name;};
    public String getDescription() {return description;}
}
