package com.microsoft.identity.common.java.cache;

import com.ironsource.b9;
import com.microsoft.identity.common.java.AuthenticationConstants;
import com.microsoft.identity.common.java.dto.AccessTokenRecord;
import com.microsoft.identity.common.java.dto.AccountRecord;
import com.microsoft.identity.common.java.dto.Credential;
import com.microsoft.identity.common.java.dto.CredentialType;
import com.microsoft.identity.common.java.dto.IdTokenRecord;
import com.microsoft.identity.common.java.dto.PrimaryRefreshTokenRecord;
import com.microsoft.identity.common.java.dto.RefreshTokenRecord;
import com.microsoft.identity.common.java.logging.Logger;
import com.microsoft.identity.common.java.util.StringUtil;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import lombok.NonNull;
/* loaded from: classes4.dex */
public abstract class AbstractAccountCredentialCache implements IAccountCredentialCache {
    private static final String NEW_LINE = "\n";
    private static final String TAG = "AbstractAccountCredentialCache";

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.java.cache.AbstractAccountCredentialCache$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$microsoft$identity$common$java$dto$CredentialType;

        static {
            int[] iArr = new int[CredentialType.values().length];
            $SwitchMap$com$microsoft$identity$common$java$dto$CredentialType = iArr;
            try {
                iArr[CredentialType.AccessToken.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$microsoft$identity$common$java$dto$CredentialType[CredentialType.AccessToken_With_AuthScheme.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$microsoft$identity$common$java$dto$CredentialType[CredentialType.RefreshToken.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$microsoft$identity$common$java$dto$CredentialType[CredentialType.IdToken.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$microsoft$identity$common$java$dto$CredentialType[CredentialType.V1IdToken.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$microsoft$identity$common$java$dto$CredentialType[CredentialType.PrimaryRefreshToken.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean targetsIntersect(@NonNull String str, @NonNull String str2, boolean z10) {
        if (str != null) {
            if (str2 != null) {
                String[] split = str.trim().split("\\s+");
                String[] split2 = str2.trim().split("\\s+");
                HashSet hashSet = new HashSet();
                HashSet hashSet2 = new HashSet();
                for (String str3 : split) {
                    hashSet.add(str3.toLowerCase(Locale.ROOT));
                }
                for (String str4 : split2) {
                    hashSet2.add(str4.toLowerCase(Locale.ROOT));
                }
                if (z10) {
                    Set<String> set = AuthenticationConstants.DEFAULT_SCOPES;
                    hashSet.removeAll(set);
                    hashSet2.removeAll(set);
                }
                return hashSet2.containsAll(hashSet);
            }
            throw new NullPointerException("credentialTarget is marked non-null but is null");
        }
        throw new NullPointerException("targetToMatch is marked non-null but is null");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @NonNull
    public List<AccountRecord> getAccountsFilteredByInternal(String str, String str2, String str3, @NonNull List<AccountRecord> list) {
        boolean z10;
        if (list != null) {
            boolean z11 = !StringUtil.isNullOrEmpty(str);
            boolean z12 = !StringUtil.isNullOrEmpty(str2);
            boolean z13 = !StringUtil.isNullOrEmpty(str3);
            Logger.verbose(TAG, "Account lookup filtered by home_account_id? [" + z11 + b9.i.f23668e + NEW_LINE + "Account lookup filtered by realm? [" + z13 + b9.i.f23668e);
            ArrayList arrayList = new ArrayList();
            for (AccountRecord accountRecord : list) {
                if (z11) {
                    z10 = StringUtil.equalsIgnoreCaseTrimBoth(str, accountRecord.getHomeAccountId());
                } else {
                    z10 = true;
                }
                boolean z14 = false;
                if (z12) {
                    if (z10 && StringUtil.equalsIgnoreCaseTrimBoth(str2, accountRecord.getEnvironment())) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
                if (z13) {
                    if (z10 && StringUtil.equalsIgnoreCaseTrimBoth(str3, accountRecord.getRealm())) {
                        z14 = true;
                    }
                    z10 = z14;
                }
                if (z10) {
                    arrayList.add(accountRecord);
                }
            }
            Logger.verbose(TAG, "Found [" + arrayList.size() + "] matching accounts");
            return arrayList;
        }
        throw new NullPointerException("allAccounts is marked non-null but is null");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:111:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x029a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List<com.microsoft.identity.common.java.dto.Credential> getCredentialsFilteredByInternal(@lombok.NonNull java.util.List<com.microsoft.identity.common.java.dto.Credential> r20, java.lang.String r21, java.lang.String r22, com.microsoft.identity.common.java.dto.CredentialType r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, java.lang.String r27, java.lang.String r28, java.lang.String r29, java.lang.String r30, java.lang.String r31) {
        /*
            Method dump skipped, instructions count: 683
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.microsoft.identity.common.java.cache.AbstractAccountCredentialCache.getCredentialsFilteredByInternal(java.util.List, java.lang.String, java.lang.String, com.microsoft.identity.common.java.dto.CredentialType, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String):java.util.List");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Class<? extends Credential> getTargetClassForCredentialType(String str, @NonNull CredentialType credentialType) {
        if (credentialType != null) {
            switch (AnonymousClass1.$SwitchMap$com$microsoft$identity$common$java$dto$CredentialType[credentialType.ordinal()]) {
                case 1:
                case 2:
                    return AccessTokenRecord.class;
                case 3:
                    return RefreshTokenRecord.class;
                case 4:
                case 5:
                    return IdTokenRecord.class;
                case 6:
                    return PrimaryRefreshTokenRecord.class;
                default:
                    String str2 = TAG;
                    Logger.warn(str2, "Could not match CredentialType to class. Did you forget to update this method with a new type?");
                    if (str != null) {
                        Logger.warnPII(str2, "Sought key was: [" + str + b9.i.f23668e);
                    }
                    return null;
            }
        }
        throw new NullPointerException("targetType is marked non-null but is null");
    }
}
