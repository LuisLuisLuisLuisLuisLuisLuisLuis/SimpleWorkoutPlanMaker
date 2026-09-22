package org.example.workoutplan.DB.Services;

import org.example.workoutplan.DB.Repositories.MesocycleRepository;
import org.example.workoutplan.PlanClasses.PlanLevels.Mesocycle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class MesoRepoService {


    public Optional<Mesocycle> findByID(Long ID) {
        return mesocycleRepository.findById(ID);
    }

    private final MesocycleRepository mesocycleRepository;

    @Autowired
    public MesoRepoService(MesocycleRepository mesocycleRepository) {
        this.mesocycleRepository = mesocycleRepository;
    }
}
