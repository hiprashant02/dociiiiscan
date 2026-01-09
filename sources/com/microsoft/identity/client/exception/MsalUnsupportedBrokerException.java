package com.microsoft.identity.client.exception;

import com.microsoft.identity.common.java.exception.UnsupportedBrokerException;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class MsalUnsupportedBrokerException extends MsalException {
    @NonNull
    private final String mActiveBrokerPackageName;

    public MsalUnsupportedBrokerException(@NonNull UnsupportedBrokerException unsupportedBrokerException) {
        super(unsupportedBrokerException.getErrorCode(), unsupportedBrokerException.getMessage());
        this.mActiveBrokerPackageName = unsupportedBrokerException.getActiveBrokerPackageName();
    }

    @NonNull
    public String getActiveBrokerPackageName() {
        return this.mActiveBrokerPackageName;
    }
}
