package org.example.web.entity;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Anime {

    private int id;
    @NotBlank(message = "Please Enter The Name Of The Anime")
    private String name;
    @Min(value = 1, message = "Please The Minimum number of Episode is 1")
    private int episode;
    private String imageUrl;

    public Anime() {
    }

    public Anime(int id, String name, int episode, String imageUrl) {
        this.id = id;
        this.name = name;
        this.episode = episode;
        this.imageUrl = imageUrl;
    }

    public Anime(int id, String name, int episode) {
        this.id = id;
        this.name = name;
        this.episode = episode;
        this.imageUrl = null;
    }

    public Anime(String name, int episode, String imageUrl) {
        this.name = name;
        this.episode = episode;
        this.imageUrl = imageUrl;
    }

}
