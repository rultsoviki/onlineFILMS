package com.example.onlinecinema.controller;
import static org.assertj.core.api.Assertions.assertThat;
import com.example.onlinecinema.entity.MovieEntity;
import com.example.onlinecinema.entity.UserEntity;
import com.example.onlinecinema.entity.UserMovieEntity;
import com.example.onlinecinema.repository.MovieDao;
import com.example.onlinecinema.repository.UserDao;
import com.example.onlinecinema.repository.UserMoviesDao;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.test.context.ActiveProfiles;


@DataJpaTest
@ActiveProfiles("test")
public class RepositoryTest {

    @Autowired
    private UserMoviesDao userMoviesDao;

    @Autowired
    private UserDao userDao;

    @Autowired
    private MovieDao movieDao;

    @Test
    void existsByUser_IdAndMovie_IdMovie_ShouldReturnTrue_WhenExists() {
       
        UserEntity user = new UserEntity();
        user.setUsername("testuser");
        user.setEmail("test@mail.com");
        user.setPasswordHash("123456");
        UserEntity savedUser = userDao.save(user);


        MovieEntity movie = new MovieEntity();
        movie.setIdMovie("550");
        movie.setTitle("Fight Club");
        MovieEntity savedMovie = movieDao.save(movie);

        UserMovieEntity userMovie = new UserMovieEntity();
        userMovie.setUser(savedUser);
        userMovie.setMovie(savedMovie);
        userMoviesDao.save(userMovie);


        boolean exists = userMoviesDao.existsByUser_IdAndMovie_IdMovie(
                savedUser.getId(),
                savedMovie.getIdMovie()
        );

        assertThat(exists).isTrue();
    }

@Test
    void delete() {
        UserEntity user = new UserEntity();
        user.setUsername("testuser");
        user.setEmail("test@mail.com");
        user.setPasswordHash("123456");
        UserEntity savedUser = userDao.save(user);


        MovieEntity movie = new MovieEntity();
        movie.setIdMovie("550");
        movie.setTitle("Fight Club");
        MovieEntity savedMovie = movieDao.save(movie);

        UserMovieEntity userMovie = new UserMovieEntity();
        userMovie.setUser(savedUser);
        userMovie.setMovie(savedMovie);
        userMoviesDao.save(userMovie);


        userMoviesDao.deleteByUser_IdAndMovie_IdMovie(
                savedUser.getId(),
                savedMovie.getIdMovie()
        );

        var result = userMoviesDao.findByUser_IdAndMovie_IdMovie(savedUser.getId(),
                savedMovie.getIdMovie());
        assertThat(result).isEmpty();
    }

    @Test
    void findUserMovieById(){
        UserEntity user = new UserEntity();
        user.setUsername("testuser");
        user.setEmail("test@mail.com");
        user.setPasswordHash("123456");
        UserEntity savedUser = userDao.save(user);
        Long id = savedUser.getId();


        MovieEntity movie = new MovieEntity();
        movie.setIdMovie("550");
        movie.setTitle("Fight Club");
        MovieEntity savedMovie = movieDao.save(movie);

        UserMovieEntity userMovie = new UserMovieEntity();
        userMovie.setUser(savedUser);
        userMovie.setMovie(savedMovie);

        UserMovieEntity savedUserMovie = userMoviesDao.save(userMovie);



        Pageable pageable = PageRequest.of(0, 10);

        var result = userMoviesDao.findByUser_Id(id,pageable);

        assertThat(result.getContent()).hasSize(1);
        assertThat(result.getContent().get(0).getMovie().getTitle()).isEqualTo("Fight Club");

    }
}
