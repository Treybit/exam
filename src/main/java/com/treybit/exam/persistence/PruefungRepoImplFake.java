package com.treybit.exam.persistence;

import com.treybit.exam.domain.Pruefung;
import com.treybit.exam.service.PruefungRepo;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.*;

@Repository
public class PruefungRepoImplFake implements PruefungRepo {

    HashMap<UUID, Pruefung> pruefungMap = new HashMap<>();

    public PruefungRepoImplFake() {

        UUID id = UUID.randomUUID();
        Pruefung testPruefung = new Pruefung(
                id,
                "Discord Moderator – Grundlagen & Community Management",
                "Diese Prüfung testet dein Wissen über die Moderation eines Discord-Servers. "
                        + "Behandelt werden unter anderem Serverregeln, Umgang mit Regelverstößen, "
                        + "Timeouts, Bans, Konfliktmanagement, Community-Pflege und der verantwortungsvolle "
                        + "Umgang mit Moderationsrechten.",
                LocalDateTime.now(),
                "Treybit"
        );

        testPruefung.addFrage(
                UUID.randomUUID(),
                "Welche Aufgaben hat ein Discord-Moderator?",
                """
                ## Aufgaben eines Discord-Moderators
        
                Nenne mindestens **vier Aufgaben**, die ein Moderator
                auf einem Discord-Server übernimmt.
        
                Erkläre kurz, warum diese Aufgaben für eine funktionierende
                Community wichtig sind.
                """,
                """
                ## Musterlösung
        
                Ein Discord-Moderator übernimmt verschiedene Aufgaben:
        
                1. **Regeldurchsetzung:** Achtet darauf, dass Mitglieder die Serverregeln einhalten.
                2. **Konfliktmanagement:** Schlichtet Streitigkeiten zwischen Mitgliedern.
                3. **Inhaltsmoderation:** Entfernt unangemessene Nachrichten und Spam.
                4. **Ansprechpartner:** Unterstützt Mitglieder bei Fragen und Problemen.
                5. **Dokumentation:** Hält Moderationsmaßnahmen nachvollziehbar fest.
        
                Das Ziel ist eine sichere, faire und angenehme Community.
                """,
                5
        );

        testPruefung.addFrage(
                UUID.randomUUID(),
                "Wie gehst du mit einem Streit zwischen Mitgliedern um?",
                """
                ## Situationsbeschreibung
        
                Zwei Mitglieder geraten in einem öffentlichen Textkanal
                aneinander.
        
                Beide beleidigen sich gegenseitig und andere Mitglieder
                mischen sich zunehmend in die Diskussion ein.
        
                **Aufgaben:**
        
                1. Wie reagierst du unmittelbar auf die Situation?
                2. Wie findest du heraus, wer gegen die Serverregeln verstoßen hat?
                3. Welche Moderationsmaßnahmen kommen infrage?
                4. Wie verhinderst du eine erneute Eskalation?
                """,
                """
                ## Musterlösung
        
                **1. Situation beruhigen**
        
                Zunächst sollte die Diskussion unterbrochen werden.
                Bei Bedarf können Nachrichten gelöscht oder Mitglieder
                temporär mit einem Timeout belegt werden.
        
                **2. Sachverhalt prüfen**
        
                Beide Parteien sollten angehört werden.
                Außerdem sollten die Nachrichten und der Gesprächsverlauf
                geprüft werden.
        
                **3. Maßnahmen ergreifen**
        
                Abhängig von der Schwere des Verstoßes können Verwarnungen,
                Timeouts oder bei besonders schweren Fällen Bans ausgesprochen werden.
        
                **4. Eskalation verhindern**
        
                Die Beteiligten sollten an die Serverregeln erinnert werden.
                Moderationsentscheidungen sollten sachlich und nachvollziehbar
                kommuniziert werden.
        
                Wichtig ist, dass ein Moderator **neutral und fair** bleibt.
                """,
                10
        );

        testPruefung.addFrage(
                UUID.randomUUID(),
                "Warum ist der verantwortungsvolle Umgang mit Moderationsrechten wichtig?",
                """
                ## Moderationsrechte
        
                Du bist Moderator auf einem größeren Discord-Server.
        
                Ein guter Freund von dir verstößt wiederholt gegen die Serverregeln.
                Ein anderer Moderator möchte deshalb einen Timeout aussprechen.
        
                Dein Freund bittet dich jedoch, deine Rechte zu nutzen,
                um die Sanktion zu verhindern.
        
                **Aufgaben:**
        
                1. Wie solltest du dich in dieser Situation verhalten?
                2. Warum wäre es problematisch, deinen Freund zu bevorzugen?
                3. Welche Konsequenzen kann der Missbrauch von Moderationsrechten haben?
                """,
                """
                ## Musterlösung
        
                **1. Objektiv handeln**
        
                Die Serverregeln müssen für alle Mitglieder gleichermaßen gelten.
                Persönliche Beziehungen dürfen keine Rolle spielen.
        
                **2. Keine Bevorzugung**
        
                Eine Bevorzugung würde das Vertrauen der Community in das
                Moderationsteam beschädigen und wäre unfair gegenüber anderen Mitgliedern.
        
                **3. Konsequenzen**
        
                Der Missbrauch von Moderationsrechten kann beispielsweise zu
                folgenden Problemen führen:
        
                - Vertrauensverlust innerhalb der Community
                - Konflikte im Moderationsteam
                - Ungerechte Behandlung von Mitgliedern
                - Entzug der Moderationsrechte
        
                **Fazit:** Moderationsrechte sind eine Verantwortung und dürfen
                niemals für persönliche Vorteile eingesetzt werden.
                """,
                10
        );

        pruefungMap.put(id, testPruefung);
    }

    @Override
    public List<Pruefung> findeAllePruefungen() {
        ArrayList allePruefungen = new ArrayList(pruefungMap.values());
        return allePruefungen;
    }

    @Override
    public void speicherePruefung(Pruefung pruefung) {
        pruefungMap.put(pruefung.getId(), pruefung);
    }

    @Override
    public Optional<Pruefung> findePruefungMitId(UUID id) {
        return Optional.ofNullable(pruefungMap.get(id));
    }

    @Override
    public void aktualisierePruefung(Pruefung pruefung) {
        throw new UnsupportedOperationException("Diese Funktion ist noch nicht implementiert.");
    }

    @Override
    public void loeschePruefungMitId(UUID id) {
        System.out.println("Crasht es hier?");
        pruefungMap.remove(id);
    }
}
