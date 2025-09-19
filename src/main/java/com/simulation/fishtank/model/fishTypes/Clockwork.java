package com.simulation.fishtank.model.fishTypes;

import com.simulation.fishtank.model.Fish;
import lombok.Builder;

public class Clockwork extends Fish {
    @Builder
    public Clockwork(String name) {
        super(name, "CLOCKWORK",Gender.NONE, -100,100.0, FoodType.NONE);
    }

    public static Clockwork.ClockworkBuilder builder(String name) {
        return new Clockwork.ClockworkBuilder()
                .name(name);
    }

    @Override
    public boolean canReproduceWith(Fish other) {
        return false;
    }

    @Override
    public Fish reproduce(Fish partner) throws IllegalArgumentException {
        return null;
    }

    @Override
    public Integer getFood() {
        return null;
    }

    @Override
    public void hunger() {}

    @Override
    public boolean willEatFood() {
        return false;
    }
}
