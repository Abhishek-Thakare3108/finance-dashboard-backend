package com.finance.dashboard.dto;

import com.finance.dashboard.entity.FinancialRecord;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class FinancialRecordDto {

    public static class Request {
        @NotNull @DecimalMin("0.01") private BigDecimal amount;
        @NotNull private FinancialRecord.RecordType type;
        @NotBlank private String category;
        @NotNull private LocalDate transactionDate;
        private String description;

        public BigDecimal getAmount()              { return amount; }
        public FinancialRecord.RecordType getType(){ return type; }
        public String getCategory()               { return category; }
        public LocalDate getTransactionDate()     { return transactionDate; }
        public String getDescription()            { return description; }

        public void setAmount(BigDecimal v)           { this.amount = v; }
        public void setType(FinancialRecord.RecordType v) { this.type = v; }
        public void setCategory(String v)             { this.category = v; }
        public void setTransactionDate(LocalDate v)   { this.transactionDate = v; }
        public void setDescription(String v)          { this.description = v; }
    }

    public static class Response {
        private Long id;
        private BigDecimal amount;
        private FinancialRecord.RecordType type;
        private String category;
        private LocalDate transactionDate;
        private String description;
        private String createdBy;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

        private Response(Builder b) {
            this.id = b.id; this.amount = b.amount; this.type = b.type;
            this.category = b.category; this.transactionDate = b.transactionDate;
            this.description = b.description; this.createdBy = b.createdBy;
            this.createdAt = b.createdAt; this.updatedAt = b.updatedAt;
        }

        public static Builder builder() { return new Builder(); }

        public static class Builder {
            private Long id; private BigDecimal amount; private FinancialRecord.RecordType type;
            private String category; private LocalDate transactionDate; private String description;
            private String createdBy; private LocalDateTime createdAt; private LocalDateTime updatedAt;

            public Builder id(Long v)                          { this.id = v; return this; }
            public Builder amount(BigDecimal v)                { this.amount = v; return this; }
            public Builder type(FinancialRecord.RecordType v)  { this.type = v; return this; }
            public Builder category(String v)                  { this.category = v; return this; }
            public Builder transactionDate(LocalDate v)        { this.transactionDate = v; return this; }
            public Builder description(String v)               { this.description = v; return this; }
            public Builder createdBy(String v)                 { this.createdBy = v; return this; }
            public Builder createdAt(LocalDateTime v)          { this.createdAt = v; return this; }
            public Builder updatedAt(LocalDateTime v)          { this.updatedAt = v; return this; }
            public Response build()                            { return new Response(this); }
        }

        public Long getId()                        { return id; }
        public BigDecimal getAmount()              { return amount; }
        public FinancialRecord.RecordType getType(){ return type; }
        public String getCategory()               { return category; }
        public LocalDate getTransactionDate()     { return transactionDate; }
        public String getDescription()            { return description; }
        public String getCreatedBy()              { return createdBy; }
        public LocalDateTime getCreatedAt()       { return createdAt; }
        public LocalDateTime getUpdatedAt()       { return updatedAt; }
    }
}
