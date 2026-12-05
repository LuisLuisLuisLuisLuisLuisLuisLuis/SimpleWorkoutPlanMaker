package org.example.workoutplan;

import org.example.workoutplan.DB.Services.ExerciseRepoService;
import org.example.workoutplan.DB.Services.MesoRepoService;
import org.example.workoutplan.DB.Services.MuscleRepoService;
import org.example.workoutplan.PlanClasses.Exercises.Exercise;
import org.example.workoutplan.PlanClasses.Exercises.Exercises;
import org.example.workoutplan.PlanClasses.Muscles.Muscle;
import org.example.workoutplan.PlanClasses.Muscles.Muscles;
import org.example.workoutplan.PlanClasses.PlanLevels.Mesocycle;
import org.example.workoutplan.PlanClasses.PlanLevels.Microcycle;
import org.example.workoutplan.PlanClasses.PlanLevels.TrainingUnit;
import org.example.workoutplan.PlanClasses.Techniques.MayoSet;
import org.example.workoutplan.PlanClasses.Techniques.StraightSet;
import org.example.workoutplan.PlanClasses.Techniques.SuperSet;
import org.example.workoutplan.PlanClasses.Techniques.WorkingSet;
import org.example.workoutplan.PlanClasses.WaysOfProgress.Progress;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Nullable;
import java.util.*;
import java.util.logging.Level;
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

    private final MesoRepoService mesoRepoService;
    private final ExerciseRepoService exerciseRepoService;
    private final MuscleRepoService muscleRepoService;


    @GetMapping("/api/hello")
    public String hello() {
        return "Hello there";
    }


    @GetMapping("/api/plans/{mesoID}")
    public ResponseEntity<String> getMeso(@PathVariable String mesoID) {
        return getPlan(mesoID, null, null, null);
    }

    @GetMapping("/api/plans/{mesoID}/{microN}")
    public ResponseEntity<String> getMicro(@PathVariable String mesoID, @PathVariable String microN) {
        return getPlan(mesoID, microN, null, null);
    }

    @GetMapping("/api/plans/{mesoID}/{microN}/{unitN}")
    public ResponseEntity<String> getUnit(@PathVariable String mesoID, @PathVariable String microN, @PathVariable String unitN) {
        return getPlan(mesoID, microN, unitN, null);
    }

    /**
     * Return a mesocycle/microcycle/training unit/day from a mesocycle as JSON. JSON formatting is handled by {@link APICommunication}.
     * @param mesoID ID of mesocycle
     * @param microN nth microcycle in the mesocycle
     * @param unitN nth training unit in the microcycle
     * @param dayN nth day in the training unit
     * @return result as JSON String
     */
    @GetMapping("/api/plans/{mesoID}/{microN}/{unitN}/{dayN}")
    public ResponseEntity<String> getPlan(@PathVariable String mesoID, @PathVariable @Nullable String microN, @PathVariable @Nullable String unitN, @PathVariable @Nullable String dayN) {
        try {
            Long id = Long.parseLong(mesoID);
            Optional<Mesocycle> mesocycleOptional = mesoRepoService.findByID(id);
            logger.log(Level.INFO, id + "=" + mesocycleOptional.isPresent());
            if (mesocycleOptional.isEmpty()) return APICommunication.makeAPIErrorResponse("There is no mesocycle with ID=" + id, 404);
            if (microN == null) return APICommunication.makeAPIResponse(mesocycleOptional.get());

            Mesocycle mesocycle = mesocycleOptional.get();

            Integer microInt = makeIntOrElseNull(microN);
            if (microInt == null) return APICommunication.makeAPIErrorResponse("Error: microcycles must be identified by their number in the mesocycle. Given: " + microN, 400);
            if (microInt > mesocycle.getMicrocycles().size()) return APICommunication.makeAPIErrorResponse("Microcycle index out of bounds (" + mesocycle.getMicrocycles().size() + " microcycles). Given: " + microInt, 404);
            Microcycle microcycle = mesocycle.getMicrocycles().get(microInt -1);
            if (unitN == null) return APICommunication.makeAPIResponse(microcycle);


            Integer trainingUnitInt = makeIntOrElseNull(unitN);
            if (trainingUnitInt == null) return APICommunication.makeAPIErrorResponse("Training unit index must be an integer, given: " + unitN, 400);
            if (trainingUnitInt > microcycle.getTrainingUnits().size()) return APICommunication.makeAPIErrorResponse("Training unit index is out of bounds (" + microcycle.getTrainingUnits().size() + " training units). Given: " + trainingUnitInt, 404);
            TrainingUnit trainingUnit = microcycle.getTrainingUnits().get(trainingUnitInt - 1);
            if (dayN == null) return APICommunication.makeAPIResponse(trainingUnit);


            Integer dayInt = makeIntOrElseNull(dayN);
            if (dayInt == null) return APICommunication.makeAPIErrorResponse("Day index must be an integer, given: " + dayN, 400);
            if (dayInt > trainingUnit.getNTrainingDays()) return APICommunication.makeAPIErrorResponse("Day index out of bounds (" + trainingUnit.getNTrainingDays() + " days). Given: " + dayInt, 404);
            return APICommunication.makeAPIResponse(trainingUnit.getTrainingDay(dayInt - 1));
        }
        catch (NumberFormatException numberFormatException) {return APICommunication.makeAPIErrorResponse("Error: mesocycles must be identified by ID (number). Given: " + mesoID, numberFormatException, 400);}
    }

    @GetMapping("/api/exercises/{name}")
    public ResponseEntity<String> getExercise(@PathVariable String name) {
        if (Objects.equals(name, "list")) {
            return APICommunication.makeAPIResponse(exerciseRepoService.findAll());
        } else if (name.equals("push") || name.equals("pull") || name.equals("corrective") || name.equals("legs") || name.equals("abs")) {
            List<Exercise> toFind = switch (name) {
                case "pull" -> Exercises.pull;
                case "corrective" -> Exercises.corrective;
                case "legs" -> Exercises.legs;
                case "abs" -> Exercises.abs;
                default -> Exercises.push;
            };
            List<Exercise> exercises = new ArrayList<>(toFind);
            for (String e_name : toFind.stream().map(Exercise::name).toList()) {
                Optional<Exercise> exerciseOptional = exerciseRepoService.findByName(e_name);
                exerciseOptional.ifPresent(exercises::add);
            }
            return APICommunication.makeAPIResponse(exercises);
        } else {
            Exercise exercise = exerciseRepoService.findByName(name).orElse(null);
            if (exercise != null) return APICommunication.makeAPIResponse(exercise);
            else {
                return APICommunication.makeAPIErrorResponse("No exercise with name '" + name + "' exists. Try a different name or one of list,push,pull,legs,corrective,abs.", 404);
            }
        }
    }


    @GetMapping("/api/technique/{technique}")
    public ResponseEntity<String> getTechnique(@PathVariable String technique) {
        return switch (technique) {
            case "Straightset" -> APICommunication.makeAPIResponse(new StraightSet());
            case "Mayoset" -> APICommunication.makeAPIResponse(new MayoSet());
            case "Superset" -> APICommunication.makeAPIResponse(new SuperSet());
            case "Workingset" -> APICommunication.makeAPIResponse(new WorkingSet());
            case "list" -> APICommunication.makeAPIResponse(List.of(getTechnique("Straightset"), getTechnique("Mayoset"), getTechnique("Superset")));
            default -> APICommunication.makeAPIErrorResponse("There is no technique called '" + technique + "'. Try one of Straightset, Mayoset, Superset or Workingset.", 404);
        };
    }

    @GetMapping("/api/progress/{progress}")
    public ResponseEntity<String> getProgress(@PathVariable String progress) {
        return switch (progress) {
            case "KILOS" -> APICommunication.makeAPIResponse(new Progress(1, Progress.ProgressUnit.KILOS));
            case "REPS" -> APICommunication.makeAPIResponse(new Progress(1, Progress.ProgressUnit.REPS));
            case "SECONDS" -> APICommunication.makeAPIResponse(new Progress(1, Progress.ProgressUnit.SECONDS));
            default -> APICommunication.makeAPIErrorResponse("There is no progress called '" + progress + "'. Try one of KILOS, REPS, SECONDS.", 404);
        };
    }

    @GetMapping("/api/add_mock_plan")
    public void addMockPlan() {
        logger.log(Level.INFO, "ADDING MOCK PLAN");
        mesoRepoService.save(MockPlans.makeMockPlan(exerciseRepoService));
    }

    @GetMapping("/api/add_ppls")
    public void addPPLS() {
        logger.log(Level.INFO, "ADDING PPL");
        mesoRepoService.save(MockPlans.ppls(exerciseRepoService));
    }

    @GetMapping("/api/del_plan_name/{name}")
    public void delPlanName(@PathVariable String name) {
        Optional<Mesocycle> mesocycle = mesoRepoService.findByName(name);
        if (mesocycle.isPresent()) {
            logger.log(Level.INFO, "Deleting mesocycle " + mesocycle.get().getName());
            mesoRepoService.delete(mesocycle.get());
        }
    }

    @GetMapping("/api/del_plan_id/{id}")
    public void delPlanID(@PathVariable String id) {
        Optional<Mesocycle> mesocycle = mesoRepoService.findByID(Long.valueOf(id));
        logger.log(Level.INFO, "meso with id=" + id + (mesocycle.isPresent() ? " exists" : " does not exist"));
        if (mesocycle.isPresent()) {
            logger.log(Level.INFO, "Deleting mesocycle " + mesocycle.get().getName());
            mesoRepoService.delete(mesocycle.get());
        }
    }

    @GetMapping("/api/listplans")
    public ResponseEntity<String> listPlanNames() {
        return APICommunication.makeAPIResponse(mesoRepoService.findAll().stream().map((mesocycle -> Map.of("name", mesocycle.getName(), "id", mesocycle.getId()))).toList());
    }

    @PutMapping("/api/savemeso")
    public void updateMeso(@RequestBody Mesocycle mesocycle) {
        logger.log(Level.INFO, "Saving meso: " + APICommunication.makeAPIResponse(mesocycle));
        mesoRepoService.save(mesocycle);
    }

    @GetMapping("/api/putMusclesAndExes")
    public void saveExes() {
        for (Muscle muscle : Muscles.allMuscles) {
            if (muscleRepoService.findByName(muscle.name()).isPresent()) continue;
            muscleRepoService.save(muscle);
        }
        for (List<Exercise> list : new List[]{Exercises.pull, Exercises.push, Exercises.corrective, Exercises.abs, Exercises.legs}) {
            for (Exercise exercise : list) {
                if (exerciseRepoService.findByName(exercise.name()).isPresent()) continue;
                exerciseRepoService.save(exercise);
            }
        }
    }

    @Autowired
    public Controller(ExerciseRepoService exerciseRepoService, MesoRepoService mesoRepoService, MuscleRepoService muscleRepoService) {
        this.exerciseRepoService = exerciseRepoService;
        this.mesoRepoService = mesoRepoService;
        this.muscleRepoService = muscleRepoService;
    }

}
