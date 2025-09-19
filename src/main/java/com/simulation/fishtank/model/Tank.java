package com.simulation.fishtank.model;

import com.simulation.fishtank.dto.FishRequest;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.*;

@Data
@Getter
@Setter
public class Tank {
    private List<Fish> fishes = new ArrayList<>();
    private int temperature = 24;
    private int fishFood = 0;
    private Random random = new Random();

    public void simulateTank() {
        simulateFishes();
    }

    private void simulateFishes() {
        List<Fish> newFishes = new ArrayList<>();
        for (Fish fish : new ArrayList<>(fishes)) {
             fish.hunger();
             int chance = random.nextInt(100);
             if(fish.willEatFood()){ // Alimentação
                 if(this.getFishFood() < 10){
                     System.out.printf("%s esta com fome.\n", fish.getName());
                 } else {
                     switch(fish.getFoodType()) {
                         case FOOD -> {
                             fish.setFood(fish.getFood() + 10);
                             this.setFishFood(this.getFishFood() - 10);
                             System.out.printf("%s fez um banquete!\n", fish.getName());
                         }
                         case FISH -> {
                             Fish deadFish = findVictim(this.fishes, fish);
                             fish.setFood(100);
                             this.fishes.remove(deadFish);
                             System.out.printf(
                                     "A piranha %s comeu o peixe %s da especie %s.",
                                     fish.getName(), deadFish.getName(), deadFish.getSpecies()
                             );
                         }
                     }
                 }
             }
             if(chance == 3){ // Brincadeira
                 System.out.printf("%s está se divertindo em baixo dos galhos!\n", fish.getName());
             }
             if (fish.getFood() != null && (chance < 1 || fish.getFood() == 0)) { // Morte
                 System.out.println("Chance = " + chance);
                fishes.remove(fish);
                System.out.printf("O peixe %s da especie %s morreu!\n", fish.getName(), fish.getSpecies());
                continue;
             }
             if (chance < 5) { // Reprodução
                 if(Objects.equals(fish.getSpecies(), "CLOCKWORK")) {
                     System.out.printf("O peixe mecanico %s rangeu bruscamente.\n", fish.getName());
                     continue;
                 };
                 Optional<Fish> partner = findPartner(fish);
                 partner.ifPresent(p -> {
                     try {
                         Fish newborn = fish.reproduce(p);
                         newFishes.add(newborn);
                         System.out.printf("%s e %s geraram um novo peixe da especie %s chamado %s\n",
                                fish.getName(), partner.get().getName(), newborn.getSpecies(), newborn.getName());
                     } catch (IllegalArgumentException e) {
                         System.out.println("Reproducao falhou: " + e.getMessage());
                     }
                 });
             }
             if(fish.getMinTemp() > this.temperature){ // Checar temp para piranhas
                 fishes.removeAll(fishes.stream()
                         .filter(p ->
                                 Objects.equals(p.getSpecies(), FishRequest.Species.PIRANHA.toString()))
                         .toList());
                 System.out.println("As piranhas morreram devido a temperatura do aquário!");
             }
        }

        fishes.addAll(newFishes);
    }

    private Optional<Fish> findPartner(Fish fish) {
        boolean approval = random.nextDouble() < 0.5;
        if(!approval){
            System.out.printf("Que pena! %s foi rejeitado por um parcerio..\n", fish.getName());
            return Optional.empty();
        }
        return fishes.stream()
                .filter(potentialPartner ->
                        !potentialPartner.equals(fish) &&
                                fish.canReproduceWith(potentialPartner))
                .findFirst();
    }

    public void addFish(Fish fish){
        fishes.add(fish);
        System.out.println("Peixe adicionado!");
    }

    public void addFood(){
        this.setFishFood(this.getFishFood() + 250);
    }

    public Fish findVictim(List<Fish> fishes, Fish pirana){
        Random random = new Random();
        List<Fish> sunfishes = fishes.stream()
                .filter(p -> p.getSpecies().equals(FishRequest.Species.SUNFISH.toString()))
                .toList();

        if (!sunfishes.isEmpty()) {
            return sunfishes.get(random.nextInt(sunfishes.size()));
        }

        List<Fish> piranhas = fishes.stream()
                .filter(p -> p.getSpecies().equals(FishRequest.Species.PIRANHA.toString()))
                .filter(p -> p != pirana)
                .toList();

        if (!piranhas.isEmpty()) {
            return piranhas.get(random.nextInt(piranhas.size()));
        }

        return null;
    }
}