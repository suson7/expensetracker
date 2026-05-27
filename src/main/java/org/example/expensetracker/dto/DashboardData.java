package org.example.expensetracker.dto;

import org.example.expensetracker.entity.Transaction;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class DashboardData {

    private LocalDate start;
    private LocalDate end;
    private BigDecimal total;
    private List<CategorySpendRow> topCategories;
    private List<Transaction> recent;

    public DashboardData(LocalDate start, LocalDate end,
                         BigDecimal total,
                         List<CategorySpendRow> topCategories,
                         List<Transaction> recent) {
        this.start = start;
        this.end = end;
        this.total = total;
        this.topCategories = topCategories;
        this.recent = recent;
    }

    public LocalDate getStart() { return start; }
    public LocalDate getEnd() { return end; }
    public BigDecimal getTotal() { return total; }
    public List<CategorySpendRow> getTopCategories() { return topCategories; }
    public List<Transaction> getRecent() { return recent; }
}