package com.example.onlinecinema.integretion.dto;

import lombok.Data;

import java.util.List;

@Data
public class MovieVideoResults<T> {
    private List<T> results;
}
