package com.google.firestore.v1;
/* loaded from: classes2.dex */
public enum StructuredAggregationQuery$QueryTypeCase {
    STRUCTURED_QUERY(1),
    QUERYTYPE_NOT_SET(0);
    
    private final int value;

    StructuredAggregationQuery$QueryTypeCase(int i10) {
        this.value = i10;
    }

    public static StructuredAggregationQuery$QueryTypeCase forNumber(int i10) {
        if (i10 != 0) {
            if (i10 != 1) {
                return null;
            }
            return STRUCTURED_QUERY;
        }
        return QUERYTYPE_NOT_SET;
    }

    public int getNumber() {
        return this.value;
    }

    @Deprecated
    public static StructuredAggregationQuery$QueryTypeCase valueOf(int i10) {
        return forNumber(i10);
    }
}
