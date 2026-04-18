package com.example.onlinecinema.dto;


import com.example.onlinecinema.entity.UserEntity;
import com.example.onlinecinema.entity.status.Status;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserMovieDto {

    private Long id;
    private Long userId;                // ID из таблицы user_movies
    private Long movieId;             // данные фильма (через маппер)
    private Status status;              // FAVORITE, WATCHED, WANT_TO_WATCH
    private LocalDateTime addedAt;      // когда добавил
    private Double userRating;         // оценка пользователя (1-10)
}