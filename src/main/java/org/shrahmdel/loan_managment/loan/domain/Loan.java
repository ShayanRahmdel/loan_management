package org.shrahmdel.loan_managment.loan.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.shrahmdel.loan_managment.loan.enumrated.LoanStatus;
import org.shrahmdel.loan_managment.loan.enumrated.LoanType;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Inheritance(strategy = InheritanceType.JOINED)
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long currentAmount;

    @CreationTimestamp
    private LocalDateTime createdDate;
    @UpdateTimestamp
    private LocalDateTime updatedDate;

    private LocalDateTime getLoanDate;


    @Enumerated(EnumType.STRING)
    private LoanStatus loanStatus;

    @ManyToOne
    private Account account;


    @OneToMany(mappedBy = "loan",cascade = CascadeType.ALL)
    private List<Refund> refunds;

    private boolean enable ;


}
