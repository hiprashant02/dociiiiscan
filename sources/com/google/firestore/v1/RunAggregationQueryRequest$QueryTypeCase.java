package com.google.firestore.v1;
/* loaded from: classes2.dex */
public enum RunAggregationQueryRequest$QueryTypeCase {
    STRUCTURED_AGGREGATION_QUERY(2),
    QUERYTYPE_NOT_SET(0);
    
    private final int value;

    RunAggregationQueryRequest$QueryTypeCase(int i10) {
        this.value = i10;
    }

    public static RunAggregationQueryRequest$QueryTypeCase forNumber(int i10) {
        if (i10 != 0) {
            if (i10 != 2) {
                return null;
            }
            return STRUCTURED_AGGREGATION_QUERY;
        }
        return QUERYTYPE_NOT_SET;
    }

    public int getNumber() {
        return this.value;
    }

    @Deprecated
    public static RunAggregationQueryRequest$QueryTypeCase valueOf(int i10) {
        return forNumber(i10);
    }
}
