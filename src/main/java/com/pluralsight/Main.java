package com.pluralsight;

import com.pluralsight.model.Actor;
import com.pluralsight.model.Film;
import com.pluralsight.util.DataManager;
import org.apache.commons.dbcp2.BasicDataSource;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println("Application needs two arguments to run: " +
                    "java com.pluralsight.Main <username> <password>");
            System.exit(1);
        }

        String username = args[0];
        String password = args[1];

        BasicDataSource dataSource = new BasicDataSource();
        dataSource.setUrl("jdbc:mysql://localhost:3306/sakila");
        dataSource.setUsername(username);
        dataSource.setPassword(password);

        DataManager dataManager = new DataManager(dataSource);
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the last name of an actor: ");
        String lastName = scanner.nextLine();

        List<Actor> actors = dataManager.searchActorsByName(lastName);

        if (actors.isEmpty()) {
            System.out.println("No matches!");
        } else {
            System.out.println("Your matches are:");
            for (Actor actor : actors) {
                System.out.println(actor.getActorID() + ": " + actor.getFirstName() + " " + actor.getLastName());
            }
        }

        System.out.print("Enter an actor ID: ");
        int actorId = scanner.nextInt();

        List<Film> films = dataManager.getFilmsByActorId(actorId);

        if (films.isEmpty()) {
            System.out.println("No films found for that actor!");
        } else {
            System.out.println("Films for actor ID " + actorId + ":");
            for (Film film : films) {
                System.out.println(film.getTitle() + " (" + film.getReleaseYear() + ")");
            }
        }
        scanner.close();
    }
}