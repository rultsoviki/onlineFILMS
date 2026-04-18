package com.example.onlinecinema.maper;

import com.example.onlinecinema.dto.UserDto;
import com.example.onlinecinema.entity.UserEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserDto toDto(UserEntity entity);
    List<UserDto> toDtoList(List<UserEntity> entities);
    UserEntity toEntity(UserDto userDto);
}
