package com.simulation.fishtank.controller;

import com.simulation.fishtank.dto.FishRequest;
import com.simulation.fishtank.model.Fish;
import com.simulation.fishtank.model.Tank;
import com.simulation.fishtank.model.fishTypes.Clockwork;
import com.simulation.fishtank.model.fishTypes.Pirana;
import com.simulation.fishtank.model.fishTypes.Sunfish;
import com.simulation.fishtank.service.FishtankService;
import lombok.Builder;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLOutput;

@RestController
@RequestMapping("/api/fishtank")
@Builder
public class FishtankController {
    private final FishtankService fishtankService;

    @GetMapping("/status")
    public void getStatus() {
        fishtankService.getStatus();
    }

    @PostMapping("/fish")
    public void addFish(@RequestBody FishRequest request) {
        fishtankService.addFish(request);
    }

    @GetMapping("/add-food")
    public void addFood(){
        fishtankService.addFood();
    }
}