package org.example.expensetracker.repository;

import org.example.expensetracker.dto.CategorySpendRow;
import org.example.expensetracker.entity.Transaction;
import org.springframework.data.domain.Pageable;        // FIXED - wrong import
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findByOccurredOnBetweenOrderByOccurredOnDesc(
            LocalDate start, LocalDate end);

    List<Transaction> findByOccurredOnBetweenAndCategory_IdOrderByOccurredOnDesc(
            LocalDate start, LocalDate end, Long categoryId);

    // FIXED - occurredOn not occurRedOn
    List<Transaction> findTop10ByOrderByOccurredOnDescIdDesc();

    long countByCategory_Id(Long categoryId);

    // FIXED - missing space after Transaction t, fixed field name occurredOn
    @Query("SELECT SUM(t.amount) FROM Transaction t " +
            "JOIN t.category c " +
            "WHERE c.type = 'EXPENSE' " +
            "AND t.occurredOn BETWEEN :start AND :end")
    BigDecimal sumExpensesBetween(
            @Param("start") LocalDate start,
            @Param("end") LocalDate end);

    // FIXED - FROM Transaction not TRANSACTION, missing spaces, fixed field name
    @Query("SELECT new org.example.expensetracker.dto.CategorySpendRow(c.name, SUM(t.amount)) " +
            "FROM Transaction t " +
            "JOIN t.category c " +
            "WHERE c.type = 'EXPENSE' " +
            "AND t.occurredOn BETWEEN :start AND :end " +
            "GROUP BY c.name " +
            "ORDER BY SUM(t.amount) DESC")
    List<CategorySpendRow> topExpenseCategoriesBetween(
            @Param("start") LocalDate start,
            @Param("end") LocalDate end,
            Pageable pageable);
}