package com.hunters.guild.hunterGuild.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Hunter de type Mage")
public class Mage extends Hunter {

    private int mana;

    public Mage(String name, int rank, int experience, int mana) {
        super(name, rank, experience);
        this.mana = mana;
    }

    @Override
    public String attack() {
        String attackResult;
        if(mana > 0) {
            mana--;
            attackResult = "Fireball, mana restante " + mana;
        }else{
            attackResult = "Mage a court de mana, repos ce tour ci";
            mana = mana + 10;
        }
        return attackResult;
    }

    public int getMana() {
        return mana;
    }

    @Override
    public String toString() {
        return "{" + super.toString() +
                ", mana=" + mana
                + "}\n";
    }
}
