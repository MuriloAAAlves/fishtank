package com.simulation.fishtank.dto;

import com.simulation.fishtank.model.Fish;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Builder
@Getter
@Setter
public class FishRequest {
    private Species species;

    private String gender;

    private String name;

    public enum Species {
        PIRANHA,
        SUNFISH,
        CLOCKWORK_FISH
    }

    public Fish.Gender getGenderEnum() {
        return Fish.Gender.fromString(this.gender);
    }
}