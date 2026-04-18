package com.example.onlinecinema.repository;

import com.example.onlinecinema.entity.MovieEntity;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.Optional;

public interface MovieDao extends JpaRepository<MovieEntity,Long> {
   Optional<MovieEntity> findByIdMovie(String idMovie);


}
