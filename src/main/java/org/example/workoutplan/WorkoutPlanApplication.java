package org.example.workoutplan;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import javax.sql.DataSource;
import java.sql.Connection;
import java.util.logging.Logger;

@SpringBootApplication
public class WorkoutPlanApplication {

    @Bean
    CommandLineRunner testDataSource(DataSource dataSource) {
        return args -> {
            try (Connection connection = dataSource.getConnection()) {
                System.out.println("Connected to: " + connection.getMetaData().getURL());
                System.out.println("User: " + connection.getMetaData().getUserName());
            }
        };
    }

    public static void main(String[] args) {
        Logger logger = Logger.getLogger("");
        SpringApplication.run(WorkoutPlanApplication.class, args);
    }

}
