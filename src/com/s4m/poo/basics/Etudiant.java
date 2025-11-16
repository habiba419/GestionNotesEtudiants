package com.s4m.poo.basics;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Etudiant {

    private int id;
    private String nom;
    private float moyenne;
    private String avis;
    private Notation[] notes;

    // Constructeur utilisé pour créer un nouvel étudiant
    public Etudiant(String nom, Notation[] notes) {
        this.nom = nom;
        this.notes = notes;
    }

    // Constructeur utilisé lors de la récupération depuis la base
    public Etudiant(int id, String nom, float moyenne, String avis) {
        this.id = id;
        this.nom = nom;
        this.moyenne = moyenne;
        this.avis = avis;
    }

    // ================================
    //      CRUD : BASE DE DONNÉES
    // ================================

    // ➤ 1. Ajouter dans la base
    public void insert(Connection conn) throws Exception {
        PreparedStatement ps = conn.prepareStatement(
            "INSERT INTO etudiants(nom, moyenne, avis) VALUES (?, ?, ?)",
            PreparedStatement.RETURN_GENERATED_KEYS
        );

        ps.setString(1, nom);
        ps.setFloat(2, moyenne);
        ps.setString(3, avis);

        ps.executeUpdate();

        // Récupérer l’ID généré automatiquement
        ResultSet rs = ps.getGeneratedKeys();
        if (rs.next()) {
            this.id = rs.getInt(1);
        }
    }

    // ➤ 2. Récupérer un étudiant via son ID
    public static Etudiant getById(Connection conn, int id) throws Exception {
        PreparedStatement ps = conn.prepareStatement(
            "SELECT * FROM etudiants WHERE id = ?"
        );
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return new Etudiant(
                rs.getInt("id"),
                rs.getString("nom"),
                rs.getFloat("moyenne"),
                rs.getString("avis")
            );
        }

        return null;
    }

    // ➤ 3. Mettre à jour un étudiant
    public void update(Connection conn) throws Exception {
        PreparedStatement ps = conn.prepareStatement(
            "UPDATE etudiants SET nom = ?, moyenne = ?, avis = ? WHERE id = ?"
        );

        ps.setString(1, nom);
        ps.setFloat(2, moyenne);
        ps.setString(3, avis);
        ps.setInt(4, id);

        ps.executeUpdate();
    }

    // ================================
    //      MÉTHODES MÉTIER
    // ================================

    public void calculMoyenne() {
        float somme = 0;
        int total = 0;
        for (Notation n : notes) {
            somme += n.getNote() * n.getCoeff();
            total += n.getCoeff();
        }
        this.moyenne = somme / total;
    }

    public void avis(double seuil) {
        this.avis = (moyenne >= seuil) ? "Admis" : "Refusé";
    }

    // Getters

    public int getId() { return id; }
    public String getNom() { return nom; }
    public float getMoyenne() { return moyenne; }
    public String getAvis() { return avis; }
    public Notation[] getNotes() { return notes; }

    // Setters

    public void setNom(String nom) { this.nom = nom; }
    public void setMoyenne(float moyenne) { this.moyenne = moyenne; }
    public void setAvis(String avis) { this.avis = avis; }
}
