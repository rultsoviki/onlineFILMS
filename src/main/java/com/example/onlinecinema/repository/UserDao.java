package com.example.onlinecinema.repository;
import com.example.onlinecinema.entity.UserEntity;
import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface UserDao extends JpaRepository<UserEntity, Long> {
    @Parameter(description = "Емаил", example = "ryltsov.sergei@yandex.ru")
    boolean existsByEmail(String email);

    Optional<UserEntity> findByEmail(String email);


}
