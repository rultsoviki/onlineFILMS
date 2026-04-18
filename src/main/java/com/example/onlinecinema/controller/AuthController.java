package com.example.onlinecinema.controller;

import com.example.onlinecinema.dto.UserDto;
import com.example.onlinecinema.dto.requesdto.UserRequestDto;
import com.example.onlinecinema.exception.EntityNotFoundException;
import com.example.onlinecinema.maper.UserMapper;
import com.example.onlinecinema.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "Авторизация", description = "CRUD юзера")
public class AuthController {

    private final UserService userService;
    private final UserMapper userMapper;

    public AuthController(UserService userService, UserMapper userMapper) {
        this.userService = userService;
        this.userMapper = userMapper;
    }

    @Operation(summary = "Сохранить юзера")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Успешно"),
            @ApiResponse(responseCode = "404", description = "Ошибка")
    })
    @PostMapping
    public ResponseEntity<UserDto> create(@Valid @RequestBody UserRequestDto request) {
        var user = userService.existOrSaveUser(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(user);
    }


    @GetMapping
    @Operation(summary = "Получить всех юзеров")
    public Page<UserDto> findAll(@PageableDefault(size = 20, sort = "id") Pageable pageable) {
        return userService.findAll(pageable);
    }

    @Operation(summary = "Получить юзера по ид")
    @GetMapping("/{id}")
    public UserDto findById(@PathVariable Long id) {
        var user = userService.findById(id);
        return userMapper.toDto(user);
    }

    @Operation(summary = "Обновить Юзера по ид")
    @PutMapping("/{id}")
    public ResponseEntity<Void> update(@PathVariable Long id, @Valid @RequestBody UserRequestDto request) {
        var user = userService.findById(id);

        user.setEmail(request.getEmail());
        user.setUsername(request.getUserName());
        user.setPasswordHash(request.getPasswordHash());
        userService.saveEntity(user);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Удалить юзера по ид")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!userService.existsById(id)) {
            throw new EntityNotFoundException("Пользователь не найден с id: " + id);
        }
        userService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}


