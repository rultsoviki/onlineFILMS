package com.example.onlinecinema.controller;

import com.example.onlinecinema.dto.UserMovieDto;
import com.example.onlinecinema.entity.status.Status;
import com.example.onlinecinema.service.FavouritesMovie;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

    @RestController
    @RequestMapping("/api/favourites")
    @RequiredArgsConstructor
    @Slf4j
    public class FavouritesMovieController {

        private final FavouritesMovie favouritesMovieService;


        @PostMapping("/users/{userId}/movies/{movieId}")
        public ResponseEntity<Void> addToFavourites(
                @PathVariable Long userId,
                @PathVariable String movieId) {
            log.info("Request to add movie {} to favourites of user {}", movieId, userId);
            favouritesMovieService.save(userId, movieId);
            return ResponseEntity.status(HttpStatus.CREATED).build();
        }


        @GetMapping("/users/{userId}")
        public ResponseEntity<Page<UserMovieDto>> getUserFavourites(
                @PathVariable Long userId,
                @RequestParam(defaultValue = "0") int page,
                @RequestParam(defaultValue = "10") int size) {

            log.info("Request to get favourites for user: {}, page: {}, size: {}", userId, page, size);
            Page<UserMovieDto> favourites = favouritesMovieService.findAllFavourites(userId, page, size);
            return ResponseEntity.ok(favourites);
        }


        @DeleteMapping("/users/{userId}/movies/{movieId}")
        public ResponseEntity<Void> removeFromFavourites(
                @PathVariable Long userId,
                @PathVariable String movieId) {

            log.info("Request to remove movie {} from favourites of user {}", movieId, userId);
            favouritesMovieService.deleteById(userId, movieId);
            return ResponseEntity.noContent().build();
        }

        @PatchMapping("/users/{userId}/movies/{movieId}/rating")
        public ResponseEntity<UserMovieDto> updateRating(
                @PathVariable Long userId,
                @PathVariable String movieId,
                @RequestParam Double rating) {

            log.info("Request to update rating for user: {}, movie: {}, rating: {}", userId, movieId, rating);

            if (rating < 0 || rating > 10) {
                throw new IllegalArgumentException("Rating must be between 0 and 10");
            }

            UserMovieDto updated = favouritesMovieService.updateRating(userId, movieId, rating);
            return ResponseEntity.ok(updated);
        }


        @PatchMapping("/users/{userId}/movies/{movieId}/status")
        public ResponseEntity<UserMovieDto> updateStatus(
                @PathVariable Long userId,
                @PathVariable String movieId,
                @RequestParam Status status) {

            log.info("Request to update status for user: {}, movie: {}, status: {}", userId, movieId, status);
            UserMovieDto updated = favouritesMovieService.updateStatus(userId, movieId, status);
            return ResponseEntity.ok(updated);
        }
    }