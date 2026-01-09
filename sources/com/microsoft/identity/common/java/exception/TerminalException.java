package com.microsoft.identity.common.java.exception;

import lombok.NonNull;
/* loaded from: classes4.dex */
public class TerminalException extends RuntimeException implements IErrorInformation {
    private final String mErrorCode;

    public TerminalException(String str, @NonNull Throwable th2, @NonNull String str2) {
        super(str, th2);
        if (th2 == null) {
            throw new NullPointerException("cause is marked non-null but is null");
        }
        if (str2 != null) {
            this.mErrorCode = str2;
            return;
        }
        throw new NullPointerException("errorCode is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.exception.IErrorInformation
    public String getErrorCode() {
        return this.mErrorCode;
    }

    public TerminalException(@NonNull Throwable th2, @NonNull String str) {
        super(th2);
        if (th2 == null) {
            throw new NullPointerException("cause is marked non-null but is null");
        }
        if (str != null) {
            this.mErrorCode = str;
            return;
        }
        throw new NullPointerException("errorCode is marked non-null but is null");
    }

    public TerminalException(@NonNull String str) {
        if (str != null) {
            this.mErrorCode = str;
            return;
        }
        throw new NullPointerException("errorCode is marked non-null but is null");
    }

    public TerminalException(String str, @NonNull String str2) {
        super(str);
        if (str2 != null) {
            this.mErrorCode = str2;
            return;
        }
        throw new NullPointerException("errorCode is marked non-null but is null");
    }
}
