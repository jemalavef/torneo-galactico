package com.torneo.galactico.torneo_galactico.controller;

import com.torneo.galactico.torneo_galactico.model.Combat;
import com.torneo.galactico.torneo_galactico.service.CombatService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/combat")
@CrossOrigin(origins = "*")
public class CombatController {
    private final CombatService service;

    public CombatController(CombatService service){
        this.service = service;
    }

    public static class CombatRequest {
        public Long species1;
        public Long species2;
    }
    @PostMapping("/start")
    public Combat start(@RequestBody CombatRequest request){
        return service.startCombat(request.species1, request.species2);
    }

    @GetMapping
    public List<Combat> list(){
        return service.list();
    }
}
