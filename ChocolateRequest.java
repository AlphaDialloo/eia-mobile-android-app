package com.example.projet_mobile;

public class ChocolateRequest {

    private String type;
    private String nom;
    private String description;
    private double prix;

    public ChocolateRequest(String type, String nom, String description, double prix) {
        this.type = type;
        this.nom = nom;
        this.description = description;
        this.prix = prix;
    }

    public String getType() {
        return type;
    }

    public String getNom() {
        return nom;
    }

    public String getDescription() {
        return description;
    }

    public double getPrix() {
        return prix;
    }

    @Override
    public String toString() {
        return nom + " (" + type + ") - " + prix + "$";
    }
}