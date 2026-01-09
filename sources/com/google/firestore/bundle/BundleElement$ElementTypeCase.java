package com.google.firestore.bundle;
/* loaded from: classes2.dex */
public enum BundleElement$ElementTypeCase {
    METADATA(1),
    NAMED_QUERY(2),
    DOCUMENT_METADATA(3),
    DOCUMENT(4),
    ELEMENTTYPE_NOT_SET(0);
    
    private final int value;

    BundleElement$ElementTypeCase(int i10) {
        this.value = i10;
    }

    public static BundleElement$ElementTypeCase forNumber(int i10) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            return null;
                        }
                        return DOCUMENT;
                    }
                    return DOCUMENT_METADATA;
                }
                return NAMED_QUERY;
            }
            return METADATA;
        }
        return ELEMENTTYPE_NOT_SET;
    }

    public int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BundleElement$ElementTypeCase valueOf(int i10) {
        return forNumber(i10);
    }
}
