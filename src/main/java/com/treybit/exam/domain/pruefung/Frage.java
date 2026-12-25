package com.treybit.exam.domain.pruefung;

import java.util.Objects;
import java.util.UUID;

//Entität
class Frage {
    private UUID id;
    private String ueberschrift;
    private String aufgabenstellung;
    private String musterloesung;
    private int punkte;

    public Frage(UUID id, String ueberschrift, String aufgabenstellung, String musterloesung, int punkte) {

        this.id = id;
        this.ueberschrift = ueberschrift;
        this.aufgabenstellung = aufgabenstellung;
        this.musterloesung = musterloesung;
        this.punkte = punkte;
    }

    //Nur über Prüfung aufrufbar
    UUID id() {
        return id;
    }

    //Kopie der Frage Details
    FrageDetails details() {
        return new FrageDetails(id, ueberschrift,
                aufgabenstellung, musterloesung, punkte);
    }

    @Override
    public String toString() {
        return "Frage{" +
                "id=" + id +
                ", ueberschrift='" + ueberschrift + '\'' +
                ", aufgabenstellung='" + aufgabenstellung + '\'' +
                ", loesung='" + musterloesung + '\'' +
                ", punkte=" + punkte +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        return id.equals(((Frage) o).id);
    }

    @Override
    public int hashCode() { return Objects.hash(id); }
}
