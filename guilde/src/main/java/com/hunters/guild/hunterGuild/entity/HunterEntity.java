package com.hunters.guild.hunterGuild.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class HunterEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToMany(mappedBy = "hunter") // "mappedBy" dit : "Va voir le champ 'hunter' dans l'autre classe"
    private List<QuestEntity> quests;

    private String name;

    private int rank;

    private int experience;

    private String status;

    private String hunterClass;

    private Integer mana;

    private Integer strength;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRank() {
        return rank;
    }

    public void setRank(int rank) {
        this.rank = rank;
    }

    public int getExperience() {
        return experience;
    }

    public void setExperience(int experience) {
        this.experience = experience;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getHunterClass() {
        return hunterClass;
    }

    public void setHunterClass(String hunterClass) {
        this.hunterClass = hunterClass;
    }

    public Integer getMana() {
        return mana;
    }

    public void setMana(Integer mana) {
        this.mana = mana;
    }

    public Integer getStrength() {
        return strength;
    }

    public void setStrength(Integer strength) {
        this.strength = strength;
    }

    public List<QuestEntity> getQuests() {
        return quests;
    }
}
