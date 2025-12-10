package org.shrahmdel.loan_managment.transaction.enumrated;

import lombok.Getter;

@Getter
public enum TransStatus {


    SUCCESS("success",00),
    FAILED("failed", 01),
    UNKNOWN("unknown",02);


    private final String info;
    private final Integer code;

    TransStatus(String info, Integer code) {
        this.info = info;
        this.code = code;
    }
}
