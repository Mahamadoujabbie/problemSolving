package com.accounts;

import com.commons.BaseEntity;
import com.customers.Customer;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class Account extends BaseEntity {
    @ManyToOne
    @JoinColumn(nullable = false)
    private Customer customer;
    private Long accountNumber;
    @Enumerated(EnumType.STRING)
    private AccountTypes type;
    private LocalDateTime updatedAt;
    private Double balance;
}
