package org.example.expensetracker.dto;

import java.math.BigDecimal;

public class CategorySpendRow {

    private String categoryName;
    private BigDecimal total;

    // Required for JPQL new projection - must be written manually
    public CategorySpendRow(String categoryName, BigDecimal total) {
        this.categoryName = categoryName;
        this.total = total;
    }

    public String getCategoryName() { return categoryName; }
    public BigDecimal getTotal() { return total; }
}