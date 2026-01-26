package com.transactions;

import com.accounts.Account;
import com.commons.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Transaction extends BaseEntity {
    @Enumerated(EnumType.STRING)
    private  TransactionType type;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(nullable = false)
    private Account account;
    private  Double amount;
}
