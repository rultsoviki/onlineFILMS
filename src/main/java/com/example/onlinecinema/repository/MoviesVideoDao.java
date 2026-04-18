package com.example.onlinecinema.repository;

import com.example.onlinecinema.entity.MoviesVideoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;


public interface MoviesVideoDao extends JpaRepository<MoviesVideoEntity,Long> {

    boolean existsByMovie_IdMovieAndVideo_VideoId(String movieId,String videoId);


    @Query("SELECT um FROM MoviesVideoEntity um " +
            "JOIN FETCH um.movie " +
            "JOIN FETCH um.video " +      // ← добавить это!
            "WHERE um.movie.idMovie = :movieId")
    List<MoviesVideoEntity> findByMovie_IdMovie(String movieId);

    String id(Long id);
}
