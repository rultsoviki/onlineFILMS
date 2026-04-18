package com.example.onlinecinema.maper;


import com.example.onlinecinema.dto.MovieDto;
import com.example.onlinecinema.entity.MovieEntity;
import com.example.onlinecinema.integretion.dto.MovieApiRespons;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;


@Mapper(componentModel = "spring")
public interface MovieMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "idMovie", source = "movieId")
    MovieEntity toEntity(MovieApiRespons dto);

    @Mapping(target = "posterUrl",
            expression = "java(movieEntity.getPosterPath()" +
                    " != null ? \"https://image.tmdb.org/t/p/w500\" +" +
                    " movieEntity.getPosterPath() : null)")
    @Mapping(target = "idMovie", source = "idMovie")
    @Mapping(target = "videos" , ignore = true)
    MovieDto toDto(MovieEntity movieEntity);

}
