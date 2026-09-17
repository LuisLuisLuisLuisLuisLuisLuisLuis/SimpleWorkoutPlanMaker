package org.example.workoutplan;

import org.example.workoutplan.DB.DBService;
import org.example.workoutplan.PlanClasses.Exercises.Exercise;
import org.example.workoutplan.PlanClasses.Exercises.Exercises;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import tools.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

@RestController
public class Controller {

    private static final Logger logger = Logger.getLogger(Controller.class.getName());
    private static final org.slf4j.Logger log = LoggerFactory.getLogger(Controller.class);

    @GetMapping("/api/hello")
    public String hello() {
        return "Hello there";
    }

    @GetMapping("/api/test")
    public String getFavEx() {
        List<Exercise> all = dbService.getExerciseRepository().findAll();
        String AD_String = Util.ObjectMapper.writeValueAsString(Exercises.AD);
        logger.log(Level.CONFIG, AD_String);
        Exercise AD_Copy = Util.ObjectMapper.convertValue(AD_String, Exercise.class);
        return AD_Copy.name() + " " + AD_Copy.description();
    }

    private final DBService dbService;

    @Autowired
    public Controller(DBService dbService) {
        this.dbService = dbService;
    }

}
