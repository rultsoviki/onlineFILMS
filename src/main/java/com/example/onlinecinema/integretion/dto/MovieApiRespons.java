package com.example.onlinecinema.integretion.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;


@NoArgsConstructor
@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class MovieApiRespons{

    @JsonProperty("id")
    private String movieId;                           // 209112

    private String title;                      // "Batman v Superman..."

    @JsonProperty("original_title")
    private String originalTitle;              // "Batman v Superman..."

    private String overview;                   // описание

    @JsonProperty("release_date")
    private LocalDate releaseDate;             // "2016-03-23"

    @JsonProperty("poster_path")
    private String posterPath;                 // "/5UsK3grJvtQrtzEgqNlDljJW96w.jpg"

    @JsonProperty("backdrop_path")
    private String backdropPath;               // "/5fX1oSGuYdKgwWmUTAN5MNSQGzr.jpg"

    @JsonProperty("vote_average")
    private Double voteAverage;                // 5.992

}
