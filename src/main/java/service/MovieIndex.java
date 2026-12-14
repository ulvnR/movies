package service;

import model.Actor;
import model.Movie;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MovieIndex {
    private final Map<String, List<Movie>> moviesByActor = new HashMap<>();
    private final Map<String, List<Movie>> moviesByDirector = new HashMap<>();
    private final Map<Integer, List<Movie>> moviesByYear = new HashMap<>();
    private final Map<String, List<String>> rolesByActor = new HashMap<>();

    public MovieIndex(List<Movie> movies) {
        for (Movie movie : movies) {
            String director = movie.getDirector().getFullName().toLowerCase();
            moviesByDirector.computeIfAbsent(director, k -> new ArrayList<>()).add(movie);
            moviesByYear.computeIfAbsent(movie.getYear(), k -> new ArrayList<>()).add(movie);

            for (Actor actor : movie.getCast()) {
                moviesByActor.computeIfAbsent(actor.getFullName().toLowerCase(), k -> new ArrayList<>()).add(movie);
                rolesByActor.computeIfAbsent(actor.getFullName(), k -> new ArrayList<>()).add(actor.getRole());
            }
        }
    }

    public List<Movie> findByActor(String actorName) {
        return new ArrayList<>(moviesByActor.getOrDefault(actorName.toLowerCase(), new ArrayList<>()));
    }

    public List<Movie> findByDirector(String directorName) {
        return new ArrayList<>(moviesByDirector.getOrDefault(directorName.toLowerCase(), new ArrayList<>()));
    }

    public List<Movie> findByYear(int year) {
        return new ArrayList<>(moviesByYear.getOrDefault(year, new ArrayList<>()));
    }

    public List<String> getActorNames() {
        List<String> names = new ArrayList<>(rolesByActor.keySet());
        Collections.sort(names);
        return names;
    }

    public List<String> getRoles(String actorName) {
        return new ArrayList<>(rolesByActor.getOrDefault(actorName, new ArrayList<>()));
    }
}