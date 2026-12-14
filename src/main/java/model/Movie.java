package model;

import java.util.List;

public class Movie {
    private String name;
    private int year;
    private String description;
    private Director director;
    private List<Actor> cast;

    public String getName() {
        return name;
    }

    public int getYear() {
        return year;
    }

    public String getDescription() {
        return description;
    }

    public Director getDirector() {
        return director;
    }

    public List<Actor> getCast() {
        return cast;
    }

    public String getRoleOf(String actorName) {
        for (Actor actor : cast) {
            if (actor.getFullName().equalsIgnoreCase(actorName)) {
                return actor.getRole();
            }
        }
        return "";
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%s (%d)%n", name, year));
        sb.append(String.format("  Режиссёр: %s%n", director.getFullName()));
        sb.append(String.format("  Описание: %s%n", description));
        sb.append("  В ролях:");
        for (Actor actor : cast) {
            sb.append(String.format("%n    %s - %s", actor.getFullName(), actor.getRole()));
        }
        return sb.toString();
    }
}