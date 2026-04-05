package com.financeapp.repository;

import com.financeapp.model.Transaction;
import com.financeapp.model.TransactionType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    // only get non-deleted records
    Page<Transaction> findByDeletedFalse(Pageable pageable);

    // filter by type
    Page<Transaction> findByTypeAndDeletedFalse(TransactionType type, Pageable pageable);

    // filter by category
    Page<Transaction> findByCategoryIgnoreCaseAndDeletedFalse(String category, Pageable pageable);

    // filter by date range
    Page<Transaction> findByDateBetweenAndDeletedFalse(LocalDate startDate, LocalDate endDate, Pageable pageable);

    // filter by type and date range
    Page<Transaction> findByTypeAndDateBetweenAndDeletedFalse(TransactionType type, LocalDate startDate, LocalDate endDate, Pageable pageable);

    // for dashboard - total income
    @Query("SELECT COALESCE(SUM(t.amount), 0) FROM Transaction t WHERE t.type = 'INCOME' AND t.deleted = false")
    BigDecimal getTotalIncome();

    // for dashboard - total expenses
    @Query("SELECT COALESCE(SUM(t.amount), 0) FROM Transaction t WHERE t.type = 'EXPENSE' AND t.deleted = false")
    BigDecimal getTotalExpenses();

    // category wise breakdown
    @Query("SELECT t.category, SUM(t.amount) FROM Transaction t WHERE t.deleted = false GROUP BY t.category")
    List<Object[]> getCategoryWiseTotals();

    // monthly trend - grouped by month and year
    @Query(value = "SELECT EXTRACT(MONTH FROM t.date) as month, EXTRACT(YEAR FROM t.date) as year, SUM(t.amount) as total " +
            "FROM transactions t WHERE t.type = :#{#type.name()} AND t.is_deleted = false " +
            "GROUP BY EXTRACT(YEAR FROM t.date), EXTRACT(MONTH FROM t.date) " +
            "ORDER BY EXTRACT(YEAR FROM t.date), EXTRACT(MONTH FROM t.date)", nativeQuery = true)
    List<Object[]> getMonthlyTrend(@Param("type") TransactionType type);

    // recent 10 transactions
    List<Transaction> findTop10ByDeletedFalseOrderByCreatedAtDesc();

    // find by id but only if not deleted
    Optional<Transaction> findByIdAndDeletedFalse(Long id);
}
