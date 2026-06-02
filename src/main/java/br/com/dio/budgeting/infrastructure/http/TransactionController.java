package br.com.dio.budgeting.infrastructure.http;

import br.com.dio.budgeting.application.CreateTransactionUseCase;
import br.com.dio.budgeting.application.ListTransactionsByCategoryUseCase;
import br.com.dio.budgeting.domain.Category;
import br.com.dio.budgeting.infrastructure.http.request.TransactionRequest;
import br.com.dio.budgeting.infrastructure.http.response.TransactionResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transactions")
public class TransactionController {
    private final CreateTransactionUseCase createTransactionUseCase;
    private final ListTransactionsByCategoryUseCase listTransactionsByCategoryUseCase;

    public TransactionController(CreateTransactionUseCase createTransactionUseCase, ListTransactionsByCategoryUseCase listTransactionsByCategoryUseCase) {
        this.createTransactionUseCase = createTransactionUseCase;
        this.listTransactionsByCategoryUseCase = listTransactionsByCategoryUseCase;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TransactionResponse createTransaction(@RequestBody TransactionRequest request) {
        var transaction = createTransactionUseCase.execute(request.toInput());

        return TransactionResponse.from(transaction);
    }

    @GetMapping("/{category}")
    @ResponseStatus(HttpStatus.OK)
    public List<TransactionResponse> listTransactionsByCategory(@PathVariable Category category) {
        return listTransactionsByCategoryUseCase.execute(category)
                .stream()
                .map(TransactionResponse::from)
                .toList();
    }
}
