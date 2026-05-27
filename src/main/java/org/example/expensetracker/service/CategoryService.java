package org.example.expensetracker.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.example.expensetracker.dto.CategoryForm;
import org.example.expensetracker.entity.Category;
import org.example.expensetracker.entity.CategoryType;
import org.example.expensetracker.repository.CategoryRepository;
import org.example.expensetracker.repository.TransactionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service                    // FIXED - missing
@RequiredArgsConstructor    // FIXED - missing, needed for constructor injection
@Transactional
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final TransactionRepository transactionRepository;

    @Transactional(readOnly = true)
    public List<Category> findAll() {
        return categoryRepository.findAllByOrderByNameAsc();
    }

    @Transactional(readOnly = true)
    public Category findById(Long id) {
        return categoryRepository.findById(id)  // FIXED - removed semicolon in middle
                .orElseThrow(() -> new EntityNotFoundException("Category not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<Category> findByType(CategoryType type) {
        return categoryRepository.findByType(type);
    }

    public Category create(CategoryForm form) {  // FIXED - removed @Transactional(readOnly=true)
        Category category = Category.builder()
                .name(form.getName().trim())
                .type(form.getType())
                .build();
        return categoryRepository.save(category);
    }

    public Category update(Long id, CategoryForm form) {  // FIXED - removed readOnly
        Category category = findById(id);
        category.setName(form.getName().trim());
        category.setType(form.getType());
        return categoryRepository.save(category);
    }

    public void delete(Long id) {               // FIXED - entire method was missing
        if (!categoryRepository.existsById(id)) {
            throw new EntityNotFoundException("Category not found: " + id);
        }
        long count = transactionRepository.countByCategory_Id(id);
        if (count > 0) {
            throw new IllegalStateException(
                    "Cannot delete category — it has " + count + " transaction(s) linked to it."
            );
        }
        categoryRepository.deleteById(id);
    }
}