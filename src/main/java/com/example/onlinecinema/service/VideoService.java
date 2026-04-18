package com.example.onlinecinema.service;

import com.example.onlinecinema.dto.VideoDto;
import com.example.onlinecinema.entity.MoviesVideoEntity;
import com.example.onlinecinema.entity.VideoEntity;
import com.example.onlinecinema.exception.EntityNotFoundException;
import com.example.onlinecinema.maper.VideoMapper;
import com.example.onlinecinema.repository.MoviesVideoDao;
import com.example.onlinecinema.repository.VideoDao;
import lombok.Data;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Data
public class VideoService {

    private TmdbService tmdbService;
    private VideoDao videoDao;
    private VideoMapper mapper;
    private MoviesVideoDao moviesVideoDao;

    public VideoService(TmdbService tmdbService, VideoDao videoDao, VideoMapper videoMapper,MoviesVideoDao moviesVideoDao) {
        this.tmdbService = tmdbService;
        this.videoDao = videoDao;
        this.mapper = videoMapper;
        this.moviesVideoDao= moviesVideoDao;
    }

    public VideoDto findById(Long id){
        return mapper.toDto(videoDao.findById(id).orElseThrow(()-> new EntityNotFoundException("Видео нет")));
    }

    Optional<VideoEntity> findByVideoId(String id) {
        return videoDao.findByVideoId(id);
    }

    @Transactional
    public List<VideoDto> searchVideo(String idMovie) {
        List<MoviesVideoEntity> existingLinks = moviesVideoDao.findByMovie_IdMovie(idMovie);

        if (!existingLinks.isEmpty()) {
            return existingLinks.stream()
                    .map(link -> mapper.toDto(link.getVideo()))
                    .collect(Collectors.toList());
        }

        return tmdbService.searchVideo(idMovie).stream()
                .map(apiVideo -> {
                    String videoId = apiVideo.getVideoId();

                    if (!videoDao.existsByVideoId(videoId)) {
                        return videoDao.save(mapper.toEntity(apiVideo));
                    }
                    return videoDao.findByVideoId(videoId).orElseThrow(()
                            -> new RuntimeException("Видео не найдено по id: " + videoId));
                })
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }
}