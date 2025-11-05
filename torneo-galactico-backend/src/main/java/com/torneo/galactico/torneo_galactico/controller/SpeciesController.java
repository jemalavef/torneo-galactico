package com.torneo.galactico.torneo_galactico.controller;

import com.torneo.galactico.torneo_galactico.model.Species;
import com.torneo.galactico.torneo_galactico.service.SpeciesService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/species")
@CrossOrigin(origins = "*")
public class SpeciesController {
    private final SpeciesService service;

    public SpeciesController(SpeciesService service){
        this.service = service;
    }

    @PostMapping
    public Species create(@RequestBody Species species){
        return service.register(species);
    }
    @GetMapping
    public List<Species> list(){
        return service.list();
    }
}
