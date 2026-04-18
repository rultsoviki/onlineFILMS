# Online Cinema Project

## Требования к системе

- Docker и Docker Compose
- Java 17 или выше
- Maven 3.8+

## Быстрый старт

### 1. Запуск базы данных PostgreSQL

```bash
# Запустить PostgreSQL в Docker контейнере
docker-compose up -d

# Проверить что БД работает
docker-compose ps

# Остановить БД (когда закончите работу)
docker-compose down

# Собрать проект
mvn clean package

# Запустить приложение (автоматически использует профиль dev,api)
mvn spring-boot:run

# Или через JAR файл
java -jar target/OnlineCinema-1.0.0.jar

# Запустить все тесты (использует H2 in-memory БД)
mvn test


# API Документация Online Cinema

## AuthController (`/api/auth`)
- POST `http://localhost:8080/api/auth` - создать пользователя
- GET `http://localhost:8080/api/auth?page=0&size=20` - получить всех
- GET `http://localhost:8080/api/auth/1` - получить по ID
- PUT `http://localhost:8080/api/auth/1` - обновить
- DELETE `http://localhost:8080/api/auth/1` - удалить

## FavouritesMovieController (`/api/favourites`)
- POST `http://localhost:8080/api/favourites/users/1/movies/tt1375666` - добавить в избранное
- GET `http://localhost:8080/api/favourites/users/1?page=0&size=10` - получить избранное
- DELETE `http://localhost:8080/api/favourites/users/1/movies/tt1375666` - удалить из избранного
- PATCH `http://localhost:8080/api/favourites/users/1/movies/tt1375666/rating?rating=8.5` - оценить (0-10)
- PATCH `http://localhost:8080/api/favourites/users/1/movies/tt1375666/status?status=WATCHED` - статус (WATCHED/PLANNED/WATCHING)

## MovieController (`/api/movies`)
- GET `http://localhost:8080/api/movies/search?query=Inception` - поиск фильмов

## VideoController (`/api/videos`)
- GET `http://localhost:8080/api/videos/video/1` - видео по ID
- GET `http://localhost:8080/api/videos/movie/tt1375666` - видео по ID фильма

## Мониторинг
- `http://localhost:8080/swagger-ui.html` - Swagger UI
- `http://localhost:8080/actuator/health` - проверка здоровья
- `http://localhost:8080/actuator/info` - информация о приложении