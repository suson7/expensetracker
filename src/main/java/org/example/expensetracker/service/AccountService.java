package org.example.expensetracker.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.example.expensetracker.dto.AccountForm;
import org.example.expensetracker.entity.Account;
import org.example.expensetracker.repository.AccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class AccountService {

    private final AccountRepository accountRepository;

    @Transactional(readOnly = true)
    public List<Account> findAll() {
        return accountRepository.findAllByOrderByNameAsc(); // FIXED - missing By
    }

    @Transactional(readOnly = true)
    public Account findById(Long id) {          // FIXED - was findByType, wrong return type
        return accountRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Account not found: " + id));
    }

    public Account create(AccountForm form) {   // FIXED - return type was List<Account>
        Account account = Account.builder()
                .name(form.getName().trim())
                .type(form.getType())
                .openingBalance(form.getOpeningBalance())
                .build();
        return accountRepository.save(account);
    }

    public Account update(Long id, AccountForm form) {
        Account account = findById(id);
        account.setName(form.getName().trim());
        account.setType(form.getType());
        account.setOpeningBalance(form.getOpeningBalance()); // FIXED - missing ()
        return accountRepository.save(account);
    }

    public void delete(Long id) {
        if (!accountRepository.existsById(id)) {
            throw new EntityNotFoundException("Account not found: " + id);
        }
        accountRepository.deleteById(id);
    }
}