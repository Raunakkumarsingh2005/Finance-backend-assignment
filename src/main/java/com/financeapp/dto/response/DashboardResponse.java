package com.financeapp.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Dashboard summary response with financial statistics")
public class DashboardResponse {

    @Schema(description = "Total income amount", example = "5000.00")
    private BigDecimal totalIncome;

    @Schema(description = "Total expenses amount", example = "2500.00")
    private BigDecimal totalExpenses;

    @Schema(description = "Net balance (income - expenses)", example = "2500.00")
    private BigDecimal netBalance;

    @Schema(description = "Category-wise breakdown of amounts")
    private Map<String, BigDecimal> categoryBreakdown;

    @Schema(description = "List of recent transactions")
    private List<TransactionResponse> recentTransactions;

    @Schema(description = "Monthly income trend data")
    private List<MonthlyTrend> monthlyIncomeTrend;

    @Schema(description = "Monthly expense trend data")
    private List<MonthlyTrend> monthlyExpenseTrend;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    @Schema(description = "Monthly trend data point")
    public static class MonthlyTrend {

        @Schema(description = "Month (1-12)", example = "1")
        private int month;

        @Schema(description = "Year", example = "2024")
        private int year;

        @Schema(description = "Total amount for the month", example = "1000.00")
        private BigDecimal total;
    }
}
