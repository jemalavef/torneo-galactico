package com.torneo.galactico.torneo_galactico.service;

import com.torneo.galactico.torneo_galactico.model.Combat;
import com.torneo.galactico.torneo_galactico.model.Species;
import com.torneo.galactico.torneo_galactico.repository.CombatRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class CombatService {
    private final CombatRepository combatRepository;
    private final SpeciesService speciesService;

    public CombatService(CombatRepository combatRepository, SpeciesService speciesService){
        this.combatRepository = combatRepository;
        this.speciesService = speciesService;
    }

    public Combat startCombat(Long idE1, Long idE2){
        Species e1 = speciesService.get(idE1);
        Species e2 = speciesService.get(idE2);

        Species winner;
        if(e1.getLevelPower() > e2.getLevelPower()){
            winner = e1;
        } else if(e1.getLevelPower() < e2.getLevelPower()){
            winner = e2;
        } else {
            winner = e1.getName().compareToIgnoreCase(e2.getName()) < 0 ? e1 : e2;
        }
        winner.setVictories(winner.getVictories() + 1);
        speciesService.save(winner);

        Combat combat = new Combat();
        combat.setSpecie1(e1);
        combat.setSpecie2(e2);
        combat.setWinner(winner);
        return combatRepository.save(combat);
    }

    public List<Combat> list(){
        return combatRepository.findAll();
    }
}
