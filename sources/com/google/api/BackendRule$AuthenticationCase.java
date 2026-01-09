package com.google.api;
/* loaded from: classes3.dex */
public enum BackendRule$AuthenticationCase {
    JWT_AUDIENCE(7),
    DISABLE_AUTH(8),
    AUTHENTICATION_NOT_SET(0);
    
    private final int value;

    BackendRule$AuthenticationCase(int i10) {
        this.value = i10;
    }

    public static BackendRule$AuthenticationCase forNumber(int i10) {
        if (i10 != 0) {
            if (i10 != 7) {
                if (i10 != 8) {
                    return null;
                }
                return DISABLE_AUTH;
            }
            return JWT_AUDIENCE;
        }
        return AUTHENTICATION_NOT_SET;
    }

    public int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BackendRule$AuthenticationCase valueOf(int i10) {
        return forNumber(i10);
    }
}
