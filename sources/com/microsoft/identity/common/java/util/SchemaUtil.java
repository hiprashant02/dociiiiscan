package com.microsoft.identity.common.java.util;

import com.microsoft.identity.common.java.dto.CredentialType;
import com.microsoft.identity.common.java.exception.ServiceException;
import com.microsoft.identity.common.java.logging.Logger;
import com.microsoft.identity.common.java.providers.microsoft.azureactivedirectory.ClientInfo;
import com.microsoft.identity.common.java.providers.oauth2.IDToken;
import java.util.Map;
import lombok.NonNull;
/* loaded from: classes4.dex */
public final class SchemaUtil {
    private static final String EXCEPTION_CONSTRUCTING_IDTOKEN = "Exception constructing IDToken. ";
    public static final String MISSING_FROM_THE_TOKEN_RESPONSE = "Missing from the token response";
    private static final String TAG = "SchemaUtil";

    private SchemaUtil() {
    }

    public static String getAlternativeAccountId(IDToken iDToken) {
        if (iDToken != null) {
            String str = (String) iDToken.getTokenClaims().get("altsecid");
            StringBuilder sb2 = new StringBuilder();
            String str2 = TAG;
            sb2.append(str2);
            sb2.append(":");
            sb2.append("getAlternativeAccountId");
            String sb3 = sb2.toString();
            Logger.verbosePII(sb3, "alternative_account_id: " + str);
            if (str == null) {
                Logger.warn(str2 + ":getAlternativeAccountId", "alternative_account_id was null.");
                return str;
            }
            return str;
        }
        Logger.warn(TAG + ":getAlternativeAccountId", "IDToken was null.");
        return null;
    }

    public static String getAuthority(IDToken iDToken) {
        if (iDToken != null) {
            String str = (String) iDToken.getTokenClaims().get("iss");
            StringBuilder sb2 = new StringBuilder();
            String str2 = TAG;
            sb2.append(str2);
            sb2.append(":");
            sb2.append("getAuthority");
            String sb3 = sb2.toString();
            Logger.verbosePII(sb3, "Issuer: " + str);
            if (str == null) {
                Logger.warn(str2 + ":getAuthority", "Environment was null or could not be parsed.");
                return str;
            }
            return str;
        }
        Logger.warn(TAG + ":getAuthority", "IDToken was null");
        return null;
    }

    public static String getAvatarUrl(IDToken iDToken) {
        if (iDToken != null) {
            String str = (String) iDToken.getTokenClaims().get(IDToken.PICTURE);
            StringBuilder sb2 = new StringBuilder();
            String str2 = TAG;
            sb2.append(str2);
            sb2.append(":");
            sb2.append("getAvatarUrl");
            String sb3 = sb2.toString();
            Logger.verbosePII(sb3, "Avatar URL: " + str);
            if (str == null) {
                Logger.warn(str2 + ":getAvatarUrl", "Avatar URL was null.");
                return str;
            }
            return str;
        }
        Logger.warn(TAG + ":getAvatarUrl", "IDToken was null.");
        return null;
    }

    public static String getCredentialTypeFromVersion(String str) {
        String name = CredentialType.IdToken.name();
        if (!StringUtil.isNullOrEmpty(str)) {
            try {
                if ("1.0".equalsIgnoreCase((String) new IDToken(str).getTokenClaims().get("ver"))) {
                    return CredentialType.V1IdToken.name();
                }
                return name;
            } catch (ServiceException e10) {
                Logger.warn(TAG + ":getCredentialTypeFromVersion", EXCEPTION_CONSTRUCTING_IDTOKEN + e10.getMessage());
                return name;
            }
        }
        return name;
    }

    public static String getDisplayableId(@NonNull Map<String, ?> map) {
        if (map != null) {
            if (!StringUtil.isNullOrEmpty((String) map.get("preferred_username"))) {
                return (String) map.get("preferred_username");
            }
            if (!StringUtil.isNullOrEmpty((String) map.get("email"))) {
                return (String) map.get("email");
            }
            if (!StringUtil.isNullOrEmpty((String) map.get("upn"))) {
                return (String) map.get("upn");
            }
            Logger.warn(TAG, "The preferred username is not returned from the IdToken.");
            return MISSING_FROM_THE_TOKEN_RESPONSE;
        }
        throw new NullPointerException("claims is marked non-null but is null");
    }

    public static String getHomeAccountId(ClientInfo clientInfo) {
        String str = null;
        if (clientInfo != null) {
            String uid = clientInfo.getUid();
            String utid = clientInfo.getUtid();
            if (StringUtil.isNullOrEmpty(uid)) {
                Logger.warn(TAG + "::getHomeAccountId", "uid was null/blank");
            }
            if (StringUtil.isNullOrEmpty(utid)) {
                Logger.warn(TAG + "::getHomeAccountId", "utid was null/blank");
            }
            if (!StringUtil.isNullOrEmpty(uid) && !StringUtil.isNullOrEmpty(utid)) {
                str = uid + "." + utid;
            }
            Logger.verbosePII(TAG + "::getHomeAccountId", "home_account_id: " + str);
        } else {
            Logger.warn(TAG + "::getHomeAccountId", "ClientInfo was null.");
        }
        return str;
    }

    public static String getIdentityProvider(String str) {
        ServiceException e10;
        String str2;
        if (str != null) {
            try {
                str2 = (String) new IDToken(str).getTokenClaims().get("idp");
            } catch (ServiceException e11) {
                e10 = e11;
                str2 = null;
            }
            try {
                StringBuilder sb2 = new StringBuilder();
                String str3 = TAG;
                sb2.append(str3);
                sb2.append(":");
                sb2.append("getIdentityProvider");
                Logger.verbosePII(sb2.toString(), "idp: " + str2);
                if (str2 == null) {
                    Logger.info(str3 + ":getIdentityProvider", "idp claim was null.");
                }
            } catch (ServiceException e12) {
                e10 = e12;
                Logger.warn(TAG + ":getIdentityProvider", EXCEPTION_CONSTRUCTING_IDTOKEN + e10.getMessage());
                return str2;
            }
            return str2;
        }
        Logger.warn(TAG + ":getIdentityProvider", "IDToken was null.");
        return null;
    }

    public static String getTenantId(String str, String str2) {
        String utid;
        try {
            if (StringUtil.isNullOrEmpty(str2) || StringUtil.isNullOrEmpty(str)) {
                return null;
            }
            IDToken iDToken = new IDToken(str2);
            ClientInfo clientInfo = new ClientInfo(str);
            Map<String, ?> tokenClaims = iDToken.getTokenClaims();
            if (!StringUtil.isNullOrEmpty((String) tokenClaims.get("tid"))) {
                utid = (String) tokenClaims.get("tid");
            } else if (!StringUtil.isNullOrEmpty(clientInfo.getUtid())) {
                Logger.warn(TAG, "realm is not returned from server. Use utid as realm.");
                utid = clientInfo.getUtid();
            } else {
                Logger.warn(TAG, "realm and utid is not returned from server. Using empty string as default tid.");
                return null;
            }
            return utid;
        } catch (ServiceException e10) {
            Logger.errorPII(TAG, "Failed to construct IDToken or ClientInfo", e10);
            return null;
        }
    }
}
