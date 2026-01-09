package com.google.firestore.v1;
/* loaded from: classes2.dex */
public enum BatchGetDocumentsRequest$ConsistencySelectorCase {
    TRANSACTION(4),
    NEW_TRANSACTION(5),
    READ_TIME(7),
    CONSISTENCYSELECTOR_NOT_SET(0);
    
    private final int value;

    BatchGetDocumentsRequest$ConsistencySelectorCase(int i10) {
        this.value = i10;
    }

    public static BatchGetDocumentsRequest$ConsistencySelectorCase forNumber(int i10) {
        if (i10 != 0) {
            if (i10 != 7) {
                if (i10 != 4) {
                    if (i10 != 5) {
                        return null;
                    }
                    return NEW_TRANSACTION;
                }
                return TRANSACTION;
            }
            return READ_TIME;
        }
        return CONSISTENCYSELECTOR_NOT_SET;
    }

    public int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BatchGetDocumentsRequest$ConsistencySelectorCase valueOf(int i10) {
        return forNumber(i10);
    }
}
