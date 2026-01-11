 package TP4ex3;
import java.util.List;

public class Etudiant {
    private String nom;
    private double moyenne;
    private List<Integer> notes;

    public Etudiant(String nom, double moyenne) {
        this.nom = nom;
        this.moyenne = moyenne;
    }

    public Etudiant(String nom, double moyenne, List<Integer> notes) {
        this.nom = nom;
        this.moyenne = moyenne;
        this.notes = notes;
    }

    public String getNom() {
        return nom;
    }

    public double getMoyenne() {
        return moyenne;
    }

    public List<Integer> getNotes() {
        return notes;
    }

    public String getMention() {
        if (moyenne >= 16) return "TB";
        if (moyenne >= 14) return "B";
        if (moyenne >= 12) return "AB";
        if (moyenne >= 10) return "P";
        return "AJ";
    }
}
