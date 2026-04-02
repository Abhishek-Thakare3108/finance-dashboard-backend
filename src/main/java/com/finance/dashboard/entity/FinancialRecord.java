package com.finance.dashboard.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "financial_records")
public class FinancialRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RecordType type;

    @Column(nullable = false)
    private String category;

    @Column(nullable = false)
    private LocalDate transactionDate;

    private String description;

    private String createdBy;

    @Column(nullable = false)
    private Boolean isDeleted = false;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    public enum RecordType { INCOME, EXPENSE }

    public FinancialRecord() {}

    private FinancialRecord(Builder b) {
        this.amount = b.amount;
        this.type = b.type;
        this.category = b.category;
        this.transactionDate = b.transactionDate;
        this.description = b.description;
        this.createdBy = b.createdBy;
        this.isDeleted = b.isDeleted;
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private BigDecimal amount;
        private RecordType type;
        private String category;
        private LocalDate transactionDate;
        private String description;
        private String createdBy;
        private Boolean isDeleted = false;

        public Builder amount(BigDecimal v)           { this.amount = v; return this; }
        public Builder type(RecordType v)             { this.type = v; return this; }
        public Builder category(String v)             { this.category = v; return this; }
        public Builder transactionDate(LocalDate v)   { this.transactionDate = v; return this; }
        public Builder description(String v)          { this.description = v; return this; }
        public Builder createdBy(String v)            { this.createdBy = v; return this; }
        public Builder isDeleted(Boolean v)           { this.isDeleted = v; return this; }
        public FinancialRecord build()                { return new FinancialRecord(this); }
    }

    public Long getId()                        { return id; }
    public BigDecimal getAmount()              { return amount; }
    public RecordType getType()                { return type; }
    public String getCategory()               { return category; }
    public LocalDate getTransactionDate()     { return transactionDate; }
    public String getDescription()            { return description; }
    public String getCreatedBy()              { return createdBy; }
    public Boolean getIsDeleted()             { return isDeleted; }
    public LocalDateTime getCreatedAt()       { return createdAt; }
    public LocalDateTime getUpdatedAt()       { return updatedAt; }

    public void setAmount(BigDecimal v)           { this.amount = v; }
    public void setType(RecordType v)             { this.type = v; }
    public void setCategory(String v)             { this.category = v; }
    public void setTransactionDate(LocalDate v)   { this.transactionDate = v; }
    public void setDescription(String v)          { this.description = v; }
    public void setCreatedBy(String v)            { this.createdBy = v; }
    public void setIsDeleted(Boolean v)           { this.isDeleted = v; }
}
