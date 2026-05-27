package org.example.expensetracker.service;

import lombok.RequiredArgsConstructor;
import org.example.expensetracker.dto.CategorySpendRow;
import org.example.expensetracker.dto.DashboardData;
import org.example.expensetracker.entity.Transaction;
import org.example.expensetracker.repository.TransactionRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class DashboardService {

    private final TransactionRepository transactionRepository;

    public DashboardData currentMonth() {
        LocalDate today = LocalDate.now();
        LocalDate start = today.withDayOfMonth(1);
        LocalDate end   = today.withDayOfMonth(today.lengthOfMonth());

        BigDecimal total = transactionRepository.sumExpensesBetween(start, end);
        if (total == null) total = BigDecimal.ZERO;

        List<CategorySpendRow> topCategories =
                transactionRepository.topExpenseCategoriesBetween(
                        start, end, PageRequest.of(0, 5));

        List<Transaction> recent =
                transactionRepository.findTop10ByOrderByOccurredOnDescIdDesc();

        return new DashboardData(start, end, total, topCategories, recent);
    }
}