package service;

import model.Movie;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class MovieCollection {
    public static final Comparator<Movie> BY_YEAR = Comparator.comparingInt(Movie::getYear);
    public static final Comparator<Movie> BY_NAME = Comparator.comparing(m -> m.getName().toLowerCase());
    public static final Comparator<Movie> BY_DIRECTOR = Comparator.comparing(m -> m.getDirector().getFullName().toLowerCase());

    private final List<Movie> movies;

    public MovieCollection(List<Movie> movies) {
        this.movies = new ArrayList<>(movies);
    }

    public List<Movie> getMovies() {
        return new ArrayList<>(movies);
    }

    public List<Movie> searchByName(String name) {
        String query = name.toLowerCase();
        List<Movie> result = new ArrayList<>();
        for (Movie movie : movies) {
            if (movie.getName().toLowerCase().contains(query)) {
                result.add(movie);
            }
        }
        return result;
    }

    public static List<Movie> sort(List<Movie> list, Comparator<Movie> comparator, boolean ascending) {
        List<Movie> sorted = new ArrayList<>(list);
        sorted.sort(ascending ? comparator : comparator.reversed());
        return sorted;
    }
}