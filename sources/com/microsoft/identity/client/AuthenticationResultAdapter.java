package com.microsoft.identity.client;

import com.microsoft.identity.client.exception.MsalDeclinedScopeException;
import com.microsoft.identity.common.java.result.ILocalAuthenticationResult;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes4.dex */
public class AuthenticationResultAdapter {
    private static final String TAG = "com.microsoft.identity.client.AuthenticationResultAdapter";

    AuthenticationResultAdapter() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static IAuthenticationResult adapt(ILocalAuthenticationResult iLocalAuthenticationResult) {
        return new AuthenticationResult(iLocalAuthenticationResult.getCacheRecordWithTenantProfileData(), iLocalAuthenticationResult.getCorrelationId());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static MsalDeclinedScopeException declinedScopeExceptionFromResult(ILocalAuthenticationResult iLocalAuthenticationResult, List<String> list, TokenParameters tokenParameters) {
        AcquireTokenSilentParameters silentParametersFromInteractive;
        List<String> asList = Arrays.asList(iLocalAuthenticationResult.getScope());
        com.microsoft.identity.common.logging.Logger.warn(TAG + ":declinedScopeExceptionFromResult", "Returning DeclinedScopeException as not all requested scopes are granted, Requested scopes: " + tokenParameters.getScopes().toString() + " Granted scopes:" + asList.toString());
        if (tokenParameters instanceof AcquireTokenSilentParameters) {
            silentParametersFromInteractive = (AcquireTokenSilentParameters) tokenParameters;
        } else {
            silentParametersFromInteractive = TokenParametersAdapter.silentParametersFromInteractive((AcquireTokenParameters) tokenParameters, iLocalAuthenticationResult);
        }
        silentParametersFromInteractive.setScopes(asList);
        return new MsalDeclinedScopeException(asList, list, silentParametersFromInteractive);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static List<String> getDeclinedScopes(List<String> list, List<String> list2) {
        HashSet hashSet = new HashSet();
        for (String str : list) {
            hashSet.add(str.toLowerCase(Locale.ROOT));
        }
        HashSet<String> hashSet2 = new HashSet();
        for (String str2 : list2) {
            hashSet2.add(str2.toLowerCase(Locale.ROOT));
        }
        ArrayList arrayList = new ArrayList();
        for (String str3 : hashSet2) {
            if (!hashSet.contains(str3)) {
                arrayList.add(str3);
            }
        }
        return arrayList;
    }
}
