package com.hunters.guild.hunterGuild.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Hunter de type Warrior")
public class Warrior extends Hunter {

    private int strength;

    public Warrior(String name, int rank, int experience, int strength) {
        super(name, rank, experience);
        this.strength = strength;
    }

    @Override
    public String attack() {
        String attackResult;
        if(strength > 0) {
            strength--;
            attackResult = "Coup de hache, force restante " + strength;
        }else{
            attackResult = "Warrior trop fatigué, repos ce tour ci";
            strength = strength + 10;
        }
        return attackResult;
    }

    public int getStrength() {
        return strength;
    }

    @Override
    public String toString() {
        return "{" + super.toString() +
                ", strength=" + strength
                + "}\n";
    }
}
