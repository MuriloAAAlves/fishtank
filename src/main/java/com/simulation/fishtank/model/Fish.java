package com.simulation.fishtank.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.Objects;
import java.util.Random;

@Getter
@Setter
public abstract class Fish {
    private Integer food = 99;
    private FoodType foodType;
    private double swimDepth;
    private int minTemp = 0;
    private String species;
    private Gender gender;
    private String name;

    public Fish(String name, String species, Gender gender, int minTemperature, double swimDepth, FoodType foodType) {
        this.name = name;
        this.species = species;
        this.gender = gender;
        this.minTemp = minTemperature;
        this.swimDepth = swimDepth;
        this.foodType = foodType;
    }

    public enum Gender {
        MALE, FEMALE, NONE;

        public static Gender fromString(String value) {
            if (value == null) return null;
            try {
                return Gender.valueOf(value.toUpperCase());
            } catch (IllegalArgumentException e) {
                return null;
            }
        }

    }

    public enum FoodType {
        FISH, FOOD, NONE;

        public static FoodType fromString(String value){
            if(value == null) return null;
            try {
                return FoodType.valueOf(value.toUpperCase());
            } catch (IllegalArgumentException e) {
                return null;
            }
        }
    }

    public abstract boolean canReproduceWith(Fish other);

    public abstract Fish reproduce(Fish partner) throws IllegalArgumentException;

    @Override
    public String toString(){
        return "Nome: " + this.getName() + "Genero: " + this.getGender();
    }

    public void hunger(){
        this.setFood(this.getFood() - 3);
    }

    public boolean willEatFood(){
        Random random = new Random();
        return random.nextInt(100) < 100 - this.getFood() ;
    }
}
