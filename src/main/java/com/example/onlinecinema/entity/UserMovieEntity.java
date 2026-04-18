package com.example.onlinecinema.entity;


import com.example.onlinecinema.dto.MovieDto;
import com.example.onlinecinema.entity.status.Status;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "user_movies")
public class UserMovieEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @JoinColumn(name = "user_id")
    @ManyToOne
    private UserEntity user;

    @JoinColumn(name = "movie_id")
    @ManyToOne
    private MovieEntity movie;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 20)
    private Status status;

    @Column(name = "added_at")
    @CreationTimestamp
    private LocalDateTime addedAt;

    @Column(name = "user_rating")
    private Double userRating;
}
