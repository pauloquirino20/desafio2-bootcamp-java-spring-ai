package org.bootcamp.desafio2bootcampjavaspringai.infrastructure.http.response;

import org.bootcamp.desafio2bootcampjavaspringai.application.output.TransactionOutput;

public record TransationResponse(String id, String category, String description, double amount) {
    public static TransationResponse from(TransactionOutput output) {
        return new TransationResponse(output.id(), output.category(), output.description(), output.value());
    }
}
