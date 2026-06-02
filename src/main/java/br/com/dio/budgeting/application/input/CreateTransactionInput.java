package br.com.dio.budgeting.application.input;

import br.com.dio.budgeting.domain.Category;

public record CreateTransactionInput(String description, long amount, Category category) {
}
