package com.google.firestore.v1;
/* loaded from: classes2.dex */
public enum StructuredAggregationQuery$Aggregation$OperatorCase {
    COUNT(1),
    OPERATOR_NOT_SET(0);
    
    private final int value;

    StructuredAggregationQuery$Aggregation$OperatorCase(int i10) {
        this.value = i10;
    }

    public static StructuredAggregationQuery$Aggregation$OperatorCase forNumber(int i10) {
        if (i10 != 0) {
            if (i10 != 1) {
                return null;
            }
            return COUNT;
        }
        return OPERATOR_NOT_SET;
    }

    public int getNumber() {
        return this.value;
    }

    @Deprecated
    public static StructuredAggregationQuery$Aggregation$OperatorCase valueOf(int i10) {
        return forNumber(i10);
    }
}
