package com.torneo.galactico.torneo_galactico.service;
import com.torneo.galactico.torneo_galactico.model.Species;
import com.torneo.galactico.torneo_galactico.repository.SpeciesRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class SpeciesService {
    private final SpeciesRepository repo;
    public SpeciesService(SpeciesRepository repo){
        this.repo = repo;
    }
    public Species register(Species e){
        return repo.save(e);
    }
    public List<Species> list(){
        return repo.findAll();
    }
    public Species get(Long id){
        return repo.findById(id).orElseThrow(()-> new RuntimeException("Especie no encontrada"));
    }
    public Species save(Species e){
        return repo.save(e);
    }
}
