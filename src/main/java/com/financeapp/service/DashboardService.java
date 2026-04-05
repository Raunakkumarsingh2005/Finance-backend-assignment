package com.financeapp.service;

import com.financeapp.dto.response.DashboardResponse;
import com.financeapp.dto.response.TransactionResponse;
import com.financeapp.model.TransactionType;
import com.financeapp.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final TransactionRepository transactionRepository;
    private final TransactionService transactionService;

    public DashboardResponse getSummary() {
        BigDecimal totalIncome = transactionRepository.getTotalIncome();
        BigDecimal totalExpenses = transactionRepository.getTotalExpenses();
        BigDecimal netBalance = totalIncome.subtract(totalExpenses);

        // category breakdown
        List<Object[]> categoryResults = transactionRepository.getCategoryWiseTotals();
        Map<String, BigDecimal> categoryBreakdown = new HashMap<>();
        for (Object[] row : categoryResults) {
            String category = (String) row[0];
            BigDecimal total = (BigDecimal) row[1];
            categoryBreakdown.put(category, total);
        }

        // recent 10 transactions
        List<TransactionResponse> recentTransactions = transactionRepository
                .findTop10ByDeletedFalseOrderByCreatedAtDesc()
                .stream()
                .map(transactionService::toResponse)
                .collect(Collectors.toList());

        // monthly trends
        List<DashboardResponse.MonthlyTrend> incomeTrend = buildMonthlyTrend(TransactionType.INCOME);
        List<DashboardResponse.MonthlyTrend> expenseTrend = buildMonthlyTrend(TransactionType.EXPENSE);

        return DashboardResponse.builder()
                .totalIncome(totalIncome)
                .totalExpenses(totalExpenses)
                .netBalance(netBalance)
                .categoryBreakdown(categoryBreakdown)
                .recentTransactions(recentTransactions)
                .monthlyIncomeTrend(incomeTrend)
                .monthlyExpenseTrend(expenseTrend)
                .build();
    }

    private List<DashboardResponse.MonthlyTrend> buildMonthlyTrend(TransactionType type) {
        return transactionRepository.getMonthlyTrend(type)
                .stream()
                .map(row -> DashboardResponse.MonthlyTrend.builder()
                        .month(((Number) row[0]).intValue())
                        .year(((Number) row[1]).intValue())
                        .total((BigDecimal) row[2])
                        .build())
                .collect(Collectors.toList());
    }
}
