package com.examly.springapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.examly.springapp.model.Show;
import java.util.List;

public interface ShowRepository extends JpaRepository<Show, Long> {
    List<Show> findByGenre(String genre);
    List<Show> findAllByOrderByRatingDesc();
}
