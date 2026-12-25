package com.treybit.exam.service;

import com.treybit.exam.domain.pruefung.FrageDetails;
import com.treybit.exam.domain.pruefung.Pruefung;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Optional;
import java.util.UUID;

@Service
public class PruefungService {

    private final PruefungRepo pruefungRepo;

    public PruefungService(PruefungRepo pruefungRepo) {
        this.pruefungRepo = pruefungRepo;
    }

    public ArrayList<Pruefung> findeAllePruefungen(){
        return (ArrayList<Pruefung>) pruefungRepo.findeAllePruefungen();
    }

    public void speicherePruefung(Pruefung pruefung){
        pruefungRepo.speicherePruefung(pruefung);
    }

    public void loeschePruefungMitId(UUID id) {

        pruefungRepo.loeschePruefungMitId(id);
    }

    public Optional<Pruefung> findePruefungMitId(UUID id){
        return pruefungRepo.findePruefungMitId(id);
    }

    public void frageHinzufuegen(String ueberschrift, String aufgabenstellung,
                                 String musterloesung, int punkte, UUID pruefungsId){

        Optional<Pruefung> pruefung = findePruefungMitId(pruefungsId);
        if(pruefung.isEmpty()){
            //Wenn keine Pürfung dazu existiert erstmal ignorieren. Hier muss später irgendwie eine Exception fliegen
            return;
        }
        pruefung.get().addFrage(UUID.randomUUID(),
                ueberschrift,
                aufgabenstellung,
                musterloesung,
                punkte);
    }

    public void frageEntfernen(UUID pruefungsId, UUID frageId){

        Optional<Pruefung> pruefung = findePruefungMitId(pruefungsId);
        if(pruefung.isEmpty()){
            //Wenn keine Pürfung dazu existiert erstmal ignorieren. Hier muss später irgendwie eine Exception fliegen
            return;
        }
        pruefung.get().removeFrage(frageId);
    }

    public Optional<FrageDetails> findeFrageMitId(UUID pruefungsId, UUID frageId) {
        return pruefungRepo.findePruefungMitId(pruefungsId)
                .flatMap(p -> p.findeFrage(frageId));
    }


}
