package com.microsoft.identity.common.java.util;

import lombok.NonNull;
/* loaded from: classes4.dex */
public class BrokerProtocolVersionUtil {
    public static final String MSAL_TO_BROKER_PROTOCOL_ACCOUNT_FROM_PRT_CHANGES_MINIMUM_VERSION = "8.0";
    public static final String MSAL_TO_BROKER_PROTOCOL_COMPRESSION_CHANGES_MINIMUM_VERSION = "5.0";
    public static final String MSAL_TO_BROKER_PROTOCOL_PKEYAUTH_HEADER_CHANGES_MINIMUM_VERSION = "9.0";
    public static final String MSAL_TO_BROKER_PROTOCOL_POP_SCHEME_WITH_CLIENT_KEY_MINIMUM_VERSION = "11.0";

    public static final boolean canCompressBrokerPayloads(String str) {
        return isProvidedBrokerProtocolLargerOrEqualThanRequiredBrokerProtocol(str, MSAL_TO_BROKER_PROTOCOL_COMPRESSION_CHANGES_MINIMUM_VERSION);
    }

    public static final boolean canFociAppsConstructAccountsFromPrtIdTokens(String str) {
        return isProvidedBrokerProtocolLargerOrEqualThanRequiredBrokerProtocol(str, MSAL_TO_BROKER_PROTOCOL_ACCOUNT_FROM_PRT_CHANGES_MINIMUM_VERSION);
    }

    public static boolean canSendPKeyAuthHeaderToTheTokenEndpoint(String str) {
        return isProvidedBrokerProtocolLargerOrEqualThanRequiredBrokerProtocol(str, MSAL_TO_BROKER_PROTOCOL_PKEYAUTH_HEADER_CHANGES_MINIMUM_VERSION);
    }

    public static boolean canSupportPopAuthenticationSchemeWithClientKey(String str) {
        return isProvidedBrokerProtocolLargerOrEqualThanRequiredBrokerProtocol(str, MSAL_TO_BROKER_PROTOCOL_POP_SCHEME_WITH_CLIENT_KEY_MINIMUM_VERSION);
    }

    public static final int compareSemanticVersion(@NonNull String str, String str2) {
        int i10;
        int i11;
        if (str != null) {
            if (str2 == null) {
                return 1;
            }
            String[] split = str.split("\\.");
            String[] split2 = str2.split("\\.");
            int max = Math.max(split.length, split2.length);
            for (int i12 = 0; i12 < max; i12++) {
                if (i12 < split.length) {
                    i10 = Integer.parseInt(split[i12]);
                } else {
                    i10 = 0;
                }
                if (i12 < split2.length) {
                    i11 = Integer.parseInt(split2[i12]);
                } else {
                    i11 = 0;
                }
                if (i10 < i11) {
                    return -1;
                }
                if (i10 > i11) {
                    return 1;
                }
            }
            return 0;
        }
        throw new NullPointerException("thisVersion is marked non-null but is null");
    }

    public static boolean isFirstVersionNewerOrEqual(@NonNull String str, String str2) {
        if (str != null) {
            if (compareSemanticVersion(str, str2) >= 0) {
                return true;
            }
            return false;
        }
        throw new NullPointerException("first is marked non-null but is null");
    }

    public static boolean isFirstVersionOlderOrEqual(@NonNull String str, String str2) {
        if (str != null) {
            if (compareSemanticVersion(str, str2) <= 0) {
                return true;
            }
            return false;
        }
        throw new NullPointerException("first is marked non-null but is null");
    }

    protected static final boolean isProvidedBrokerProtocolLargerOrEqualThanRequiredBrokerProtocol(String str, @NonNull String str2) {
        if (str2 != null) {
            if (StringUtil.isNullOrEmpty(str)) {
                return false;
            }
            return isFirstVersionNewerOrEqual(str, str2);
        }
        throw new NullPointerException("requiredBrokerProtocol is marked non-null but is null");
    }
}
