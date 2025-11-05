package com.torneo.galactico.torneo_galactico.service;

import  com.torneo.galactico.torneo_galactico.model.Species;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
@Service
public class RankingService {
    private final SpeciesService speciesService;

    public RankingService(SpeciesService speciesService){
        this.speciesService = speciesService;
    }

    public List<Species> getRanking(){
        return speciesService.list().stream().sorted(Comparator.comparing(Species::getVictories).reversed()).toList();
    }
}
