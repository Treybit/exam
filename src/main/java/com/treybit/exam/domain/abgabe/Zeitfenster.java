package com.treybit.exam.domain.abgabe;

import java.time.LocalDateTime;

public record Zeitfenster(LocalDateTime beginn, LocalDateTime ende) {

    public Zeitfenster {
        if(beginn == null || ende == null)
        {
            throw new IllegalArgumentException("Start und Ende dürfen nicht null sein.");
        }

        if(!beginn.isBefore(ende))
        {
            throw new IllegalArgumentException("Der Prüfungsstart muss vor dem Prüfungsende liegen.");
        }
    }
}
