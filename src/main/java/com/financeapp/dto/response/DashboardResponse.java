package com.financeapp.dto.response;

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
public class DashboardResponse {

    private BigDecimal totalIncome;
    private BigDecimal totalExpenses;
    private BigDecimal netBalance;

    // category -> total amount
    private Map<String, BigDecimal> categoryBreakdown;

    // recent activity
    private List<TransactionResponse> recentTransactions;

    // month wise income/expense trend
    private List<MonthlyTrend> monthlyIncomeTrend;
    private List<MonthlyTrend> monthlyExpenseTrend;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class MonthlyTrend {
        private int month;
        private int year;
        private BigDecimal total;
    }
}
