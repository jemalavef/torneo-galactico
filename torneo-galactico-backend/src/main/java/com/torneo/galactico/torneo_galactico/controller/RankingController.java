package com.torneo.galactico.torneo_galactico.controller;

import com.torneo.galactico.torneo_galactico.model.Species;
import com.torneo.galactico.torneo_galactico.service.RankingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ranking")
@CrossOrigin(origins = "*")
public class RankingController {
    private final RankingService rankingService;

    public RankingController(RankingService rankingService){
        this.rankingService = rankingService;
    }

    @GetMapping
    public List<Species> ranking(){
        return rankingService.getRanking();
    }
}
