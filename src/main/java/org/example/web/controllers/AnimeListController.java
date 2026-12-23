package org.example.web.controllers;

import org.example.web.entity.Anime;
import org.example.web.service.DataService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("anime_list")
public class AnimeListController {
    DataService dataService;

    public AnimeListController(DataService dataService) {
        this.dataService = dataService;
    }

    @GetMapping
    public ModelAndView getAnimeList() {
        return new ModelAndView("anime_list", "animeList", dataService.getList());
    }

//    public void addAnimeToList(Anime anime) {
//        dataService.addAnimeToList(anime);
//    }
}
