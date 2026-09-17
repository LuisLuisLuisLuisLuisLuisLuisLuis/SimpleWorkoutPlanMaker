package org.example.workoutplan;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.logging.Level;
import java.util.logging.Logger;

@SpringBootApplication
public class WorkoutPlanApplication {

    public static void main(String[] args) {
        Logger logger = Logger.getLogger("");
        logger.setLevel(Level.CONFIG);
        SpringApplication.run(WorkoutPlanApplication.class, args);
    }

}
