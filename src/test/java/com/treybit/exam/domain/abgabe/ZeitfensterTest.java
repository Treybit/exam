package com.treybit.exam.domain.abgabe;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class ZeitfensterTest {

    @Test
    @DisplayName("Das Ende darf nicht vor dem Beginn liegen")
    void endeVorBeginn() {
        //Arrange
        LocalDateTime beginn = LocalDateTime.of(2026, 12, 25, 22, 0);
        LocalDateTime ende = LocalDateTime.of(2026, 12, 25, 20, 0);

        //Act
        Throwable exception = null;
        try {
            new Zeitfenster(beginn, ende);
        } catch (IllegalArgumentException e) {
            exception = e;
        }

        //Assert
        assertThat(exception).isNotNull();
    }

    @Test
    @DisplayName("Das Ende darf nicht gleich dem Beginn sein")
    void endeGleichBeginn() {
        // jetzt du
    }

}
