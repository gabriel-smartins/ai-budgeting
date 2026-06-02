package br.com.dio.budgeting.application.input;

import br.com.dio.budgeting.domain.Category;
import org.springframework.ai.tool.annotation.ToolParam;

public record CreateTransactionInput(@ToolParam(description = "Descrição do gasto") String description,
                                     @ToolParam(description = "Valor do gasto (em centavos)") long amount,
                                     @ToolParam(description = "Categoria de uma transação") Category category) {
}
