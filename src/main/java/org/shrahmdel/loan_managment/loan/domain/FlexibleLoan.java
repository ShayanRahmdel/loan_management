package org.shrahmdel.loan_managment.loan.domain;

import jakarta.persistence.Entity;

import java.time.LocalDateTime;

@Entity
public class FlexibleLoan extends Loan{

    private Long amount;
    private Long creditLimit;        // سقف اعتبار
    private Long usedAmount;         // مقدار مصرف‌شده

    private Double percentRate;      // درصد کارمزد مصرف
    private LocalDateTime startDate;

    private LocalDateTime dueDate;   // مهلت بازپرداخت

}
