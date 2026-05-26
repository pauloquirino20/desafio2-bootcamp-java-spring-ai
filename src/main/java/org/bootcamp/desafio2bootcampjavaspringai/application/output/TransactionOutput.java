package org.bootcamp.desafio2bootcampjavaspringai.application.input;

import org.bootcamp.desafio2bootcampjavaspringai.domain.Category;

public record PersistTransactionInput (String description, long amount, Category category){
}
