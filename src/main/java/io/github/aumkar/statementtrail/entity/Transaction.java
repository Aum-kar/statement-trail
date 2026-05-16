package io.github.aumkar.statementtrail.entity;

import io.github.aumkar.statementtrail.util.HashUtil;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Setter
@Getter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate date;
    private LocalDate valueDate;
    private String description;
    private String cheque;
    private BigDecimal deposit = BigDecimal.ZERO;
    private BigDecimal withdrawal = BigDecimal.ZERO;
    private BigDecimal balance = BigDecimal.ZERO;
    private String normalizedDescription;
    private String hashedRow;

    @ManyToOne
    @JoinColumn(name = "uploaded_document_id")
    private UploadedDocument uploadedDocument;

    public Transaction(LocalDate date, LocalDate valueDate, String description,
                       String cheque, BigDecimal deposit, BigDecimal withdrawal, BigDecimal balance) {
        this.date = date;
        this.valueDate = valueDate;
        this.description = description;
        this.cheque = cheque;
        this.deposit = deposit;
        this.withdrawal = withdrawal;
        this.balance = balance;
    }

    @PrePersist
    @PreUpdate
    public void normalizeDescription() {
        if(this.description != null) {
            this.normalizedDescription = this.description
                    .toLowerCase()
                    .replaceAll("\\s+", "")
                    .replaceAll("[^a-z0-9]", "");
        }

        this.hashedRow = HashUtil.hashTransactionRow(
                this.date, this.valueDate, this.normalizedDescription, this.withdrawal, this.balance, this.deposit, this.cheque
        );
    }
}
