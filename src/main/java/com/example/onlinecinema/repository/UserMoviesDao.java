package com.example.onlinecinema.repository;

import com.example.onlinecinema.entity.UserMovieEntity;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;


public interface UserMoviesDao extends JpaRepository<UserMovieEntity, Long> {


    boolean existsByUser_IdAndMovie_IdMovie(Long userId, String movieId);


    @Modifying
    void deleteByUser_IdAndMovie_IdMovie(Long userId, String movieId);

    @Query("SELECT um FROM UserMovieEntity um " +
            "JOIN FETCH um.user " +
            "JOIN FETCH um.movie " +
            "WHERE um.user.id = :userId AND um.movie.idMovie = :movieId")
    Optional<UserMovieEntity> findByUser_IdAndMovie_IdMovie(@Param("userId") Long userId, @Param("movieId") String movieId);

    @Query("SELECT um FROM UserMovieEntity um " +
            "JOIN FETCH um.user " +
            "JOIN FETCH um.movie " +
            "WHERE um.user.id = :userId")
    Page<UserMovieEntity> findByUser_Id(Long userId, Pageable pageable);
}