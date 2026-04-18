package com.example.onlinecinema.controller;


import com.example.onlinecinema.dto.requesdto.UserRequestDto;
import com.example.onlinecinema.service.TmdbService;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import tools.jackson.databind.ObjectMapper;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class MovieIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Mock
    private TmdbService tmdbService;

    @Test
    public void fullMovieCreationScenario() throws Exception {
        UserRequestDto user = new UserRequestDto();
        user.setUserName("testuser");
        user.setEmail("test@mail.com");
        user.setPasswordHash("123456");

        MvcResult userResult = mockMvc.perform(post("/api/auth")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(user)))
                .andExpect(status().isCreated())
                .andReturn();

        String userResponse = userResult.getResponse().getContentAsString();
        Long userId = objectMapper.readTree(userResponse).get("id").asLong();


        mockMvc.perform(get("/api/movies/search")
                        .param("query", "fight club"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").exists())
                .andExpect(jsonPath("$[0].title").value("Fight Club"))
                .andExpect(jsonPath("$[0].idMovie").value("550"))
                .andExpect(jsonPath("$[0].originalTitle").exists())
                .andExpect(jsonPath("$[0].overview").exists())
                .andExpect(jsonPath("$[0].releaseDate").exists())
                .andExpect(jsonPath("$[0].posterUrl").exists());

        String movieId = "550";

        mockMvc.perform(post("/api/favourites/users/{userId}/movies/{movieId}", userId, movieId))
                .andExpect(status().isCreated());


        mockMvc.perform(get("/api/favourites/users/{userId}", userId)
                        .param("page", "0")
                        .param("size", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray())
                .andExpect(jsonPath("$.content[0].movieId").exists());


        mockMvc.perform(patch("/api/favourites/users/{userId}/movies/{movieId}/rating", userId, movieId)
                        .param("rating", "9.5"))
                .andExpect(status().isOk());


        mockMvc.perform(patch("/api/favourites/users/{userId}/movies/{movieId}/status", userId, movieId)
                        .param("status", "WATCHED"))
                .andExpect(status().isOk());

        mockMvc.perform(delete("/api/favourites/users/{userId}/movies/{movieId}", userId, movieId))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/favourites/users/{userId}", userId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content.length()").value(0));
    }
}
