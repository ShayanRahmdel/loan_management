package org.shrahmdel.loan_managment.transaction.service.command;

import jakarta.
import org.slf4j.MDC;

public class DepositTransCommand {

    @Nonnull
    public Long userId;

    @NotNull
    public Long depositAmount;

    public MDC traceId;

    public Integer cardNumber;

    public Integer cvv2;

    public Integer expireDate;

    public Integer tansStatus;

}
