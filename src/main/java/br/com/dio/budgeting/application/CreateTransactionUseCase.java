package br.com.dio.budgeting.application;

import br.com.dio.budgeting.application.input.CreateTransactionInput;
import br.com.dio.budgeting.application.output.TransactionOutput;
import br.com.dio.budgeting.domain.Transaction;
import br.com.dio.budgeting.domain.TransactionRepository;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

@Service
public class CreateTransactionUseCase {
    private final TransactionRepository repository;

    public CreateTransactionUseCase(TransactionRepository repository) {
        this.repository = repository;
    }

    @Tool(name = "create-transaction", description = "Persiste uma nova transação financeira")
    public TransactionOutput execute(CreateTransactionInput input) {
        var transaction = repository.save(new Transaction(input.description(), input.amount(), input.category()));

        return TransactionOutput.from(transaction);
    }
}
