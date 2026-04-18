package com.example.onlinecinema.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "movies_videos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MoviesVideoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JoinColumn(name = "movie_id")
    @ManyToOne
    private MovieEntity movie;

    @JoinColumn(name = "video_id")
    @ManyToOne
    private VideoEntity video;

}
