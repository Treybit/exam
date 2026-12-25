package com.treybit.exam.web.frage;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class FrageForm {

    @NotBlank(message="Überschrift darf nicht leer sein")
    private String ueberschrift;
    @NotBlank(message="Frage darf nicht leer sein")
    private String aufgabenstellung;
    @NotBlank(message = "Musterlösung darf nicht leer sein")
    private String musterloesung;
    @NotNull(message = "Es müssen Punkte angegeben werden")
    @Positive(message = "Punkte müssen eine positive ganze Zahl sein")
    private int punkte;

    public String getAufgabenstellung() {
        return aufgabenstellung;
    }

    public void setAufgabenstellung(String aufgabenstellung) {
        this.aufgabenstellung = aufgabenstellung;
    }

    public String getMusterloesung() {
        return musterloesung;
    }

    public String getUeberschrift() {
        return ueberschrift;
    }

    public void setUeberschrift(String ueberschrift) {
        this.ueberschrift = ueberschrift;
    }

    public void setMusterloesung(String musterloesung) {
        this.musterloesung = musterloesung;
    }

    public int getPunkte() {
        return punkte;
    }

    public void setPunkte(int punkte) {
        this.punkte = punkte;
    }

}
