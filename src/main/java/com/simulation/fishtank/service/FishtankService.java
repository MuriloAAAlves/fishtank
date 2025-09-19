package com.simulation.fishtank.service;

import com.simulation.fishtank.dto.FishRequest;
import com.simulation.fishtank.model.Fish;
import com.simulation.fishtank.model.Tank;
import com.simulation.fishtank.model.fishTypes.Clockwork;
import com.simulation.fishtank.model.fishTypes.Pirana;
import com.simulation.fishtank.model.fishTypes.Sunfish;
import jakarta.annotation.PreDestroy;
import lombok.Getter;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

@Service
public class FishtankService {
    @Getter
    private final Tank fishtank = new Tank();
    private final ScheduledExecutorService executorService = Executors.newSingleThreadScheduledExecutor();

    public void initiateSimulation() {
        autoPopulate();
        executorService.scheduleAtFixedRate(() -> {
            fishtank.simulateTank();
            System.out.println("\n--- Status do Aquario ---");
            System.out.println("Peixes: " + fishtank.getFishes().size());
            System.out.println("Nivel de racao: " + fishtank.getFishFood());
            System.out.println("Temperatura: " + fishtank.getTemperature() + " Celcius");
            System.out.println("-------------------------\n");
        }, 0, 5, TimeUnit.SECONDS);
    }

    @PreDestroy
    public void endSimulation() {
        System.out.println("Parando a simulacao do aquario...");
        executorService.shutdown();
    }

    public void addFish(FishRequest request){
        Fish fish = createFishFromRequest(request);
        fishtank.addFish(fish);
    }

    private Fish createFishFromRequest(FishRequest request) {
        return switch(request.getSpecies()) {
            case PIRANHA -> Pirana.builder(request.getName(), request.getGenderEnum()).build();
            case SUNFISH -> Sunfish.builder(request.getName(), request.getGenderEnum()).build();
            case CLOCKWORK_FISH -> Clockwork.builder(request.getName()).build();
        };
    }

    public void getStatus(){
        System.out.println("\n-------");
        for(Fish fish : fishtank.getFishes()){
            String foodLevel;
            if(Objects.equals(fish.getSpecies(), "CLOCKWORK")){
                foodLevel = "Null";
            } else {
                foodLevel = fish.getFood().toString();
            }

            System.out.printf("Nome: %s\nGenero: %s\nEspecie: %s\nNivel de comida: %s\n-------\n",
                    fish.getName(), fish.getGender(), fish.getSpecies(), foodLevel);
        }
    }

    public void addFood(){
        fishtank.addFood();
    }

    public void autoPopulate() {
        // Sunfish
//        this.addFish(FishRequest.builder()
//                .name("Soraka")
//                .species(FishRequest.Species.SUNFISH)
//                .gender("FEMALE")
//                .build());
//
//        this.addFish(FishRequest.builder()
//                .name("Janna")
//                .species(FishRequest.Species.SUNFISH)
//                .gender("FEMALE")
//                .build());
//
//        this.addFish(FishRequest.builder()
//                .name("Yasuo")
//                .species(FishRequest.Species.SUNFISH)
//                .gender("MALE")
//                .build());
//
//        this.addFish(FishRequest.builder()
//                .name("Thresh")
//                .species(FishRequest.Species.SUNFISH)
//                .gender("MALE")
//                .build());

        // Piranhas
        this.addFish(FishRequest.builder()
                .name("Pyke")
                .species(FishRequest.Species.PIRANHA)
                .gender("MALE")
                .build());

        this.addFish(FishRequest.builder()
                .name("Nami")
                .species(FishRequest.Species.PIRANHA)
                .gender("FEMALE")
                .build());

        // Clockwork
        this.addFish(FishRequest.builder()
                .name("Blitzcrank")
                .species(FishRequest.Species.CLOCKWORK_FISH)
                .gender("NONE") // Clockwork não tem sexo
                .build());
    }


}