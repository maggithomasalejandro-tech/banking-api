package com.ThomasMaggi.banking_api.service;

import com.ThomasMaggi.banking_api.dto.AccountDTO;
import com.ThomasMaggi.banking_api.entity.Account;
import com.ThomasMaggi.banking_api.entity.Transaction;
import com.ThomasMaggi.banking_api.repository.AccountRepository;
import com.ThomasMaggi.banking_api.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class AccountService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    public AccountService(AccountRepository accountRepository, TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    private AccountDTO toDTO(Account account) {
        return new AccountDTO(
                account.getId(),
                account.getAccountNumber(),
                account.getBalance(),
                account.getUser().getId()
        );
    }

    public AccountDTO createAccount(Account account) {
        account.setAccountNumber(UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        account.setBalance(BigDecimal.ZERO);
        return toDTO(accountRepository.save(account));
    }

    public AccountDTO getAccountById(Long id) {
        return toDTO(accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cuenta no encontrada")));
    }

    public List<AccountDTO> getAccountsByUserId(Long userId) {
        return accountRepository.findByUserId(userId)
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public AccountDTO deposit(Long accountId, BigDecimal amount) {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Cuenta no encontrada"));
        account.setBalance(account.getBalance().add(amount));

        Transaction transaction = new Transaction();
        transaction.setAmount(amount);
        transaction.setType(Transaction.TransactionType.DEPOSIT);
        transaction.setAccount(account);
        transaction.setDescription("Depósito");
        transactionRepository.save(transaction);

        return toDTO(accountRepository.save(account));
    }

    public AccountDTO withdraw(Long accountId, BigDecimal amount) {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Cuenta no encontrada"));
        if (account.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("Saldo insuficiente");
        }
        account.setBalance(account.getBalance().subtract(amount));

        Transaction transaction = new Transaction();
        transaction.setAmount(amount);
        transaction.setType(Transaction.TransactionType.WITHDRAWAL);
        transaction.setAccount(account);
        transaction.setDescription("Retiro");
        transactionRepository.save(transaction);

        return toDTO(accountRepository.save(account));
    }

    public List<Transaction> getTransactionsByAccountId(Long accountId) {
        return transactionRepository.findByAccountId(accountId);
    }
}
