package com.microsoft.identity.common.java.exception;
/* loaded from: classes4.dex */
public final class UiRequiredException extends ServiceException {
    public static final String sName = "com.microsoft.identity.common.exception.UiRequiredException";
    private static final long serialVersionUID = 3039442374738287255L;

    public UiRequiredException(String str, String str2) {
        super(str, str2, null);
    }

    @Override // com.microsoft.identity.common.java.exception.ServiceException, com.microsoft.identity.common.java.exception.BaseException
    public String getExceptionName() {
        return sName;
    }

    public UiRequiredException(String str, String str2, Throwable th2) {
        super(str, str2, th2);
    }
}
