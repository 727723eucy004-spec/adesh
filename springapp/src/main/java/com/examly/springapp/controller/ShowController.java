package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.Show;
import com.examly.springapp.service.ShowService;
import java.util.List;

@RestController
@RequestMapping("/api/shows")
public class ShowController {

    @Autowired
    private ShowService showService;

    @GetMapping
    public ResponseEntity<String> root() {
        return ResponseEntity.ok("Show API is running");
    }

    @PostMapping("/addShow")
    public ResponseEntity<Show> addShow(@RequestBody Show show) {
        Show savedShow = showService.saveShow(show);
        return ResponseEntity.ok(savedShow);
    }

    @GetMapping("/allShows")
    public ResponseEntity<List<Show>> getAllShows() {
        List<Show> shows = showService.getAllShows();
        return ResponseEntity.ok(shows);
    }

    @GetMapping("/byGenre")
    public ResponseEntity<List<Show>> getShowsByGenre(@RequestParam String genre) {
        List<Show> shows = showService.getShowsByGenre(genre);
        return ResponseEntity.ok(shows);
    }

    @GetMapping("/sortedByRating")
    public ResponseEntity<List<Show>> getShowsSortedByRating() {
        List<Show> shows = showService.getShowsSortedByRating();
        return ResponseEntity.ok(shows);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteShow(@PathVariable Long id) {
        showService.deleteShow(id);
        return ResponseEntity.ok().build();
    }
}
