package org.shrahmdel.loan_managment.loan.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.shrahmdel.loan_managment.loan.enumrated.LoanType;
import org.shrahmdel.loan_managment.loan.enumrated.RequestStatus;

import java.time.LocalDateTime;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class LoanRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Account account;

    private Long requestedAmount;

    @Enumerated(EnumType.STRING)
    private LoanType loanType;

    private LocalDateTime requestDate;

    @Enumerated(EnumType.STRING)
    private RequestStatus status; // PENDING, APPROVED, REJECTED

    private String rejectReason;

}
