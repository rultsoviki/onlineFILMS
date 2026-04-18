package com.example.onlinecinema.service;


import com.example.onlinecinema.dto.UserDto;
import com.example.onlinecinema.dto.requesdto.UserRequestDto;
import com.example.onlinecinema.entity.UserEntity;
import com.example.onlinecinema.exception.EntityNotFoundException;
import com.example.onlinecinema.maper.UserMapper;
import com.example.onlinecinema.repository.UserDao;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
public class UserService {
    private UserDao userDao;
    private UserMapper userMapper;

    UserService(UserDao userDao, UserMapper userMapper) {
        this.userDao = userDao;
        this.userMapper = userMapper;
    }

    @Transactional
    public void saveEntity(UserEntity user) {
        userDao.save(user);
    }

    @Transactional
    public UserDto save(UserDto userDto) {
        var user = userMapper.toEntity(userDto);
        var dto = userMapper.toDto(userDao.save(user));
        return dto;
    }

    @Transactional
    public UserDto existOrSaveUser(UserRequestDto userRequestDto) {
        var exist = userDao.existsByEmail(userRequestDto.getEmail());
        if (!exist) {
            UserEntity user = UserEntity.builder()
                    .username(userRequestDto.getUserName())
                    .email(userRequestDto.getEmail())
                    .passwordHash(userRequestDto.getPasswordHash())
                    .build();
            userDao.save(user);
            return userMapper.toDto(user);
        } else {
            throw new EntityNotFoundException("Пользователь с таким email уже существует");
        }
    }

    public UserEntity findById(Long id) {
        return userDao.findById(id).orElseThrow(() -> new EntityNotFoundException("Пользователя с таким id нет"));
    }

    public Page<UserDto> findAll(Pageable pageable) {
        return userDao.findAll(pageable).map(userMapper::toDto);
    }

    public boolean existsById(Long id) {
        return userDao.existsById(id);
    }

    @Transactional
    public void deleteById(Long id) {
        userDao.deleteById(id);
    }

}

