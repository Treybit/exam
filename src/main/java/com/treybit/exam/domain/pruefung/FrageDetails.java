package com.treybit.exam.domain.pruefung;

import java.util.UUID;

public record FrageDetails(UUID id, String ueberschrift, String aufgabenstellung, String musterloesung, int punkte) {

}
