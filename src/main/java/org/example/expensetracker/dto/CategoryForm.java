package org.example.expensetracker.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.expensetracker.entity.CategoryType;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CategoryForm {
    private Long id;
    @NotBlank
    @Size(max = 80)
    private String name;
    @NotNull
    private CategoryType type;
}
