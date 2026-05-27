package org.example.expensetracker.repository;

import org.example.expensetracker.entity.Account;
import org.example.expensetracker.entity.Category;
import org.example.expensetracker.entity.CategoryType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    List<Category> findAllByOrderByNameAsc();
    List<Category> findByType(CategoryType type);

}
