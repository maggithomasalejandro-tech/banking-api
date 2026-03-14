package com.ThomasMaggi.banking_api.dto;

import java.math.BigDecimal;

public class AccountDTO {

    private Long id;
    private String accountNumber;
    private BigDecimal balance;
    private Long userId;

    public AccountDTO() {}

    public AccountDTO(Long id, String accountNumber, BigDecimal balance, Long userId) {
        this.id = id;
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.userId = userId;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }

    public BigDecimal getBalance() { return balance; }
    public void setBalance(BigDecimal balance) { this.balance = balance; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
}
