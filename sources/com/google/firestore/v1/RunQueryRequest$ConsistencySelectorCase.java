package com.google.firestore.v1;
/* loaded from: classes2.dex */
public enum RunQueryRequest$ConsistencySelectorCase {
    TRANSACTION(5),
    NEW_TRANSACTION(6),
    READ_TIME(7),
    CONSISTENCYSELECTOR_NOT_SET(0);
    
    private final int value;

    RunQueryRequest$ConsistencySelectorCase(int i10) {
        this.value = i10;
    }

    public static RunQueryRequest$ConsistencySelectorCase forNumber(int i10) {
        if (i10 != 0) {
            if (i10 != 5) {
                if (i10 != 6) {
                    if (i10 != 7) {
                        return null;
                    }
                    return READ_TIME;
                }
                return NEW_TRANSACTION;
            }
            return TRANSACTION;
        }
        return CONSISTENCYSELECTOR_NOT_SET;
    }

    public int getNumber() {
        return this.value;
    }

    @Deprecated
    public static RunQueryRequest$ConsistencySelectorCase valueOf(int i10) {
        return forNumber(i10);
    }
}
