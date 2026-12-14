import model.Movie;
import service.MovieCollection;
import service.MovieIndex;
import util.FileService;

import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static MovieCollection collection;
    private static MovieIndex index;

    public static void main(String[] args) {
        List<Movie> movies = FileService.readMovies("movies.json");
        collection = new MovieCollection(movies);
        index = new MovieIndex(movies);

        while (true) {
            printMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    printMovies(collection.getMovies());
                    break;
                case "2":
                    showResult(collection.searchByName(ask("Название: ")));
                    break;
                case "3":
                    sortCollection();
                    break;
                case "4":
                    showResult(index.findByActor(ask("Имя актёра: ")));
                    break;
                case "5":
                    showResult(index.findByDirector(ask("Имя режиссёра: ")));
                    break;
                case "6":
                    searchByYear();
                    break;
                case "7":
                    printActorRoles(ask("Имя актёра: "));
                    break;
                case "8":
                    printAllActors();
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Нет такого пункта.");
            }
        }
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("1. Показать все фильмы");
        System.out.println("2. Найти фильм по названию");
        System.out.println("3. Отсортировать коллекцию");
        System.out.println("4. Фильмы актёра");
        System.out.println("5. Фильмы режиссёра");
        System.out.println("6. Фильмы определённого года");
        System.out.println("7. Фильмы актёра и его роли");
        System.out.println("8. Все актёры и их роли");
        System.out.println("0. Выход");
        System.out.print("Выбор: ");
    }

    private static String ask(String message) {
        System.out.print(message);
        return scanner.nextLine().trim();
    }

    private static void printMovies(List<Movie> movies) {
        if (movies.isEmpty()) {
            System.out.println("Ничего не найдено.");
            return;
        }
        for (Movie movie : movies) {
            System.out.println(movie);
            System.out.println();
        }
    }

    private static void sortCollection() {
        Comparator<Movie> comparator = askComparator();
        if (comparator == null) {
            return;
        }
        printMovies(MovieCollection.sort(collection.getMovies(), comparator, askAscending()));
    }

    private static void showResult(List<Movie> movies) {
        printMovies(movies);
        if (movies.size() < 2) {
            return;
        }
        if (ask("Отсортировать результат? (y/n): ").equalsIgnoreCase("y")) {
            Comparator<Movie> comparator = askComparator();
            if (comparator != null) {
                printMovies(MovieCollection.sort(movies, comparator, askAscending()));
            }
        }
    }

    private static Comparator<Movie> askComparator() {
        System.out.println("1. По году выпуска");
        System.out.println("2. По названию");
        System.out.println("3. По режиссёру");
        switch (ask("Поле: ")) {
            case "1":
                return MovieCollection.BY_YEAR;
            case "2":
                return MovieCollection.BY_NAME;
            case "3":
                return MovieCollection.BY_DIRECTOR;
            default:
                System.out.println("Нет такого пункта.");
                return null;
        }
    }

    private static boolean askAscending() {
        return !ask("1. По возрастанию  2. По убыванию: ").equals("2");
    }

    private static void searchByYear() {
        try {
            showResult(index.findByYear(Integer.parseInt(ask("Год: "))));
        } catch (NumberFormatException e) {
            System.out.println("Нужно ввести число.");
        }
    }

    private static void printActorRoles(String actorName) {
        List<Movie> movies = index.findByActor(actorName);
        if (movies.isEmpty()) {
            System.out.println("Ничего не найдено.");
            return;
        }
        for (Movie movie : movies) {
            System.out.printf("%s (%d) - %s%n", movie.getName(), movie.getYear(), movie.getRoleOf(actorName));
        }
    }

    private static void printAllActors() {
        for (String name : index.getActorNames()) {
            System.out.println(name + ": " + String.join(", ", index.getRoles(name)));
        }
    }
}