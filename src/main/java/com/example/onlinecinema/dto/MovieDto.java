package com.example.onlinecinema.dto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MovieDto {
    private Long id;
    private String idMovie;
    private String title;
    private String originalTitle;
    private String overview;
    private String releaseDate;
    private String posterUrl;      // уже полный URL, а не путь
    private String backdropUrl;
    private Double voteAverage;
    private List<VideoDto> videos;  // опционально
}
