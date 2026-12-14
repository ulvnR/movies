package util;

import com.google.gson.Gson;
import model.Movie;
import model.Movies;

import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class FileService {
    public static List<Movie> readMovies(String path) {
        Gson gson = new Gson();
        try (FileReader reader = new FileReader(path, StandardCharsets.UTF_8)) {
            Movies movies = gson.fromJson(reader, Movies.class);
            return movies.getMovies();
        } catch (IOException e) {
            throw new RuntimeException("Не удалось прочитать файл " + path, e);
        }
    }
}