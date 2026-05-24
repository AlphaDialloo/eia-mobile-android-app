
package com.example.projet_mobile;

import java.util.ArrayList;
import java.util.List;

public class DataManager {

    private static DataManager instance;

    private List<User> users;
    private User currentUser;

    private DataManager() {
        users = new ArrayList<>();

        users.add(new User("Admin", "Easter", 100, "Earth", "Lapland", "Alpha", "alpha123", true));

        User u1 = new User("Dupont", "Jean", 8, "France", "Paris", "jean8", "123", false);
        u1.addChocolateRequest(new ChocolateRequest("Noir", "Chocolat Noir 70%", "Tablette intense", 3.50));
        users.add(u1);

        User u2 = new User("Smith", "John", 10, "USA", "New York", "john10", "123", false);
        u2.addChocolateRequest(new ChocolateRequest("Lait", "Chocolat au Lait", "Doux et crémeux", 3.00));
        users.add(u2);

        User u3 = new User("Garcia", "Maria", 7, "Spain", "Madrid", "maria7", "123", false);
        u3.addChocolateRequest(new ChocolateRequest("Blanc", "Chocolat Blanc", "Vanillé", 3.25));
        users.add(u3);

        User u4 = new User("Müller", "Hans", 9, "Germany", "Berlin", "hans9", "123", false);
        u4.addChocolateRequest(new ChocolateRequest("Noir", "Noir Spécial", "Cacao pur", 4.00));
        users.add(u4);

         User u5 = new User("Rossi", "Luca", 6, "Italy", "Rome", "luca6", "123", false);
        u5.addChocolateRequest(new ChocolateRequest("Lait", "Lait Alpin", "Lait frais", 3.50));
        users.add(u5);
    }

    public static DataManager getInstance() {
        if (instance == null) {
            instance = new DataManager();
        }
        return instance;
    }

    public List<User> getUsers() {
        return users;
    }

    public void addUser(User user) {
        users.add(user);
    }

    public User login(String username, String password) {
        for (User user : users) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                currentUser = user;
                return user;
            }
        }
        return null;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public void setCurrentUser(User user) {
        currentUser = user;
    }
}