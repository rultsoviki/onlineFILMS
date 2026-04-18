package com.example.onlinecinema.service;

import com.example.onlinecinema.integretion.dto.MovieApiRespons;
import com.example.onlinecinema.integretion.dto.MovieVideoResults;
import com.example.onlinecinema.integretion.dto.VideoApiResponse;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
@Service
public class TmdbService {
    private WebClient webClient;
    private String apiKey;


    TmdbService(WebClient webClient,@Value("${api.API-KEY}") String apiKey) {
        this.webClient = webClient;
        this.apiKey = apiKey;
    }


    public List<MovieApiRespons> searchMovie(String nameMovie) {
        var wrapper = webClient.get()
                .uri("/search/movie?api_key=" + apiKey + "&query=" + nameMovie)
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<MovieVideoResults<MovieApiRespons>>() {
                })
                .block();
        return wrapper != null ? wrapper.getResults() : List.of();
    }

    public List<VideoApiResponse> searchVideo(String idMovie) {
        var wrapper = webClient.get()
                .uri("/movie/" + idMovie + "/videos?api_key=" + apiKey)
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<MovieVideoResults<VideoApiResponse>>() {})
                .block();
        return wrapper != null ? wrapper.getResults() : List.of();
    }
}
