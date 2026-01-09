package com.microsoft.identity.common.java.util;

import com.microsoft.identity.common.java.logging.Logger;
import com.microsoft.identity.common.java.providers.oauth2.AuthorizationResult;
import com.microsoft.identity.common.java.providers.oauth2.IResult;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class ResultUtil {
    public static void logExposedFieldsOfObject(@NonNull String str, @NonNull Object obj) {
        if (str != null) {
            if (obj != null) {
                Logger.info(str + ":" + obj.getClass().getSimpleName(), ObjectMapper.serializeExposedFieldsOfObjectToJsonString(obj));
                return;
            }
            throw new NullPointerException("object is marked non-null but is null");
        }
        throw new NullPointerException("tag is marked non-null but is null");
    }

    public static void logResult(@NonNull String str, @NonNull IResult iResult) {
        AuthorizationResult authorizationResult;
        if (str != null) {
            if (iResult != null) {
                String str2 = str + ":" + iResult.getClass().getSimpleName();
                if (iResult.getSuccess()) {
                    Logger.info(str2, "Success Result");
                    logExposedFieldsOfObject(str2, iResult.getSuccessResponse());
                } else {
                    Logger.warn(str2, "Failure Result");
                    if (iResult.getErrorResponse() != null) {
                        if (iResult.getErrorResponse().getError() != null) {
                            Logger.warn(str2, "Error: " + iResult.getErrorResponse().getError());
                        }
                        if (iResult.getErrorResponse().getErrorDescription() != null) {
                            Logger.warnPII(str2, "Description: " + iResult.getErrorResponse().getErrorDescription());
                        }
                        logExposedFieldsOfObject(str2, iResult.getErrorResponse());
                    }
                }
                if (iResult instanceof AuthorizationResult) {
                    if (((AuthorizationResult) iResult).getAuthorizationStatus() != null) {
                        Logger.info(str2, "Authorization Status: " + authorizationResult.getAuthorizationStatus().toString());
                        return;
                    }
                    return;
                }
                return;
            }
            throw new NullPointerException("result is marked non-null but is null");
        }
        throw new NullPointerException("tag is marked non-null but is null");
    }
}
