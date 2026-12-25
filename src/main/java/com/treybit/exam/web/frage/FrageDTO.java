package com.treybit.exam.web.frage;

import com.treybit.exam.domain.pruefung.FrageDetails;

import java.util.UUID;

import static com.treybit.exam.web.markdown.MarkdownToHtml.convertToHtml;

public record FrageDTO(
        UUID id,
        String ueberschrift,
        String aufgabenstellung,
        String musterloesung,
        Integer punkte){

    public FrageDTO(FrageDetails frage) {
        this(
                frage.id(),
                frage.ueberschrift(),
                frage.aufgabenstellung(),
                frage.musterloesung(),
                frage.punkte()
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
        return convertToHtml(musterloesung);
    }

    public String getPunkte(){
        return punkte.toString();
    }



}



