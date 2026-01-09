package com.microsoft.identity.client.exception;

import com.microsoft.identity.client.internal.MsalUtils;
import com.microsoft.identity.common.java.exception.BaseException;
/* loaded from: classes4.dex */
public class MsalException extends BaseException {
    /* JADX INFO: Access modifiers changed from: package-private */
    public MsalException() {
    }

    @Override // com.microsoft.identity.common.java.exception.BaseException, com.microsoft.identity.common.java.exception.IErrorInformation
    public String getErrorCode() {
        return super.getErrorCode();
    }

    @Override // com.microsoft.identity.common.java.exception.BaseException, java.lang.Throwable
    public String getMessage() {
        if (!MsalUtils.isEmpty(super.getMessage())) {
            return super.getMessage();
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MsalException(String str) {
        super(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MsalException(String str, String str2) {
        super(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MsalException(String str, String str2, Throwable th2) {
        super(str, str2, th2);
    }
}
