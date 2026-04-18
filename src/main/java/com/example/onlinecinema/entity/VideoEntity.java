package com.example.onlinecinema.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "videos")
public class VideoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "video_id")
    private String videoId;

    @Column(name = "name", nullable = false, length = 500)
    private String name;

    @Column(name = "video_key", nullable = false, length = 50)
    private String key;  // ключ для YouTube

    @Column(name = "site", length = 50)
    private String site;  // "YouTube", "Vimeo"

    @Column(name = "type", length = 50)
    private String type;  // "Trailer", "Teaser", "Behind the Scenes" и т.д.

    @Column(name = "size")
    private Integer size;  // разрешение: 360, 480, 720, 1080

    @Column(name = "url")
    private String url;

}
