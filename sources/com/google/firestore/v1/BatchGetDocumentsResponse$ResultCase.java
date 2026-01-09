package com.google.firestore.v1;
/* loaded from: classes2.dex */
public enum BatchGetDocumentsResponse$ResultCase {
    FOUND(1),
    MISSING(2),
    RESULT_NOT_SET(0);
    
    private final int value;

    BatchGetDocumentsResponse$ResultCase(int i10) {
        this.value = i10;
    }

    public static BatchGetDocumentsResponse$ResultCase forNumber(int i10) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    return null;
                }
                return MISSING;
            }
            return FOUND;
        }
        return RESULT_NOT_SET;
    }

    public int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BatchGetDocumentsResponse$ResultCase valueOf(int i10) {
        return forNumber(i10);
    }
}
