package com.simulation.fishtank.model.fishTypes;

import com.simulation.fishtank.model.Fish;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.Objects;
import java.util.Random;

@Setter
@Getter
public class Sunfish extends Fish {
    private Random random = new Random();

    @Builder
    public Sunfish(String name, Gender gender) {
        super(name, "SUNFISH", gender, 0, 100.0, FoodType.FOOD);
    }

    public static Sunfish.SunfishBuilder builder(String name, Gender gender) {
        return new Sunfish.SunfishBuilder()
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
            return new Sunfish(newName, Gender.MALE);
        }
        return new Sunfish(newName, Gender.FEMALE);
    }
}
