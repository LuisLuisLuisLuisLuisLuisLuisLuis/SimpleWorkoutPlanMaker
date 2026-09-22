package org.example.workoutplan;

import com.fasterxml.jackson.core.JsonProcessingException;
import org.example.workoutplan.DB.Services.ExerciseRepoService;
import org.example.workoutplan.DB.Services.MesoRepoService;
import org.example.workoutplan.PlanClasses.Exercises.Exercise;
import org.example.workoutplan.PlanClasses.PlanLevels.Mesocycle;
import org.example.workoutplan.PlanClasses.PlanLevels.Microcycle;
import org.example.workoutplan.PlanClasses.PlanLevels.TrainingUnit;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Nullable;
import java.util.Optional;
import java.util.logging.Logger;

@RestController
public class Controller {

    /**
     * @param s a String
     * @return Integer.parseInt(s) or null if it fails.
     */
    private Integer makeIntOrElseNull(String s) {
        try {return Integer.parseInt(s);}
        catch (NumberFormatException numberFormatException) {return null;}
    }

    private static final Logger logger = Logger.getLogger(Controller.class.getName());
    private static final org.slf4j.Logger log = LoggerFactory.getLogger(Controller.class);

    private final MesoRepoService mesoRepoService;
    private final ExerciseRepoService exerciseRepoService;


    @GetMapping("/api/hello")
    public String hello() {
        return "Hello there";
    }


    @GetMapping("/api/plans/{mesoID}")
    public String getMeso(@PathVariable String mesoID) {
        return getPlan(mesoID, null, null, null);
    }

    @GetMapping("/api/plans/{mesoID}/{microN}")
    public String getMicro(@PathVariable String mesoID, @PathVariable String microN) {
        return getPlan(mesoID, microN, null, null);
    }

    @GetMapping("/api/plans/{mesoID}/{microN}/{unitN}")
    public String getUnit(@PathVariable String mesoID, @PathVariable String microN, @PathVariable String unitN) {
        return getPlan(mesoID, microN, unitN, null);
    }

    /**
     * Return a mesocycle/microcycle/training unit/day from a mesocycle as JSON.
     * Puts an error message in the JSON if an error occurs according to the format specified by {@link org.example.workoutplan.ErrorMessageFormatting#makeErrorMsgJSON(String)}
     * @param mesoID ID of mesocycle
     * @param microN nth microcycle in the mesocycle
     * @param unitN nth training unit in the microcycle
     * @param dayN nth day in the training unit
     * @return result as JSON String
     */
    @GetMapping("/api/plans/{mesoID}/{microN}/{unitN}/{dayN}")
    public String getPlan(@PathVariable String mesoID, @PathVariable @Nullable String microN, @PathVariable @Nullable String unitN, @PathVariable @Nullable String dayN) {
        try {
            Long id = Long.parseLong(mesoID);
            Optional<Mesocycle> mesocycleOptional = mesoRepoService.findByID(id);
            if (mesocycleOptional.isEmpty()) return ErrorMessageFormatting.makeErrorMsgJSON("There is no mesocycle with ID=" + id);
            if (microN == null) return Util.ObjectMapper.writeValueAsString(mesocycleOptional.get());

            Mesocycle mesocycle = mesocycleOptional.get();

            Integer microInt = makeIntOrElseNull(microN);
            if (microInt == null) return ErrorMessageFormatting.makeErrorMsgJSON("Error: microcycles must be identified by their number in the mesocycle. Given: " + microN);
            if (microInt > mesocycle.getMicrocycles().size()) return ErrorMessageFormatting.makeErrorMsgJSON("Microcycle index out of bounds (" + mesocycle.getMicrocycles().size() + " microcycles). Given: " + microInt);
            Microcycle microcycle = mesocycle.getMicrocycles().get(microInt -1);
            if (unitN == null) return Util.ObjectMapper.writeValueAsString(microcycle);


            Integer trainingUnitInt = makeIntOrElseNull(unitN);
            if (trainingUnitInt == null) return ErrorMessageFormatting.makeErrorMsgJSON("Training unit index must be an integer, given: " + unitN);
            if (trainingUnitInt > microcycle.getTrainingUnits().size()) return ErrorMessageFormatting.makeErrorMsgJSON("Training unit index is out of bounds (" + microcycle.getTrainingUnits().size() + " training units). Given: " + trainingUnitInt);
            TrainingUnit trainingUnit = microcycle.getTrainingUnits().get(trainingUnitInt - 1);
            if (dayN == null) return Util.ObjectMapper.writeValueAsString(trainingUnit);

            Integer dayInt = makeIntOrElseNull(dayN);
            if (dayInt == null) return ErrorMessageFormatting.makeErrorMsgJSON("Day index must be an integer, given: " + dayN);
            if (dayInt > trainingUnit.getTrainingDays().size()) return ErrorMessageFormatting.makeErrorMsgJSON("Day index out of bounds (" + trainingUnit.getTrainingDays().size() + " days). Given: " + dayInt);
            return Util.ObjectMapper.writeValueAsString(trainingUnit.getTrainingDays().get(dayInt - 1));
        }
        catch (NumberFormatException numberFormatException) {return ErrorMessageFormatting.makeErrorMsgJSON("Error: mesocycles must be identified by ID (number). Given: " + mesoID, numberFormatException);}
        catch (JsonProcessingException jsonProcessingException) {return ErrorMessageFormatting.makeErrorMsgJSON("Error parsing data", jsonProcessingException);}

    }

    @GetMapping("/api/exercises/{name}")
    public String getExercise(String name) {
        try {return Util.ObjectMapper.writeValueAsString(exerciseRepoService.findByName(name).orElse(null));}
        catch (JsonProcessingException e) {return ErrorMessageFormatting.makeErrorMsgJSON("Error parsing data", e);}
    }

//    @GetMapping("/api/saveExes")
//    public void saveExes() {
//        for (Exercise exercise : Exercises.allExercises) {
//            dbService.getExerciseRepository().save(exercise);
//        }
//    }
//    @GetMapping("/api/saveMuscles")
//    public void saveMuscles() {
//        for (Muscle muscle : Muscles.allMuscles) dbService.getMuscleRepository().save(muscle);
//    }


    @Autowired
    public Controller(ExerciseRepoService exerciseRepoService, MesoRepoService mesoRepoService) {
        this.exerciseRepoService = exerciseRepoService;
        this.mesoRepoService = mesoRepoService;
    }

}
