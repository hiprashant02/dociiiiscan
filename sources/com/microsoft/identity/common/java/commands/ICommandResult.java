package com.microsoft.identity.common.java.commands;
/* loaded from: classes4.dex */
public interface ICommandResult<T> {

    /* loaded from: classes4.dex */
    public enum ResultStatus {
        CANCEL,
        COMPLETED,
        ERROR,
        VOID;

        public String getLogStatus() {
            return name();
        }
    }

    String getCorrelationId();

    T getResult();

    ResultStatus getStatus();
}
