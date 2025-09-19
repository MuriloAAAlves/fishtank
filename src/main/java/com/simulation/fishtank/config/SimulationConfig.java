package com.simulation.fishtank.config;

import com.simulation.fishtank.service.FishtankService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SimulationConfig {

    @Bean
    public CommandLineRunner initiateSimulation(FishtankService fishtankService) {
        return args -> {
            System.out.println("####################################");
            System.out.println("# Simulação do Aquário Iniciada! #");
            System.out.println("####################################");
            fishtankService.initiateSimulation();
        };
    }
}