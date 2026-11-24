package org.example.workoutplan.DB.Services;

import org.example.workoutplan.DB.Repositories.MesocycleRepository;
import org.example.workoutplan.PlanClasses.PlanLevels.Mesocycle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MesoRepoService {

    public void save(Mesocycle mesocycle) {
        mesocycleRepository.save(mesocycle);
    }

//    public void merge(Mesocycle mesocycle) {
//        mesocycleRepository.merge(mesocycle);
//    }

    public void delete(Mesocycle mesocycle) {
        mesocycleRepository.delete(mesocycle);
    }

    public Optional<Mesocycle> findByName(String name) {
        return mesocycleRepository.findByName(name);
    }

    public Optional<Mesocycle> findByID(Long ID) {
        return mesocycleRepository.findById(ID);
    }

    public List<Mesocycle> findAll() {
        return mesocycleRepository.findAll();
    }

    private final MesocycleRepository mesocycleRepository;

    @Autowired
    public MesoRepoService(MesocycleRepository mesocycleRepository) {
        this.mesocycleRepository = mesocycleRepository;
    }
}
