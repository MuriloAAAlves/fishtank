package com.simulation.fishtank.model.fishTypes;

import com.simulation.fishtank.model.Fish;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.Objects;
import java.util.Random;


@Getter
@Setter
public class Pirana extends Fish {
    private static final int MIN_TEMPERATURE = 15;
    private Random random = new Random();

    @Builder
    public Pirana(String name, Gender gender) {
        super(name, "PIRANHA",gender, MIN_TEMPERATURE,100.0, FoodType.FISH);
    }

    public static Pirana.PiranaBuilder builder(String name, Gender gender) {
        return new Pirana.PiranaBuilder()
                .name(name)
                .gender(gender);
    }

    @Override
    public boolean canReproduceWith(Fish other) {
        if(!Objects.equals(this.getSpecies(), other.getSpecies())){
            return false;
        }
        return this.getGender() != other.getGender();
    }

    @Override
    public Fish reproduce(Fish partner) throws IllegalArgumentException {
        int fatherHalfName = this.getName().length() / 2;
        int motherHalfName = partner.getName().length() / 2;
        String firstHalf =  this.getName().substring(0, fatherHalfName);
        String secondHalf = partner.getName().substring(0, motherHalfName);
        String newName = firstHalf.concat(secondHalf);
        if(random.nextInt(2) == 1){
            return new Pirana(newName, Gender.MALE);
        }
        return new Pirana(newName, Gender.FEMALE);
    }

    @Override
    public String toString(){
        return "Nome: " + this.getName() + "Genero: " + this.getGender() + " - " + this.getSwimDepth();
    }

    @Override
    public void hunger(){
        this.setFood(this.getFood() - 1);
    }
}
