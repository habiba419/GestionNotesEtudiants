package com.s4m.poo.basics;

import java.sql.*;
import java.util.ArrayList;

public class Notation {

    private int id;
    private int etudiantId;
    private float note;
    private int coeff;

    // ============================
    // Constructeurs
    // ============================

    // Constructeur utilisé pour créer une nouvelle note
    public Notation(float note, int coeff) {
        this.note = note;
        this.coeff = coeff;
    }

    // Constructeur utilisé quand la note vient de la base
    public Notation(int id, int etudiantId, float note, int coeff) {
        this.id = id;
        this.etudiantId = etudiantId;
        this.note = note;
        this.coeff = coeff;
    }

    // ============================
    //     CRUD : BASE SQL
    // ============================

    // ➤ 1. Récupérer toutes les notes d’un étudiant
    public static Notation[] getByEtudiant(Connection conn, int etuId) throws Exception {
        PreparedStatement ps = conn.prepareStatement(
            "SELECT * FROM notations WHERE etudiant_id = ?"
        );
        ps.setInt(1, etuId);

        ResultSet rs = ps.executeQuery();

        ArrayList<Notation> liste = new ArrayList<>();

        while (rs.next()) {
            liste.add(
                new Notation(
                    rs.getInt("id"),
                    rs.getInt("etudiant_id"),
                    rs.getFloat("note"),
                    rs.getInt("coefficient")
                )
            );
        }

        return liste.toArray(new Notation[0]);
    }

    // ➤ 2. Ajouter une note dans la base
    public void insert(Connection conn, int etuId) throws Exception {
        this.etudiantId = etuId;

        PreparedStatement ps = conn.prepareStatement(
            "INSERT INTO notations(etudiant_id, note, coefficient) VALUES(?, ?, ?)",
            PreparedStatement.RETURN_GENERATED_KEYS
        );

        ps.setInt(1, etudiantId);
        ps.setFloat(2, note);
        ps.setInt(3, coeff);

        ps.executeUpdate();

        ResultSet rs = ps.getGeneratedKeys();
        if (rs.next()) {
            this.id = rs.getInt(1);
        }
    }

    // ➤ 3. Mettre à jour une note existante
    public void update(Connection conn) throws Exception {
        PreparedStatement ps = conn.prepareStatement(
            "UPDATE notations SET note = ?, coefficient = ? WHERE id = ?"
        );

        ps.setFloat(1, note);
        ps.setInt(2, coeff);
        ps.setInt(3, id);

        ps.executeUpdate();
    }

    // ============================
    // Getters
    // ============================

    public float getNote() { return note; }
    public int getCoeff() { return coeff; }

    public int getId() { return id; }
    public int getEtudiantId() { return etudiantId; }

    // ============================
    // Setters
    // ============================

    public void setNote(float note) { this.note = note; }
    public void setCoeff(int coeff) { this.coeff = coeff; }
}

    
    
    

