package com.simulation.fishtank.controller;

import com.simulation.fishtank.dto.FishRequest;
import com.simulation.fishtank.service.FishtankService;
import lombok.Builder;
import org.springframework.web.bind.annotation.*;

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