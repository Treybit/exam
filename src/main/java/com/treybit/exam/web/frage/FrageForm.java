package com.treybit.exam.web.frage;

import com.treybit.exam.domain.Pruefung;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.util.Optional;
import java.util.UUID;

public class FrageForm {

    @NotBlank(message="Überschrift darf nicht leer sein")
    private String ueberschrift;
    @NotBlank(message="Frage darf nicht leer sein")
    private String aufgabenstellung;
    @NotBlank(message = "Musterlösung darf nicht leer sein")
    private String loesung;
    @NotNull(message = "Es müssen Punkte angegeben werden")
    @Positive(message = "Punkte müssen eine positive ganze Zahl sein")
    private int punkte;

    public String getAufgabenstellung() {
        return aufgabenstellung;
    }

    public void setAufgabenstellung(String aufgabenstellung) {
        this.aufgabenstellung = aufgabenstellung;
    }

    public String getLoesung() {
        return loesung;
    }

    public String getUeberschrift() {
        return ueberschrift;
    }

    public void setUeberschrift(String ueberschrift) {
        this.ueberschrift = ueberschrift;
    }

    public void setLoesung(String loesung) {
        this.loesung = loesung;
    }

    public int getPunkte() {
        return punkte;
    }

    public void setPunkte(int punkte) {
        this.punkte = punkte;
    }

}
