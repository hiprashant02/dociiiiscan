package com.microsoft.identity.client.internal.controllers;

import com.microsoft.identity.client.exception.MsalArgumentException;
import com.microsoft.identity.client.exception.MsalClientException;
import com.microsoft.identity.client.exception.MsalException;
import com.microsoft.identity.client.exception.MsalIntuneAppProtectionPolicyRequiredException;
import com.microsoft.identity.client.exception.MsalServiceException;
import com.microsoft.identity.client.exception.MsalUiRequiredException;
import com.microsoft.identity.client.exception.MsalUnsupportedBrokerException;
import com.microsoft.identity.client.exception.MsalUserCancelException;
import com.microsoft.identity.common.java.exception.ArgumentException;
import com.microsoft.identity.common.java.exception.BaseException;
import com.microsoft.identity.common.java.exception.ClientException;
import com.microsoft.identity.common.java.exception.IntuneAppProtectionPolicyRequiredException;
import com.microsoft.identity.common.java.exception.ServiceException;
import com.microsoft.identity.common.java.exception.UiRequiredException;
import com.microsoft.identity.common.java.exception.UnsupportedBrokerException;
import com.microsoft.identity.common.java.exception.UserCancelException;
/* loaded from: classes4.dex */
public class MsalExceptionAdapter {
    public static MsalException msalExceptionFromBaseException(BaseException baseException) {
        if (baseException instanceof MsalException) {
            return (MsalException) baseException;
        }
        if (baseException instanceof ClientException) {
            ClientException clientException = (ClientException) baseException;
            return new MsalClientException(clientException.getErrorCode(), clientException.getMessage(), clientException);
        } else if (baseException instanceof ArgumentException) {
            ArgumentException argumentException = (ArgumentException) baseException;
            return new MsalArgumentException(argumentException.getArgumentName(), argumentException.getOperationName(), argumentException.getMessage(), argumentException);
        } else if (baseException instanceof UiRequiredException) {
            UiRequiredException uiRequiredException = (UiRequiredException) baseException;
            return new MsalUiRequiredException(uiRequiredException.getErrorCode(), uiRequiredException.getOAuthSubErrorCode(), uiRequiredException.getMessage());
        } else if (baseException instanceof IntuneAppProtectionPolicyRequiredException) {
            return new MsalIntuneAppProtectionPolicyRequiredException((IntuneAppProtectionPolicyRequiredException) baseException);
        } else {
            if (baseException instanceof UnsupportedBrokerException) {
                return new MsalUnsupportedBrokerException((UnsupportedBrokerException) baseException);
            }
            if (baseException instanceof ServiceException) {
                ServiceException serviceException = (ServiceException) baseException;
                return new MsalServiceException(serviceException.getErrorCode(), serviceException.getMessage(), serviceException.getHttpStatusCode(), serviceException);
            } else if (baseException instanceof UserCancelException) {
                return new MsalUserCancelException();
            } else {
                return new MsalClientException("unknown_error", baseException.getMessage(), baseException);
            }
        }
    }
}
