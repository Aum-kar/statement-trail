package io.github.aumkar.statementtrail;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Setter
@Getter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Table(
        uniqueConstraints = @UniqueConstraint(
                columnNames = {
                        "date",
                        "valueDate",
                        "description",
                        "deposit",
                        "withdrawal",
                        "balance"
                },
                name = "unique_row_constraint"
        )
)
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

    public Transaction(LocalDate date, LocalDate valueDate, String description, String cheque, BigDecimal deposit, BigDecimal withdrawal, BigDecimal balance) {
        this.date = date;
        this.valueDate = valueDate;
        this.description = description;
        this.cheque = cheque;
        this.deposit = deposit;
        this.withdrawal = withdrawal;
        this.balance = balance;
    }
}
