package com.financeapp.dto.response;

import com.financeapp.model.TransactionType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Transaction details response")
public class TransactionResponse {

    @Schema(description = "Transaction ID", example = "1")
    private Long id;

    @Schema(description = "Transaction amount", example = "100.00")
    private BigDecimal amount;

    @Schema(description = "Transaction type", example = "INCOME")
    private TransactionType type;

    @Schema(description = "Transaction category", example = "Salary")
    private String category;

    @Schema(description = "Transaction date", example = "2024-01-15")
    private LocalDate date;

    @Schema(description = "Additional notes", example = "Monthly salary")
    private String notes;

    @Schema(description = "Username of the creator", example = "john_doe")
    private String createdByUsername;

    @Schema(description = "Creation timestamp")
    private LocalDateTime createdAt;

    @Schema(description = "Last update timestamp")
    private LocalDateTime updatedAt;
}
