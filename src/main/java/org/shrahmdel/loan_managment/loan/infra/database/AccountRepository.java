package org.shrahmdel.loan_managment.loan.infra.database;

import org.shrahmdel.loan_managment.loan.domain.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account,Long> {

}
