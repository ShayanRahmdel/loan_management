package org.shrahmdel.loan_managment.loan.domain;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class BlockedLoan extends Loan {


    private Long Amount;
    private Long loanAmount;
    private LocalDateTime blockStartDate;
    private LocalDateTime blockEndDate;

    private Long refundAmount;      // مبلغ کل بازپرداخت
    private Long totalRefund;       // سود + اصل وام

    private Integer monthsBlocked = 3;


    private boolean enable;

}
