package com.example.onlinecinema.service;

import com.example.onlinecinema.dto.MovieDto;
import com.example.onlinecinema.dto.VideoDto;
import com.example.onlinecinema.entity.MoviesVideoEntity;
import com.example.onlinecinema.entity.VideoEntity;
import com.example.onlinecinema.maper.MovieMapper;
import com.example.onlinecinema.repository.MovieDao;
import com.example.onlinecinema.repository.MoviesVideoDao;
import lombok.Data;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Data
public class MovieService {

    private TmdbService tmdbService;
    private MovieDao movieDao;
    private VideoService videoService;
    private MovieMapper mapper;
    private MoviesVideoDao moviesVideoDao;

    public MovieService(TmdbService tmdbService, MovieDao movieDao,
                        VideoService videoService, MovieMapper mapper,MoviesVideoDao moviesVideoDao) {
        this.tmdbService = tmdbService;
        this.movieDao = movieDao;
        this.videoService = videoService;
        this.mapper = mapper;
        this.moviesVideoDao = moviesVideoDao;
    }

    @Transactional
    public List<MovieDto> searchMovie(String nameFilms) {

        var movies = tmdbService.searchMovie(nameFilms);
        var savedMovies = movies.stream()
                .map(apiMovie -> {
                    // Проверяем, есть ли фильм в БД по idMovie
                    return movieDao.findByIdMovie(apiMovie.getMovieId())
                            .orElseGet(() -> movieDao.save(mapper.toEntity(apiMovie)));
                })
                .toList();
        var dtoMovies = savedMovies.stream()
                .map(savedMovie -> {

                    List<VideoDto> videoDtos = videoService.searchVideo(savedMovie.getIdMovie());

                    videoDtos.forEach(videoDto -> {
                        VideoEntity videoEntity = videoService.findByVideoId(videoDto.getVideoId())
                                .orElseThrow(() -> new RuntimeException("Видео не найдено"));

                        if (!moviesVideoDao.existsByMovie_IdMovieAndVideo_VideoId(savedMovie.getIdMovie(), videoDto.getVideoId())) {
                            MoviesVideoEntity link = new MoviesVideoEntity();
                            link.setMovie(savedMovie);
                            link.setVideo(videoEntity);
                            moviesVideoDao.save(link);
                        }
                    });


                    MovieDto movieDto = mapper.toDto(savedMovie);
                    movieDto.setVideos(videoDtos);
                    return movieDto;
                })
                .toList();

        return dtoMovies;
    }
}