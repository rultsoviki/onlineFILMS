package com.example.onlinecinema.dto.requesdto;

import com.example.onlinecinema.entity.status.Status;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UserMovieRequest {

    @NotNull(message = "Номер фильма обязательно обязательно")
    private Long movieId;

    private Status status;

    @Min(value = 0, message = "Оценка должна быть от 0 до 10")
    @Max(value = 10, message = "Оценка должна быть от 0 до 10")
    private Double userRating;
}
