package com.customers;

import com.commons.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Customer extends BaseEntity {
    private String name;
    private Long phone;
    private String address;
    @Enumerated(EnumType.STRING)
    private CustomerStatus status;
}
