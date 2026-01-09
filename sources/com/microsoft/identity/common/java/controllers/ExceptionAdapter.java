package com.microsoft.identity.common.java.controllers;

import com.google.gson.JsonSyntaxException;
import com.ironsource.b9;
import com.microsoft.identity.common.java.commands.parameters.BrokerInteractiveTokenCommandParameters;
import com.microsoft.identity.common.java.commands.parameters.BrokerSilentTokenCommandParameters;
import com.microsoft.identity.common.java.commands.parameters.CommandParameters;
import com.microsoft.identity.common.java.constants.OAuth2ErrorCode;
import com.microsoft.identity.common.java.constants.OAuth2SubErrorCode;
import com.microsoft.identity.common.java.exception.BaseException;
import com.microsoft.identity.common.java.exception.ClientException;
import com.microsoft.identity.common.java.exception.DeviceRegistrationRequiredException;
import com.microsoft.identity.common.java.exception.IntuneAppProtectionPolicyRequiredException;
import com.microsoft.identity.common.java.exception.ServiceException;
import com.microsoft.identity.common.java.exception.TerminalException;
import com.microsoft.identity.common.java.exception.UiRequiredException;
import com.microsoft.identity.common.java.exception.UserCancelException;
import com.microsoft.identity.common.java.logging.Logger;
import com.microsoft.identity.common.java.net.HttpResponse;
import com.microsoft.identity.common.java.providers.microsoft.MicrosoftAuthorizationErrorResponse;
import com.microsoft.identity.common.java.providers.oauth2.AuthorizationErrorResponse;
import com.microsoft.identity.common.java.providers.oauth2.AuthorizationResult;
import com.microsoft.identity.common.java.providers.oauth2.AuthorizationStatus;
import com.microsoft.identity.common.java.providers.oauth2.TokenErrorResponse;
import com.microsoft.identity.common.java.providers.oauth2.TokenResult;
import com.microsoft.identity.common.java.result.AcquireTokenResult;
import com.microsoft.identity.common.java.telemetry.CliTelemInfo;
import com.microsoft.identity.common.java.util.HeaderSerializationUtil;
import com.microsoft.identity.common.java.util.StringUtil;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import lombok.NonNull;
import org.json.JSONException;
/* loaded from: classes4.dex */
public class ExceptionAdapter {
    private static final String TAG = "ExceptionAdapter";

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.java.controllers.ExceptionAdapter$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$microsoft$identity$common$java$providers$oauth2$AuthorizationStatus;

        static {
            int[] iArr = new int[AuthorizationStatus.values().length];
            $SwitchMap$com$microsoft$identity$common$java$providers$oauth2$AuthorizationStatus = iArr;
            try {
                iArr[AuthorizationStatus.FAIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$microsoft$identity$common$java$providers$oauth2$AuthorizationStatus[AuthorizationStatus.SDK_CANCEL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$microsoft$identity$common$java$providers$oauth2$AuthorizationStatus[AuthorizationStatus.USER_CANCEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static void applyCliTelemInfo(CliTelemInfo cliTelemInfo, @NonNull BaseException baseException) {
        if (baseException != null) {
            if (cliTelemInfo != null) {
                baseException.setSpeRing(cliTelemInfo.getSpeRing());
                baseException.setRefreshTokenAge(cliTelemInfo.getRefreshTokenAge());
                baseException.setCliTelemErrorCode(cliTelemInfo.getServerErrorCode());
                baseException.setCliTelemSubErrorCode(cliTelemInfo.getServerSubErrorCode());
                return;
            }
            return;
        }
        throw new NullPointerException("outErr is marked non-null but is null");
    }

    public static BaseException baseExceptionFromException(Throwable th2) {
        if (th2 instanceof ExecutionException) {
            th2 = th2.getCause();
        }
        if (th2 instanceof BaseException) {
            return (BaseException) th2;
        }
        return clientExceptionFromException(th2);
    }

    @NonNull
    public static ClientException clientExceptionFromException(@NonNull Throwable th2) {
        Throwable th3;
        if (th2 != null) {
            if (th2 instanceof ExecutionException) {
                th3 = th2.getCause();
            } else {
                th3 = th2;
            }
            if (th3 instanceof TerminalException) {
                String errorCode = ((TerminalException) th3).getErrorCode();
                Throwable cause = th2.getCause();
                if (cause != null) {
                    th3 = cause;
                }
                return new ClientException(errorCode, "An unhandled exception occurred with message: " + th3.getMessage(), th3);
            } else if (th3 instanceof IOException) {
                return new ClientException("io_error", "An IO error occurred with message: " + th3.getMessage(), th3);
            } else if (th3 instanceof InterruptedException) {
                return new ClientException(ClientException.INTERRUPTED_OPERATION, "SDK cancelled operation, the thread execution was interrupted", th3);
            } else {
                return new ClientException("unknown_error", th3.getMessage(), th3);
            }
        }
        throw new NullPointerException("exception is marked non-null but is null");
    }

    public static BaseException exceptionFromAcquireTokenResult(AcquireTokenResult acquireTokenResult, CommandParameters commandParameters) {
        AuthorizationResult authorizationResult = acquireTokenResult.getAuthorizationResult();
        if (authorizationResult != null) {
            if (!authorizationResult.getSuccess()) {
                return exceptionFromAuthorizationResult(authorizationResult, commandParameters);
            }
        } else {
            Logger.warn(TAG + ":exceptionFromAcquireTokenResult", "AuthorizationResult was null -- expected for ATS cases.");
        }
        return exceptionFromTokenResult(acquireTokenResult.getTokenResult(), commandParameters);
    }

    public static BaseException exceptionFromAuthorizationResult(@NonNull AuthorizationResult authorizationResult, CommandParameters commandParameters) {
        if (authorizationResult != null) {
            String str = TAG + ":exceptionFromAuthorizationResult";
            AuthorizationErrorResponse authorizationErrorResponse = authorizationResult.getAuthorizationErrorResponse();
            if (authorizationErrorResponse == null) {
                Logger.warn(str, "AuthorizationErrorResponse is not set");
                return new ClientException("unknown_error", "Authorization failed with unknown error. Authorization Status: " + authorizationResult.getAuthorizationStatus());
            }
            int i10 = AnonymousClass1.$SwitchMap$com$microsoft$identity$common$java$providers$oauth2$AuthorizationStatus[authorizationResult.getAuthorizationStatus().ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        Logger.warn(str, "No AuthorizationResult status set");
                        return new ClientException(authorizationErrorResponse.getError(), authorizationErrorResponse.getErrorDescription());
                    }
                    return new UserCancelException();
                }
                return new ClientException(authorizationErrorResponse.getError(), authorizationErrorResponse.getErrorDescription());
            }
            if (authorizationErrorResponse instanceof MicrosoftAuthorizationErrorResponse) {
                MicrosoftAuthorizationErrorResponse microsoftAuthorizationErrorResponse = (MicrosoftAuthorizationErrorResponse) authorizationErrorResponse;
                if (microsoftAuthorizationErrorResponse.getError().equals(MicrosoftAuthorizationErrorResponse.DEVICE_REGISTRATION_NEEDED)) {
                    return new DeviceRegistrationRequiredException(microsoftAuthorizationErrorResponse.getError(), microsoftAuthorizationErrorResponse.getErrorDescription(), microsoftAuthorizationErrorResponse.getUpnToWpj());
                }
            }
            return new ServiceException(authorizationErrorResponse.getError(), authorizationErrorResponse.getErrorDescription(), 0, null);
        }
        throw new NullPointerException("authorizationResult is marked non-null but is null");
    }

    public static ServiceException exceptionFromTokenResult(TokenResult tokenResult, CommandParameters commandParameters) {
        boolean z10;
        if (tokenResult != null && !tokenResult.getSuccess() && tokenResult.getErrorResponse() != null && !StringUtil.isNullOrEmpty(tokenResult.getErrorResponse().getError())) {
            ServiceException exceptionFromTokenErrorResponse = getExceptionFromTokenErrorResponse(commandParameters, tokenResult.getErrorResponse());
            applyCliTelemInfo(tokenResult.getCliTelemInfo(), exceptionFromTokenErrorResponse);
            return exceptionFromTokenErrorResponse;
        }
        String str = TAG + ":exceptionFromTokenResult";
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Unknown error, Token result is null [");
        if (tokenResult == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        sb2.append(z10);
        sb2.append(b9.i.f23668e);
        Logger.warn(str, sb2.toString());
        return new ServiceException("unknown_error", "Request failed, but no error returned back from service.", null);
    }

    public static ServiceException getExceptionFromTokenErrorResponse(@NonNull TokenErrorResponse tokenErrorResponse) {
        ServiceException serviceException;
        if (tokenErrorResponse != null) {
            if (shouldBeConvertedToUiRequiredException(tokenErrorResponse.getError())) {
                serviceException = new UiRequiredException(tokenErrorResponse.getError(), tokenErrorResponse.getErrorDescription());
            } else {
                serviceException = new ServiceException(tokenErrorResponse.getError(), tokenErrorResponse.getErrorDescription(), null);
            }
            serviceException.setOauthSubErrorCode(tokenErrorResponse.getSubError());
            setHttpResponseUsingTokenErrorResponse(serviceException, tokenErrorResponse);
            return serviceException;
        }
        throw new NullPointerException("errorResponse is marked non-null but is null");
    }

    private static boolean isBrokerTokenCommandParameters(CommandParameters commandParameters) {
        if (!(commandParameters instanceof BrokerSilentTokenCommandParameters) && !(commandParameters instanceof BrokerInteractiveTokenCommandParameters)) {
            return false;
        }
        return true;
    }

    private static boolean isIntunePolicyRequiredError(@NonNull TokenErrorResponse tokenErrorResponse) {
        if (tokenErrorResponse != null) {
            if (!StringUtil.isNullOrEmpty(tokenErrorResponse.getError()) && !StringUtil.isNullOrEmpty(tokenErrorResponse.getSubError()) && tokenErrorResponse.getError().equalsIgnoreCase("unauthorized_client") && tokenErrorResponse.getSubError().equalsIgnoreCase(OAuth2SubErrorCode.PROTECTION_POLICY_REQUIRED)) {
                return true;
            }
            return false;
        }
        throw new NullPointerException("errorResponse is marked non-null but is null");
    }

    private static void setHttpResponseUsingTokenErrorResponse(@NonNull ServiceException serviceException, @NonNull TokenErrorResponse tokenErrorResponse) {
        if (serviceException != null) {
            if (tokenErrorResponse != null) {
                try {
                    serviceException.setHttpResponse(synthesizeHttpResponse(tokenErrorResponse.getStatusCode(), tokenErrorResponse.getResponseHeadersJson(), tokenErrorResponse.getResponseBody()));
                    return;
                } catch (JSONException unused) {
                    Logger.warn(TAG, "Failed to deserialize error data: status, headers, response body.");
                    return;
                }
            }
            throw new NullPointerException("errorResponse is marked non-null but is null");
        }
        throw new NullPointerException("exception is marked non-null but is null");
    }

    private static boolean shouldBeConvertedToUiRequiredException(String str) {
        if (!"invalid_grant".equalsIgnoreCase(str) && !OAuth2ErrorCode.INTERACTION_REQUIRED.equalsIgnoreCase(str)) {
            return false;
        }
        return true;
    }

    private static HttpResponse synthesizeHttpResponse(int i10, String str, String str2) {
        if (str != null && str2 != null) {
            try {
                return new HttpResponse(i10, str2, HeaderSerializationUtil.fromJson(str));
            } catch (JsonSyntaxException unused) {
                Logger.warn(TAG + ":applyHttpErrorResponseData", "Failed to deserialize error data: status, headers, response body.");
                return null;
            }
        }
        return null;
    }

    public static ServiceException getExceptionFromTokenErrorResponse(CommandParameters commandParameters, @NonNull TokenErrorResponse tokenErrorResponse) {
        IntuneAppProtectionPolicyRequiredException intuneAppProtectionPolicyRequiredException;
        if (tokenErrorResponse != null) {
            if (isIntunePolicyRequiredError(tokenErrorResponse)) {
                if (commandParameters != null && isBrokerTokenCommandParameters(commandParameters)) {
                    if (commandParameters instanceof BrokerInteractiveTokenCommandParameters) {
                        intuneAppProtectionPolicyRequiredException = new IntuneAppProtectionPolicyRequiredException(tokenErrorResponse.getError(), tokenErrorResponse.getErrorDescription(), (BrokerInteractiveTokenCommandParameters) commandParameters);
                    } else {
                        intuneAppProtectionPolicyRequiredException = new IntuneAppProtectionPolicyRequiredException(tokenErrorResponse.getError(), tokenErrorResponse.getErrorDescription(), (BrokerSilentTokenCommandParameters) commandParameters);
                    }
                    intuneAppProtectionPolicyRequiredException.setOauthSubErrorCode(tokenErrorResponse.getSubError());
                    setHttpResponseUsingTokenErrorResponse(intuneAppProtectionPolicyRequiredException, tokenErrorResponse);
                    return intuneAppProtectionPolicyRequiredException;
                }
                Logger.warn(TAG, "In order to properly construct the IntuneAppProtectionPolicyRequiredException we need the command parameters to be supplied.  Returning as service exception instead.");
                return getExceptionFromTokenErrorResponse(tokenErrorResponse);
            }
            return getExceptionFromTokenErrorResponse(tokenErrorResponse);
        }
        throw new NullPointerException("errorResponse is marked non-null but is null");
    }
}
