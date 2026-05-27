package org.example.expensetracker.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.example.expensetracker.dto.TransactionForm;
import org.example.expensetracker.entity.Account;
import org.example.expensetracker.entity.Category;
import org.example.expensetracker.entity.Transaction;
import org.example.expensetracker.repository.AccountRepository;
import org.example.expensetracker.repository.CategoryRepository;
import org.example.expensetracker.repository.TransactionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service                    // FIXED - missing
@RequiredArgsConstructor    // FIXED - missing
@Transactional
public class TransactionService {

    private final TransactionRepository transactionRepository;  // FIXED - missing final
    private final CategoryRepository categoryRepository;        // FIXED - missing final
    private final AccountRepository accountRepository;          // FIXED - missing final

    @Transactional(readOnly = true)
    public Transaction findById(Long id) {
        return transactionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Transaction not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<Transaction> findFiltered(LocalDate start, LocalDate end, Long categoryId) {
        if (start == null) {
            start = LocalDate.now().withDayOfMonth(1);
        }
        if (end == null) {
            end = LocalDate.now().withDayOfMonth(LocalDate.now().lengthOfMonth());
        }
        if (categoryId != null) {
            return transactionRepository
                    .findByOccurredOnBetweenAndCategory_IdOrderByOccurredOnDesc(start, end, categoryId);
        } else {
            return transactionRepository
                    .findByOccurredOnBetweenOrderByOccurredOnDesc(start, end);
        }
    }

    public Transaction create(TransactionForm form) {
        Account account = accountRepository.findById(form.getAccountId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Account not found: " + form.getAccountId()));

        Category category = categoryRepository.findById(form.getCategoryId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Category not found: " + form.getCategoryId()));

        Transaction transaction = Transaction.builder()
                .amount(form.getAmount())
                .occurredOn(form.getOccurredOn())   // FIXED - typo occuredOn
                .note(form.getNote())
                .account(account)
                .category(category)
                .build();

        return transactionRepository.save(transaction);
    }

    public Transaction update(Long id, TransactionForm form) {
        Transaction transaction = findById(id);

        Account account = accountRepository.findById(form.getAccountId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Account not found: " + form.getAccountId()));

        Category category = categoryRepository.findById(form.getCategoryId())  // FIXED - missing ()
                .orElseThrow(() -> new EntityNotFoundException(
                        "Category not found: " + form.getCategoryId()));

        transaction.setAmount(form.getAmount());        // FIXED - was setAccount(form.getAmount())
        transaction.setOccurredOn(form.getOccurredOn()); // FIXED - typo occuredOn
        transaction.setNote(form.getNote());
        transaction.setAccount(account);
        transaction.setCategory(category);

        return transactionRepository.save(transaction);
    }

    public void delete(Long id) {                       // FIXED - return type was Transaction
        if (!transactionRepository.existsById(id)) {
            throw new EntityNotFoundException("Transaction not found: " + id);
        }
        transactionRepository.deleteById(id);
    }
}