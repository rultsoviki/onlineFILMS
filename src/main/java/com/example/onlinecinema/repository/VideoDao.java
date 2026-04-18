package com.example.onlinecinema.repository;

import com.example.onlinecinema.dto.VideoDto;
import com.example.onlinecinema.entity.VideoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface VideoDao extends JpaRepository<VideoEntity,Long> {


    boolean existsByVideoId(String videoId);

    Optional<VideoEntity> findByVideoId(String videoId);

}
