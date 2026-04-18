package com.example.onlinecinema.maper;

import com.example.onlinecinema.dto.UserMovieDto;
import com.example.onlinecinema.entity.UserMovieEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.data.domain.Page;

@Mapper(componentModel = "spring")
public interface UserMoviesMapper {

    @Mapping(source = "user.id", target = "userId")
    @Mapping(source = "movie.id", target = "movieId")
    UserMovieDto toDto(UserMovieEntity userMovieEntity);

    @Mapping(source = "userId", target = "user.id")
    @Mapping(source = "movieId", target = "movie.id")
    UserMovieEntity toEntity(UserMovieDto dto);

    default Page<UserMovieDto> toDtoPage(Page<UserMovieEntity> page) {
        return page.map(this::toDto);
    }
}
