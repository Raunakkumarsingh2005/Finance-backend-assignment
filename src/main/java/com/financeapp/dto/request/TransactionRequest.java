package com.financeapp.dto.request;

import com.financeapp.model.TransactionType;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Schema(description = "Transaction creation/update request")
public class TransactionRequest {

    @NotNull(message = "Amount is required")
    @DecimalMin(value = "0.01", message = "Amount must be greater than 0")
    @Schema(description = "Transaction amount", example = "100.00", requiredMode = Schema.RequiredMode.REQUIRED)
    private BigDecimal amount;

    @NotNull(message = "Type is required (INCOME or EXPENSE)")
    @Schema(description = "Transaction type (INCOME or EXPENSE)", example = "INCOME", requiredMode = Schema.RequiredMode.REQUIRED)
    private TransactionType type;

    @NotBlank(message = "Category is required")
    @Schema(description = "Transaction category", example = "Salary", requiredMode = Schema.RequiredMode.REQUIRED)
    private String category;

    @NotNull(message = "Date is required")
    @Schema(description = "Transaction date (YYYY-MM-DD)", example = "2024-01-15", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDate date;

    @Schema(description = "Additional notes", example = "Monthly salary payment")
    private String notes;
}
