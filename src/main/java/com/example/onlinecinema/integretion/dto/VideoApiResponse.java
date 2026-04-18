package com.example.onlinecinema.integretion.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@NoArgsConstructor
@Getter
@Setter
public class VideoApiResponse{

    @JsonProperty("id")
    private String videoId;

    private String name;
    private String key;
    private String site;
    private Integer size;
    private String type;
    private Boolean official;
}

