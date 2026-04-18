package com.example.onlinecinema.service;

import com.example.onlinecinema.dto.UserMovieDto;
import com.example.onlinecinema.entity.MovieEntity;
import com.example.onlinecinema.entity.UserEntity;
import com.example.onlinecinema.entity.UserMovieEntity;
import com.example.onlinecinema.entity.status.Status;
import com.example.onlinecinema.exception.EntityNotFoundException;
import com.example.onlinecinema.maper.UserMoviesMapper;
import com.example.onlinecinema.repository.MovieDao;
import com.example.onlinecinema.repository.UserMoviesDao;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;


@Slf4j
@Service
@AllArgsConstructor
public class FavouritesMovie {
    private UserMoviesDao userMoviesDao;
    private UserMoviesMapper userMoviesMapper;
    private MovieDao movieDao;

    @Transactional
    public void save(Long userId, String movieId) {  // ← String, а не Long!
        // Сначала находим фильм по id_movie (TMDB ID)
        MovieEntity movie = movieDao.findByIdMovie(movieId)
                .orElseThrow(() -> new EntityNotFoundException("Фильм не найден"));

        if (!userMoviesDao.existsByUser_IdAndMovie_IdMovie(userId, movie.getIdMovie())) {
            UserMovieEntity userMovieEntity = UserMovieEntity.builder()
                    .user(UserEntity.builder().id(userId).build())
                    .movie(movie)
                    .build();
            userMoviesDao.save(userMovieEntity);
        } else {
            throw new IllegalStateException("Связь уже существует");
        }
    }
    public Page<UserMovieDto> findAllFavourites(Long id, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        var result = userMoviesMapper.toDtoPage(userMoviesDao.findByUser_Id(id, pageable));
        return result;
    }

    @Transactional
    public void deleteById(Long id, String movieId) {
        userMoviesDao.deleteByUser_IdAndMovie_IdMovie(id, movieId);
    }

    @Transactional
    public UserMovieDto updateRating(Long userId, String movieId, Double newRating) {
        UserMovieEntity entity = userMoviesDao.findByUser_IdAndMovie_IdMovie(userId, movieId)
                .orElseThrow(() -> new RuntimeException("Фильм не найден в избранном"));
        entity.setUserRating(newRating);
        log.info("Updated rating for user: {}, movie: {} to {}", userId, movieId, newRating);
        return userMoviesMapper.toDto(entity);
    }

    @Transactional
    public UserMovieDto updateStatus(Long userId, String movieId, Status newStatus) {
        UserMovieEntity entity = userMoviesDao.findByUser_IdAndMovie_IdMovie(userId, movieId)
                .orElseThrow(() -> new RuntimeException("Фильм не найден в избранном"));
        entity.setStatus(newStatus);
        entity.setAddedAt(LocalDateTime.now());
        log.info("Updated status for user: {}, movie: {} to {}", userId, movieId, newStatus);
        return userMoviesMapper.toDto(entity);
    }

}