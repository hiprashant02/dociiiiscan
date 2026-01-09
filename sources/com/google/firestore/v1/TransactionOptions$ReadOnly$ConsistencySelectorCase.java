package com.google.firestore.v1;
/* loaded from: classes2.dex */
public enum TransactionOptions$ReadOnly$ConsistencySelectorCase {
    READ_TIME(2),
    CONSISTENCYSELECTOR_NOT_SET(0);
    
    private final int value;

    TransactionOptions$ReadOnly$ConsistencySelectorCase(int i10) {
        this.value = i10;
    }

    public static TransactionOptions$ReadOnly$ConsistencySelectorCase forNumber(int i10) {
        if (i10 != 0) {
            if (i10 != 2) {
                return null;
            }
            return READ_TIME;
        }
        return CONSISTENCYSELECTOR_NOT_SET;
    }

    public int getNumber() {
        return this.value;
    }

    @Deprecated
    public static TransactionOptions$ReadOnly$ConsistencySelectorCase valueOf(int i10) {
        return forNumber(i10);
    }
}
