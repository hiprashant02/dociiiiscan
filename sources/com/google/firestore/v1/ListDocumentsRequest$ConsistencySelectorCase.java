package com.google.firestore.v1;
/* loaded from: classes2.dex */
public enum ListDocumentsRequest$ConsistencySelectorCase {
    TRANSACTION(8),
    READ_TIME(10),
    CONSISTENCYSELECTOR_NOT_SET(0);
    
    private final int value;

    ListDocumentsRequest$ConsistencySelectorCase(int i10) {
        this.value = i10;
    }

    public static ListDocumentsRequest$ConsistencySelectorCase forNumber(int i10) {
        if (i10 != 0) {
            if (i10 != 8) {
                if (i10 != 10) {
                    return null;
                }
                return READ_TIME;
            }
            return TRANSACTION;
        }
        return CONSISTENCYSELECTOR_NOT_SET;
    }

    public int getNumber() {
        return this.value;
    }

    @Deprecated
    public static ListDocumentsRequest$ConsistencySelectorCase valueOf(int i10) {
        return forNumber(i10);
    }
}
