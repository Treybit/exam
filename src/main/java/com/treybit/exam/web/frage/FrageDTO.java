package com.treybit.exam.web.frage;

import com.treybit.exam.domain.Frage;

import java.util.UUID;

import static com.treybit.exam.web.markdown.MarkdownToHtml.convertToHtml;

public record FrageDTO(
        UUID id,
        String ueberschrift,
        String aufgabenstellung,
        String loesung,
        Integer punkte){

    public FrageDTO(Frage frage) {
        this(
                frage.getId(),
                frage.getUeberschrift(),
                frage.getAufgabenstellung(),
                frage.getLoesung(),
                frage.getPunkte()
        );
    }

    public String getId(){
        return id.toString();
    }

    public String getUeberschrift(){
        return ueberschrift;
    }

    public String getAufgabenstellungHtml(){
        return convertToHtml(aufgabenstellung);
    }

    public String getLoesungHtml(){
        return convertToHtml(loesung);
    }

    public String getPunkte(){
        return punkte.toString();
    }



}



