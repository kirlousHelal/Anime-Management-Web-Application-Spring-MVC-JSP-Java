package org.example.web.controllers;

import lombok.Getter;
import lombok.Setter;
import org.example.web.entity.Anime;
import org.example.web.service.DataService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Controller
public class AddAnimeController {

    @Getter
    @Setter
    private DataService dataService;

    public AddAnimeController(DataService dataService) {
        this.dataService = dataService;
    }

    @GetMapping("/add_anime")
    public String showAddAnimePage(Model model) {
        model.addAttribute("anime", new Anime());
        return "add_anime";
    }

    @PostMapping("/add")
    public String addAnime(@Validated @ModelAttribute("anime") Anime anime,
                           BindingResult bindingResult,
                           @RequestParam(value = "image", required = false) MultipartFile image
    ) throws IOException {

        System.out.println("Name: " + anime.getName());
        System.out.println("Episodes: " + anime.getEpisode());

        if (bindingResult.hasErrors()) {
            return "add_anime";
        }

        if (image != null && !image.isEmpty()) {
            String imgUrl = uploadImage(image);
            anime.setImageUrl(imgUrl);
        }

        anime.setId(dataService.getList().getLast().getId() + 1);
        dataService.addAnimeToList(anime);
        return "redirect:/anime_list";
    }

    private String uploadImage(MultipartFile image) throws IOException {

        Path uploadDir = Paths.get("uploads")
                .toAbsolutePath()
                .normalize();

        Files.createDirectories(uploadDir);

        String originalFilename = Paths.get(image.getOriginalFilename())
                .getFileName()
                .toString();

        String filename = UUID.randomUUID() + "_" + originalFilename;

        Path targetPath = uploadDir.resolve(filename);

        image.transferTo(targetPath);

        return "/uploads/" + filename;
    }
}
