package com.google.api;
/* loaded from: classes3.dex */
public enum HttpRule$PatternCase {
    GET(2),
    PUT(3),
    POST(4),
    DELETE(5),
    PATCH(6),
    CUSTOM(8),
    PATTERN_NOT_SET(0);
    
    private final int value;

    HttpRule$PatternCase(int i10) {
        this.value = i10;
    }

    public static HttpRule$PatternCase forNumber(int i10) {
        if (i10 != 0) {
            if (i10 != 8) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            if (i10 != 5) {
                                if (i10 != 6) {
                                    return null;
                                }
                                return PATCH;
                            }
                            return DELETE;
                        }
                        return POST;
                    }
                    return PUT;
                }
                return GET;
            }
            return CUSTOM;
        }
        return PATTERN_NOT_SET;
    }

    public int getNumber() {
        return this.value;
    }

    @Deprecated
    public static HttpRule$PatternCase valueOf(int i10) {
        return forNumber(i10);
    }
}
