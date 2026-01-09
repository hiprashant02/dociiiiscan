package com.google.firestore.v1;
/* loaded from: classes2.dex */
public enum GetDocumentRequest$ConsistencySelectorCase {
    TRANSACTION(3),
    READ_TIME(5),
    CONSISTENCYSELECTOR_NOT_SET(0);
    
    private final int value;

    GetDocumentRequest$ConsistencySelectorCase(int i10) {
        this.value = i10;
    }

    public static GetDocumentRequest$ConsistencySelectorCase forNumber(int i10) {
        if (i10 != 0) {
            if (i10 != 3) {
                if (i10 != 5) {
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
    public static GetDocumentRequest$ConsistencySelectorCase valueOf(int i10) {
        return forNumber(i10);
    }
}
