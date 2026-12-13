package com.hunters.guild.hunterGuild.domain.dto;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

import java.util.ArrayList;
import java.util.List;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME, // on utilise un champ du JSON
        property = "hunterClass" // le champ discriminant dans le JSON
)
@JsonSubTypes({ // on indique ici toutes les possibilités
        @JsonSubTypes.Type(value = Mage.class, name = "Mage"),
        @JsonSubTypes.Type(value = Warrior.class, name = "Warrior")
})
public abstract class Hunter {

    private Long id;

    @NotBlank(message = "Un chasseur doit avoir un nom !")
    private final String name;

    @Min(value = 1, message = "Un chasseur doit être au moins niveau 1")
    private int rank;

    private int experience;

    private HunterStatus status;

    private List<Quest> quests;

    public Hunter(Long id, String name, int rank, int experience){
        this.id = id;
        this.name = name;
        this.rank = rank;
        this.experience = experience;
        this.status = HunterStatus.AVAILABLE;
        this.quests = new ArrayList<>();
    }

    public Hunter(String name, int rank, int experience){
        this.name = name;
        this.rank = rank;
        this.experience = experience;
        this.status = HunterStatus.AVAILABLE;
        this.quests = new ArrayList<>();
    }

    public abstract String attack();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public int getRank() {
        return rank;
    }

    public int getExperience() {
        return experience;
    }

    public HunterStatus getStatus() {
        return status;
    }

    public void setStatus(HunterStatus status){
        this.status = status;
    }

    public void setQuests(List<Quest> quests) { this.quests = quests;}

    public List<Quest> getQuests() { return this.quests;}

    @Override
    public String toString() {
        return "name='" + name + '\'' +
                ", rank=" + rank +
                ", experience=" + experience +
                ", status=" + status;
    }
}
