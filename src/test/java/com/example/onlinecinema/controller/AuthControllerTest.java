package com.example.onlinecinema.controller;

import com.example.onlinecinema.dto.UserDto;
import com.example.onlinecinema.dto.requesdto.UserRequestDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
public class AuthControllerTest {

   @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;


    @Test
    void createUser_ShouldReturnCreatedUser() throws Exception {
        UserRequestDto userRequestDto = new UserRequestDto();
        userRequestDto.setUserName("Сергей");
        userRequestDto.setEmail("Ryltsov.sergeu@yandex.ru");
        userRequestDto.setPasswordHash("12345667");

        mockMvc.perform(post("/api/auth")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(userRequestDto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.username").value("Сергей"));

    }

    @Test
    void findAll() throws Exception {
        for (int i = 0; i < 4; i++) {
            UserRequestDto userRequestDto = new UserRequestDto();
            userRequestDto.setUserName(i + "Сергей");
            userRequestDto.setEmail(i + "Ryltsov.sergeu@yandex.ru");
            userRequestDto.setPasswordHash(i + "12345667");

            mockMvc.perform(post("/api/auth")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(userRequestDto)))
                    .andExpect(status().isCreated());
        }

        mockMvc.perform(get("/api/auth")
                        .param("size", "10")
                        .param("page", "0")
                        .param("sort", "id,asc"))

                .andExpect(status().isOk())       // статус 200
                .andExpect(jsonPath("$.content").isArray())  // content - массив
                .andExpect(jsonPath("$.totalElements").isNumber())  // totalElements - число
                .andExpect(jsonPath("$.totalPages").isNumber())    // totalPages - число
                .andExpect(jsonPath("$.pageable").exists())        // pageable - объект
                .andExpect(jsonPath("$.content[0].username").exists());
    }

    @Test
    void findById() throws Exception {
        UserRequestDto userRequestDto = new UserRequestDto();
        userRequestDto.setUserName("Сергей");
        userRequestDto.setEmail("Ryltsov.sergeu@yandex.ru");
        userRequestDto.setPasswordHash("12345667");

        MvcResult result = mockMvc.perform(post("/api/auth")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(userRequestDto)))
                .andExpect(status().isCreated()).andReturn();


        String string = result.getResponse().getContentAsString();
        UserDto user = objectMapper.readValue(string, UserDto.class);
        Long id = user.getId();

        mockMvc.perform(get("/api/auth/" + id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("username").value("Сергей"));
    }

    @Test
    void update() throws Exception {
        UserRequestDto userRequestDto = new UserRequestDto();
        userRequestDto.setUserName("Сергей");
        userRequestDto.setEmail("Ryltsov.sergeu@yandex.ru");
        userRequestDto.setPasswordHash("12345667");

        MvcResult result = mockMvc.perform(post("/api/auth")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(userRequestDto)))
                .andExpect(status().isCreated()).andReturn();

        String string = result.getResponse().getContentAsString();
        UserDto user = objectMapper.readValue(string, UserDto.class);

        UserRequestDto updateRequest = new UserRequestDto();
        updateRequest.setUserName("Филип");
        updateRequest.setEmail("Ryltsov.sergeu@yandex.ru");
        updateRequest.setPasswordHash("12345667");

        mockMvc.perform(put("/api/auth/" + user.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateRequest)))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/auth/" + user.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.username").value("Филип"));
    }

    @Test
    void delete() throws Exception {
        UserRequestDto userRequestDto = new UserRequestDto();
        userRequestDto.setUserName("Сергей");
        userRequestDto.setEmail("Ryltsov.sergeu@yandex.ru");
        userRequestDto.setPasswordHash("12345667");

        MvcResult result = mockMvc.perform(post("/api/auth")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(userRequestDto)))
                .andExpect(status().isCreated())
                .andReturn();

        String responseJson = result.getResponse().getContentAsString();
        UserDto user = objectMapper.readValue(responseJson, UserDto.class);
        Long userId = user.getId();

        mockMvc.perform(MockMvcRequestBuilders.delete("/api/auth/" + userId))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/auth/" + userId))
                .andExpect(status().isNotFound());
    }
}
