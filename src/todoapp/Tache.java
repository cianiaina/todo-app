package todoapp;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Tache {
    private int id;
    private String description;
    private LocalDate dateLimite; // Utilisation de LocalDate pour la date
    private String priorite; // Utilisation de l'énumération pour la priorité
    private boolean terminee;

    public Tache(int id, String description, String dateLimite, String priorite, boolean terminee) {
        this.id = id;
        this.description = description;
        this.dateLimite = LocalDate.parse(dateLimite, DateTimeFormatter.ISO_DATE); // Conversion de String à LocalDate
        this.priorite = priorite;
        this.terminee = terminee;
    }

    public int getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public LocalDate getDateLimite() {
        return dateLimite;
    }

    public String getPriorite() {
        return priorite;
    }

    public boolean isTerminee() {
        return terminee;
    }

    public void setTerminee(boolean terminee) {
        this.terminee = terminee;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPriorite(String priorite) {
        this.priorite = priorite;
    }

    @Override
    public String toString() {
        String statut = terminee ? "[FAIT] " : "";
        return statut + description + " | " + dateLimite + " | " + priorite;
    }

    // Enum pour la priorité
    public enum Priorite {
        BASSE, MOYENNE, HAUTE;
    }
}
