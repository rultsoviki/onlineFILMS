package com.example.onlinecinema.controller;

import com.example.onlinecinema.dto.VideoDto;
import com.example.onlinecinema.service.VideoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/videos")
public class VideoController {

    private final VideoService videoService;

    public VideoController(VideoService videoService) {
        this.videoService = videoService;
    }

    @GetMapping("/video/{id}")
    public ResponseEntity<VideoDto> getVideoById(@PathVariable Long id) {
      var videos = videoService.findById(id);
        return ResponseEntity.ok(videos);
    }
//ищим по фильм ид
    @GetMapping("/movie/{movieId}")
    public ResponseEntity<List<VideoDto>> getVideosByMovieId(@PathVariable String movieId) {
        List<VideoDto> videos = videoService.searchVideo(movieId);
        return ResponseEntity.ok(videos);
    }
}