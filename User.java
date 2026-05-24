package com.example.projet_mobile;

import java.util.ArrayList;
import java.util.List;

public class User {
    private String nom;
    private String prenom;
    private int age;
    private String pays;
    private String ville;
    private String username;
    private String password;
    private boolean isAdmin;
    private List<ChocolateRequest> chocolateRequests;

    public User(String nom, String prenom, int age, String pays, String ville, String username, String password, boolean isAdmin) {
        this.nom = nom;
        this.prenom = prenom;
        this.age = age;
        this.pays = pays;
        this.ville = ville;
        this.username = username;
        this.password = password;
        this.isAdmin = isAdmin;
        this.chocolateRequests = new ArrayList<>();
    }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getPays() { return pays; }
    public void setPays(String pays) { this.pays = pays; }

    public String getVille() { return ville; }
    public void setVille(String ville) { this.ville = ville; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public boolean isAdmin() { return isAdmin; }
    public void setAdmin(boolean admin) { isAdmin = admin; }

    public List<ChocolateRequest> getChocolateRequests() { return chocolateRequests; }
    public void addChocolateRequest(ChocolateRequest request) { this.chocolateRequests.add(request); }
}