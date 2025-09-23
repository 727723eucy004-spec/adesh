package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Show;
import com.examly.springapp.repository.ShowRepository;
import java.util.List;

@Service
public class ShowService {

    @Autowired
    private ShowRepository showRepository;

    public Show saveShow(Show show) {
        return showRepository.save(show);
    }

    public List<Show> getAllShows() {
        return showRepository.findAll();
    }

    public List<Show> getShowsByGenre(String genre) {
        return showRepository.findByGenre(genre);
    }

    public List<Show> getShowsSortedByRating() {
        return showRepository.findAllByOrderByRatingDesc();
    }

    public void deleteShow(Long id) {
        showRepository.deleteById(id);
    }
}
