package com.bank.accountservice.accountservice.modals;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "AccountLimits")
public class AccountLimits {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @ManyToOne
    @JoinColumn(name = "accountId",nullable = false)
    private Accounts accountsId;
    @Column(name = "limit_type", nullable = false)
    private String limitType;

    @Column(name = "limit_value", nullable = false)
    private BigDecimal limitValue;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Accounts getAccountsId() {
        return accountsId;
    }

    public void setAccountsId(Accounts accountsId) {
        this.accountsId = accountsId;
    }

    public String getLimitType() {
        return limitType;
    }

    public void setLimitType(String limitType) {
        this.limitType = limitType;
    }

    public BigDecimal getLimitValue() {
        return limitValue;
    }

    public void setLimitValue(BigDecimal limitValue) {
        this.limitValue = limitValue;
    }
}
