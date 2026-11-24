package org.example.workoutplan.PlanClasses.Techniques;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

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
    public String getDescription() {return description;};
}
