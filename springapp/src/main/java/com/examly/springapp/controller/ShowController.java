package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.Show;
import com.examly.springapp.service.ShowService;
import java.util.List;

@RestController
@RequestMapping("/api/shows")
public class ShowController {

    @Autowired
    private ShowService showService;

    @PostMapping("/addShow")
    public Show addShow(@RequestBody Show show) {
        return showService.saveShow(show);
    }

    @GetMapping("/allShows")
    public List<Show> getAllShows() {
        return showService.getAllShows();
    }

    @GetMapping("/byGenre")
    public List<Show> getShowsByGenre(@RequestParam String genre) {
        return showService.getShowsByGenre(genre);
    }

    @GetMapping("/sortedByRating")
    public List<Show> getShowsSortedByRating() {
        return showService.getShowsSortedByRating();
    }

    @DeleteMapping("/{id}")
    public void deleteShow(@PathVariable Long id) {
        showService.deleteShow(id);
    }
}
