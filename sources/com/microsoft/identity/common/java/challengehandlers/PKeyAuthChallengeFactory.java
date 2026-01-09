package com.microsoft.identity.common.java.challengehandlers;

import com.ironsource.cc;
import com.microsoft.identity.common.java.challengehandlers.PKeyAuthChallenge;
import com.microsoft.identity.common.java.exception.ClientException;
import com.microsoft.identity.common.java.exception.ErrorStrings;
import com.microsoft.identity.common.java.util.StringUtil;
import com.microsoft.identity.common.java.util.UrlUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class PKeyAuthChallengeFactory {
    private static final String CHALLENGE_REQUEST_CERT_AUTH_DELIMITER = ";";
    private static final String TAG = "PKeyAuthChallengeFactory";

    private Map<String, String> getPKeyAuthHeader(String str) {
        String substring = str.substring(8);
        ArrayList<String> splitWithQuotes = StringUtil.splitWithQuotes(substring, ',');
        HashMap hashMap = new HashMap();
        Iterator<String> it2 = splitWithQuotes.iterator();
        while (it2.hasNext()) {
            ArrayList<String> splitWithQuotes2 = StringUtil.splitWithQuotes(it2.next(), cc.T);
            if (splitWithQuotes2.size() == 2 && !StringUtil.isNullOrEmpty(splitWithQuotes2.get(0)) && !StringUtil.isNullOrEmpty(splitWithQuotes2.get(1))) {
                hashMap.put(StringUtil.urlFormDecode(splitWithQuotes2.get(0)).trim(), StringUtil.removeQuoteInHeaderValue(StringUtil.urlFormDecode(splitWithQuotes2.get(1)).trim()));
            } else if (splitWithQuotes2.size() == 1 && !StringUtil.isNullOrEmpty(splitWithQuotes2.get(0))) {
                hashMap.put(StringUtil.urlFormDecode(splitWithQuotes2.get(0)).trim(), StringUtil.urlFormDecode(""));
            } else {
                throw new ClientException(ErrorStrings.DEVICE_CERTIFICATE_REQUEST_INVALID, substring);
            }
        }
        return hashMap;
    }

    private void validateHeaderForPkeyAuthChallenge(@NonNull String str) {
        if (str != null) {
            if (!StringUtil.isNullOrEmpty(str)) {
                if (StringUtil.hasPrefixInHeader(str, "PKeyAuth")) {
                    return;
                }
                throw new ClientException(ErrorStrings.DEVICE_CERTIFICATE_REQUEST_INVALID, "challenge response type is wrong.");
            }
            throw new ClientException(ErrorStrings.DEVICE_CERTIFICATE_REQUEST_INVALID, "header value is empty.");
        }
        throw new NullPointerException("header is marked non-null but is null");
    }

    private void validatePKeyAuthChallengeFromTokenEndpointResponse(Map<String, String> map) {
        PKeyAuthChallenge.RequestField requestField = PKeyAuthChallenge.RequestField.Nonce;
        if (!map.containsKey(requestField.name()) && !map.containsKey(requestField.name().toLowerCase(Locale.US))) {
            throw new ClientException(ErrorStrings.DEVICE_CERTIFICATE_REQUEST_INVALID, "Nonce is empty.");
        }
        if (map.containsKey(PKeyAuthChallenge.RequestField.Context.name())) {
            if (map.containsKey(PKeyAuthChallenge.RequestField.Version.name())) {
                return;
            }
            throw new ClientException(ErrorStrings.DEVICE_CERTIFICATE_REQUEST_INVALID, "Version name is empty");
        }
        throw new ClientException(ErrorStrings.DEVICE_CERTIFICATE_REQUEST_INVALID, "Context is empty");
    }

    private void validatePKeyAuthChallengeFromWebViewRedirect(Map<String, String> map) {
        PKeyAuthChallenge.RequestField requestField = PKeyAuthChallenge.RequestField.Nonce;
        if (!map.containsKey(requestField.name()) && !map.containsKey(requestField.name().toLowerCase(Locale.US))) {
            throw new ClientException(ErrorStrings.DEVICE_CERTIFICATE_REQUEST_INVALID, "Nonce is empty.");
        }
        if (map.containsKey(PKeyAuthChallenge.RequestField.Context.name())) {
            if (map.containsKey(PKeyAuthChallenge.RequestField.Version.name())) {
                if (map.containsKey(PKeyAuthChallenge.RequestField.SubmitUrl.name())) {
                    return;
                }
                throw new ClientException(ErrorStrings.DEVICE_CERTIFICATE_REQUEST_INVALID, "SubmitUrl is empty");
            }
            throw new ClientException(ErrorStrings.DEVICE_CERTIFICATE_REQUEST_INVALID, "Version name is empty");
        }
        throw new ClientException(ErrorStrings.DEVICE_CERTIFICATE_REQUEST_INVALID, "Context is empty");
    }

    public PKeyAuthChallenge getPKeyAuthChallengeFromTokenEndpointResponse(@NonNull String str, @NonNull String str2) {
        if (str != null) {
            if (str2 != null) {
                validateHeaderForPkeyAuthChallenge(str);
                Map<String, String> pKeyAuthHeader = getPKeyAuthHeader(str);
                validatePKeyAuthChallengeFromTokenEndpointResponse(pKeyAuthHeader);
                PKeyAuthChallenge.PKeyAuthChallengeBuilder pKeyAuthChallengeBuilder = new PKeyAuthChallenge.PKeyAuthChallengeBuilder();
                pKeyAuthChallengeBuilder.submitUrl(str2).nonce(pKeyAuthHeader.get(PKeyAuthChallenge.RequestField.Nonce.name().toLowerCase(Locale.US))).context(pKeyAuthHeader.get(PKeyAuthChallenge.RequestField.Context.name())).version(pKeyAuthHeader.get(PKeyAuthChallenge.RequestField.Version.name())).tenantId(pKeyAuthHeader.get(PKeyAuthChallenge.RequestField.TenantId.name()));
                PKeyAuthChallenge.RequestField requestField = PKeyAuthChallenge.RequestField.CertThumbprint;
                if (!StringUtil.isNullOrEmpty(pKeyAuthHeader.get(requestField.name()))) {
                    pKeyAuthChallengeBuilder.thumbprint(pKeyAuthHeader.get(requestField.name()));
                } else {
                    PKeyAuthChallenge.RequestField requestField2 = PKeyAuthChallenge.RequestField.CertAuthorities;
                    if (pKeyAuthHeader.containsKey(requestField2.name())) {
                        pKeyAuthChallengeBuilder.certAuthorities(StringUtil.getStringTokens(pKeyAuthHeader.get(requestField2.name()), ";"));
                    }
                }
                return pKeyAuthChallengeBuilder.build();
            }
            throw new NullPointerException("authority is marked non-null but is null");
        }
        throw new NullPointerException("header is marked non-null but is null");
    }

    public PKeyAuthChallenge getPKeyAuthChallengeFromWebViewRedirect(@NonNull String str) {
        if (str != null) {
            Map<String, String> parameters = UrlUtil.getParameters(str);
            validatePKeyAuthChallengeFromWebViewRedirect(parameters);
            PKeyAuthChallenge.PKeyAuthChallengeBuilder pKeyAuthChallengeBuilder = new PKeyAuthChallenge.PKeyAuthChallengeBuilder();
            pKeyAuthChallengeBuilder.nonce(parameters.get(PKeyAuthChallenge.RequestField.Nonce.name().toLowerCase(Locale.US))).context(parameters.get(PKeyAuthChallenge.RequestField.Context.name())).version(parameters.get(PKeyAuthChallenge.RequestField.Version.name())).submitUrl(parameters.get(PKeyAuthChallenge.RequestField.SubmitUrl.name())).tenantId(parameters.get(PKeyAuthChallenge.RequestField.TenantId.name()));
            PKeyAuthChallenge.RequestField requestField = PKeyAuthChallenge.RequestField.CertAuthorities;
            if (parameters.containsKey(requestField.name())) {
                pKeyAuthChallengeBuilder.certAuthorities(StringUtil.getStringTokens(parameters.get(requestField.name()), ";"));
            }
            return pKeyAuthChallengeBuilder.build();
        }
        throw new NullPointerException("redirectUri is marked non-null but is null");
    }
}
