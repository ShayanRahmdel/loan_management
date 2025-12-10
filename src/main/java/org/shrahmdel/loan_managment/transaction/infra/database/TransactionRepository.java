package org.shrahmdel.loan_managment.transaction.infra.database;

import org.shrahmdel.loan_managment.transaction.domain.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction,Long> {

}
