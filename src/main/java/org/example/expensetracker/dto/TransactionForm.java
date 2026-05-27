package org.example.expensetracker.dto;


import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TransactionForm {
    private Long id;
    @NotNull
    @DecimalMin(value="0.01")
    private BigDecimal amount;

    @NotNull
    @PastOrPresent
    private LocalDate occurredOn;

    @Size(max = 255)
    private String note;

    @NotNull
    private Long accountId;


    @NotNull
    private Long categoryId;


}
