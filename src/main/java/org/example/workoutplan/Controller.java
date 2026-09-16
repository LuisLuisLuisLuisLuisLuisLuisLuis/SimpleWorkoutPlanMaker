package org.example.workoutplan;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

    @GetMapping("/api/hello")
    public String hello() {
        MockPlans.initialize();
        return "Hello there";
    }


}
