package org.example.expensetracker.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.expensetracker.entity.AccountType;

import java.math.BigDecimal;
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor      // ← generates AccountForm()
public class AccountForm {
    private Long id;
    @NotBlank
    @Size(max = 100)
    private String name;
    @NotNull
    private AccountType type;
    @NotNull
    @DecimalMin("0.00")
    private BigDecimal openingBalance;




}
