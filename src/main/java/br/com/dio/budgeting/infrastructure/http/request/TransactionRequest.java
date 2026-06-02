package br.com.dio.budgeting.infrastructure.http.request;

import br.com.dio.budgeting.application.input.CreateTransactionInput;
import br.com.dio.budgeting.domain.Category;

public record TransactionRequest(String description, Category category, long amount) {
    public CreateTransactionInput toInput() {
        return new CreateTransactionInput(description, amount, category);
    }
}
