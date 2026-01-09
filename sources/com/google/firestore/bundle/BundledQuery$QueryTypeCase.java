package com.google.firestore.bundle;
/* loaded from: classes2.dex */
public enum BundledQuery$QueryTypeCase {
    STRUCTURED_QUERY(2),
    QUERYTYPE_NOT_SET(0);
    
    private final int value;

    BundledQuery$QueryTypeCase(int i10) {
        this.value = i10;
    }

    public static BundledQuery$QueryTypeCase forNumber(int i10) {
        if (i10 != 0) {
            if (i10 != 2) {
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
    public static BundledQuery$QueryTypeCase valueOf(int i10) {
        return forNumber(i10);
    }
}
