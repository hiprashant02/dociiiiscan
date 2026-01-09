package com.onedrive.sdk.http;

import com.onedrive.sdk.core.OneDriveErrorCodes;
import md.c;
/* loaded from: classes3.dex */
public class OneDriveError {
    @c("code")
    public String code;
    @c("innererror")
    public OneDriveInnerError innererror;
    @c("message")
    public String message;

    public boolean isError(OneDriveErrorCodes oneDriveErrorCodes) {
        if (this.code.equalsIgnoreCase(oneDriveErrorCodes.toString())) {
            return true;
        }
        for (OneDriveInnerError oneDriveInnerError = this.innererror; oneDriveInnerError != null; oneDriveInnerError = oneDriveInnerError.innererror) {
            if (oneDriveInnerError.code.equalsIgnoreCase(oneDriveErrorCodes.toString())) {
                return true;
            }
        }
        return false;
    }
}
