package org.example.web.controllers;

import lombok.Getter;
import org.example.web.entity.Anime;
import org.example.web.service.DataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class AnimeDetailsController {

    @Getter
    private final DataService dataService;

    @Autowired
    public AnimeDetailsController(DataService dataService) {
        this.dataService = dataService;
    }

    @GetMapping("/animes/{id}")
    public String getAnimeById(@PathVariable("id") int id, Model model) {
//        Anime result = animeList.getAnimeList().get(id);
//
//        if (result == null) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Anime Not Found");

        Anime result = dataService.getAnimeById(id);

        model.addAttribute("anime", result);
        return "anime_details";
    }

//    @ResponseStatus(HttpStatus.NOT_FOUND)
//    @ExceptionHandler(ResponseStatusException.class)
//    public String notFound(ResponseStatusException ex, Model model) {
//        model.addAttribute("error", ex.getReason());
//        return "anime_error_notfound";
//    }

}
