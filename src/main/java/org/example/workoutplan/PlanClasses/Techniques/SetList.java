package org.example.workoutplan.PlanClasses.Techniques;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;

@Entity
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public class SetList {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public SetList() {
    }

    @JsonCreator
    public SetList(@JsonProperty("workingSets2") List<WorkingSet> workingSets2) {
        this.workingSets2.addAll(workingSets2);
    }

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderColumn(name = "setOrder")
    @JoinColumn(name = "setlist_id")
    private final List<WorkingSet> workingSets2 = new ArrayList<>(2); //appended '2' because name clashes with field name in straighset(when this field was orignially part of SuperSet)

    public List<WorkingSet> getWorkingSets2() {
        return workingSets2;
    }
}
