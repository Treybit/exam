package com.treybit.exam.web.pruefung;

import com.treybit.exam.domain.pruefung.FrageDetails;
import com.treybit.exam.domain.pruefung.Pruefung;
import com.treybit.exam.service.PruefungService;
import com.treybit.exam.service.exception.PruefungNichtGefundenException;
import com.treybit.exam.web.frage.FrageDTO;
import com.treybit.exam.web.frage.FrageForm;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@Controller
public class PruefungController {

    private final PruefungService pruefungService;

    public PruefungController(PruefungService pruefungService) {
        this.pruefungService = pruefungService;
    }

    //Alle Prüfungen ansehen
    @GetMapping("/pruefungen")
    public String uebersichtPruefung(Model model){

        model.addAttribute("pruefungen", pruefungService.findeAllePruefungen());
        return "uebersichtpruefung";
    }

    //Neue Prüfung erstellen mit GET und POST
    @GetMapping("/pruefung/erstellen")
    public String erstellePruefung(Model model){

        model.addAttribute("pruefungForm", new PruefungForm());

        return "erstellepruefung";
    }
    @PostMapping("/pruefung/erstellen")
    public String erstellePruefung(Model model, @Valid PruefungForm pruefungForm, Errors errors){

        if(errors.hasErrors()){
            return "erstellepruefung";
        }
        //Brauche ich das?
        //model.addAttribute("pruefungForm", pruefungForm);

        //Das muss noch verschoben werden, erstmal nur eine Notlösung zum Testen
        Pruefung pruefung = pruefungForm.convertToPruefung(pruefungForm);

        pruefungService.speicherePruefung(pruefung);

        return "redirect:/pruefungen";
    }

    //Prüfung aufrufen mit GET
    @GetMapping("pruefung/{id}")
    public String pruefung(Model model, @PathVariable UUID id) {
        Optional<Pruefung> pruefung = pruefungService.findePruefungMitId(id);

        if(pruefung.isEmpty()){
           throw new PruefungNichtGefundenException();
        }

        model.addAttribute("pruefung", pruefung.get());

        return "pruefung";
    }

    //Prüfung löschen mit GET und POST
    @GetMapping("/pruefung/loeschen/{id}")
    public String loeschePruefung(@PathVariable UUID id, Model model){

        Optional<Pruefung> pruefung = pruefungService.findePruefungMitId(id);

        if(pruefung.isEmpty()){
            throw new PruefungNichtGefundenException();
        }

        model.addAttribute("pruefung", pruefung.get());

        return "loeschepruefung";
    }

    @PostMapping("/pruefung/loeschen/{id}")
    public String loeschePruefung(@PathVariable UUID id) {

        pruefungService.loeschePruefungMitId(id);

        return "redirect:/pruefungen";
    }

    //Fragen
    @GetMapping("/pruefung/{pruefungId}/frage/erstellen")
    public String erstelleFrage(@PathVariable UUID pruefungId, Model model) {

        // Prüfen, ob die Prüfung existiert
        if (pruefungService.findePruefungMitId(pruefungId).isEmpty()) {
            throw new PruefungNichtGefundenException();
        }

        model.addAttribute("pruefungId", pruefungId);
        model.addAttribute("frageForm", new FrageForm());
        return "erstellefrage";
    }

    @PostMapping("/pruefung/{pruefungId}/frage/erstellen")
    public String erstelleFrage(@PathVariable UUID pruefungId,
                                @Valid FrageForm frageForm,
                                Errors errors,
                                Model model) {

        if (errors.hasErrors()) {
            model.addAttribute("pruefungId", pruefungId);
            return "erstellefrage";
        }

        pruefungService.frageHinzufuegen(frageForm.getUeberschrift(), frageForm.getAufgabenstellung(),
                frageForm.getMusterloesung(), frageForm.getPunkte(), pruefungId);

        return "redirect:/pruefung/" + pruefungId;
    }

    //Frage aufrufen
    @GetMapping("/pruefung/{pruefungId}/frage/{frageId}")
    public String frage(Model model, @PathVariable UUID pruefungId, @PathVariable UUID frageId){

        Optional<FrageDetails> frageOptional =
                pruefungService.findeFrageMitId(pruefungId, frageId);

        //Prüfen ob Frage überhaupt existiert
        if (frageOptional.isPresent()) {

            FrageDTO frageDTO = new FrageDTO(frageOptional.get());
            model.addAttribute("frage", frageDTO);

            return "frage";
        }
        else{
            throw new PruefungNichtGefundenException();
        }
    }

    //Frage löschen
    @GetMapping("/pruefung/{pruefungId}/frage/loeschen/{frageId}")
    public String loescheFrage(Model model, @PathVariable UUID pruefungId, @PathVariable UUID frageId){

        Optional<FrageDetails> frageDetails = pruefungService.findeFrageMitId(pruefungId, frageId);
        Optional<Pruefung> pruefung = pruefungService.findePruefungMitId(pruefungId);
        if(frageDetails.isEmpty() || pruefung.isEmpty()){
            return "404";
        }
        model.addAttribute("frage", frageDetails.get());
        model.addAttribute("pruefung", pruefung.get());

        return "loeschefrage";
    }

    @PostMapping("/pruefung/{pruefungId}/frage/loeschen/{frageId}")
    public String loescheFrage(@PathVariable UUID pruefungId, @PathVariable UUID frageId){

        pruefungService.frageEntfernen(pruefungId, frageId);
        return "redirect:/pruefung/" + pruefungId;
    }

}
