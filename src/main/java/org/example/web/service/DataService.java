package org.example.web.service;

import lombok.Getter;
import lombok.Setter;
import org.example.web.entity.Anime;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
public class DataService {

    @Getter
    @Setter
    private List<Anime> list = new ArrayList<>();

    public DataService() {
        list.add(new Anime(1, "naurto", 750, "/images/naurto_image.jpg"));
        list.add(new Anime(2, "hunterXhunter", 60,"/images/hxh_image.jpg"));
        list.add(new Anime(3, "SoloLeveling", 30,"/images/solo_leveling_image.jpg"));
    }
    public Anime getAnimeById(int id) {
        return list.stream()
                .filter(a -> a.getId() == id)
                .findFirst()
                .orElseThrow(
                        () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Anime Not Found")
                );
    }

    public void addAnimeToList(Anime anime) {
        list.add(anime);
    }
}
