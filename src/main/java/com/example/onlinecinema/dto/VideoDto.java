package com.example.onlinecinema.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VideoDto {
    private Long id;
    private String videoId;
    private String name;
    private String youtubeUrl;   // уже готовая ссылка
    private String type;         // "Trailer", "Teaser" и т.д.
    private Boolean official;
    private Integer size;
}