package com.microsoft.identity.client;

import com.microsoft.identity.common.java.providers.oauth2.OpenIdConnectPromptParameter;
import java.util.Locale;
/* loaded from: classes4.dex */
public enum Prompt {
    SELECT_ACCOUNT,
    LOGIN,
    CONSENT,
    CREATE,
    WHEN_REQUIRED;

    /* renamed from: com.microsoft.identity.client.Prompt$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$microsoft$identity$client$Prompt;

        static {
            int[] iArr = new int[Prompt.values().length];
            $SwitchMap$com$microsoft$identity$client$Prompt = iArr;
            try {
                iArr[Prompt.SELECT_ACCOUNT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$microsoft$identity$client$Prompt[Prompt.LOGIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$microsoft$identity$client$Prompt[Prompt.CONSENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$microsoft$identity$client$Prompt[Prompt.WHEN_REQUIRED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$microsoft$identity$client$Prompt[Prompt.CREATE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public OpenIdConnectPromptParameter toOpenIdConnectPromptParameter() {
        int i10 = AnonymousClass1.$SwitchMap$com$microsoft$identity$client$Prompt[ordinal()];
        if (i10 != 2) {
            if (i10 != 3) {
                if (i10 != 4) {
                    if (i10 != 5) {
                        return OpenIdConnectPromptParameter.SELECT_ACCOUNT;
                    }
                    return OpenIdConnectPromptParameter.CREATE;
                }
                return OpenIdConnectPromptParameter.UNSET;
            }
            return OpenIdConnectPromptParameter.CONSENT;
        }
        return OpenIdConnectPromptParameter.LOGIN;
    }

    @Override // java.lang.Enum
    public String toString() {
        int i10 = AnonymousClass1.$SwitchMap$com$microsoft$identity$client$Prompt[ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        if (i10 == 5) {
                            return CREATE.name().toLowerCase(Locale.ROOT);
                        }
                        throw new IllegalArgumentException();
                    }
                    return WHEN_REQUIRED.name().toLowerCase(Locale.ROOT);
                }
                return CONSENT.name().toLowerCase(Locale.ROOT);
            }
            return LOGIN.name().toLowerCase(Locale.ROOT);
        }
        return SELECT_ACCOUNT.name().toLowerCase(Locale.ROOT);
    }
}
