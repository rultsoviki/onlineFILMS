package com.example.onlinecinema.maper;

import com.example.onlinecinema.dto.VideoDto;
import com.example.onlinecinema.entity.VideoEntity;
import com.example.onlinecinema.integretion.dto.VideoApiResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface VideoMapper{

    @Mapping(target = "id",ignore = true)
    @Mapping(target = "videoId",source = "videoId")
    @Mapping(target = "url",expression = "java(\"https://www.youtube.com/watch?v=\" + dto.getKey())")
    VideoEntity toEntity(VideoApiResponse dto);


    @Mapping(source = "url", target = "youtubeUrl")
    VideoDto toDto(VideoEntity videoEntity);

    List<VideoEntity> toEntityList(List<VideoApiResponse> dto);
}
