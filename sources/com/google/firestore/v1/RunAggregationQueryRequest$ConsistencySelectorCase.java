package com.google.firestore.v1;
/* loaded from: classes2.dex */
public enum RunAggregationQueryRequest$ConsistencySelectorCase {
    TRANSACTION(4),
    NEW_TRANSACTION(5),
    READ_TIME(6),
    CONSISTENCYSELECTOR_NOT_SET(0);
    
    private final int value;

    RunAggregationQueryRequest$ConsistencySelectorCase(int i10) {
        this.value = i10;
    }

    public static RunAggregationQueryRequest$ConsistencySelectorCase forNumber(int i10) {
        if (i10 != 0) {
            if (i10 != 4) {
                if (i10 != 5) {
                    if (i10 != 6) {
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
    public static RunAggregationQueryRequest$ConsistencySelectorCase valueOf(int i10) {
        return forNumber(i10);
    }
}
