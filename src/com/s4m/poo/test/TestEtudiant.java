package com.s4m.poo.test;

import java.sql.Connection;
import java.sql.DriverManager;

import com.s4m.poo.basics.Etudiant;
import com.s4m.poo.basics.Notation;

public class TestEtudiant {

    public static void run() {
        try {

            // ---------------------------------
            // 1) Connexion à la base MySQL
            // ---------------------------------
            Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/gestionnotation",
                "root",
                ""
            );

            System.out.println("Connexion OK !");

            // ---------------------------------
            // 2) Création des notes
            // ---------------------------------
            Notation[] notes = {
                new Notation(14, 2),
                new Notation(10, 1),
                new Notation(16, 3)
            };

            // ---------------------------------
            // 3) Création d'un étudiant
            // ---------------------------------
            Etudiant e = new Etudiant("Alice", notes);

            // Calcul de la moyenne et avis
            e.calculMoyenne();
            e.avis(12.0);

            // ---------------------------------
            // 4) Ajout dans la base
            // ---------------------------------
            e.insert(conn);
            System.out.println("Étudiant inséré avec ID : " + e.getId());

            // ---------------------------------
            // 5) Ajout des notes dans la base
            // ---------------------------------
            for (Notation n : notes) {
                n.insert(conn, e.getId());
            }

            // ---------------------------------
            // 6) Récupération depuis la base
            // ---------------------------------
            Etudiant e2 = Etudiant.getById(conn, e.getId());
            System.out.println("\n--- Étudiant récupéré depuis SQL ---");
            System.out.println("ID : " + e2.getId());
            System.out.println("Nom : " + e2.getNom());
            System.out.println("Moyenne : " + e2.getMoyenne());
            System.out.println("Avis : " + e2.getAvis());

            // Récupération de ses notes également
            Notation[] notesSQL = Notation.getByEtudiant(conn, e2.getId());
            System.out.println("\nNotes (depuis SQL) :");
            for (Notation n : notesSQL) {
                System.out.println("- " + n.getNote() + " (coeff " + n.getCoeff() + ")");
            }

            conn.close();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}





