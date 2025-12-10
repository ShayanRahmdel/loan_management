package org.shrahmdel.loan_managment.transaction.domain;

import jakarta.persistence.*;
import lombok.*;
import org.shrahmdel.loan_managment.loan.domain.Loan;
import org.shrahmdel.loan_managment.transaction.enumrated.TransactionType;

import java.time.LocalDateTime;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY )
    private Long id;

    @ManyToOne
    @JoinColumn
    @NonNull
    private Loan loan;

    private Double amount;
    private LocalDateTime transactionDate;

    @Enumerated(EnumType.STRING)
    private TransactionType transactionType;

}
