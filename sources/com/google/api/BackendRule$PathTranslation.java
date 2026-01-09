package com.google.api;

import com.google.protobuf.c0;
/* loaded from: classes3.dex */
public enum BackendRule$PathTranslation implements c0.c {
    PATH_TRANSLATION_UNSPECIFIED(0),
    CONSTANT_ADDRESS(1),
    APPEND_PATH_TO_ADDRESS(2),
    UNRECOGNIZED(-1);
    
    public static final int APPEND_PATH_TO_ADDRESS_VALUE = 2;
    public static final int CONSTANT_ADDRESS_VALUE = 1;
    public static final int PATH_TRANSLATION_UNSPECIFIED_VALUE = 0;
    private static final c0.d<BackendRule$PathTranslation> internalValueMap = new a();
    private final int value;

    /* loaded from: classes3.dex */
    class a implements c0.d<BackendRule$PathTranslation> {
        a() {
        }

        @Override // com.google.protobuf.c0.d
        /* renamed from: a */
        public BackendRule$PathTranslation findValueByNumber(int i10) {
            return BackendRule$PathTranslation.forNumber(i10);
        }
    }

    /* loaded from: classes3.dex */
    private static final class b implements c0.e {

        /* renamed from: a  reason: collision with root package name */
        static final c0.e f18126a = new b();

        private b() {
        }

        @Override // com.google.protobuf.c0.e
        public boolean isInRange(int i10) {
            if (BackendRule$PathTranslation.forNumber(i10) != null) {
                return true;
            }
            return false;
        }
    }

    BackendRule$PathTranslation(int i10) {
        this.value = i10;
    }

    public static BackendRule$PathTranslation forNumber(int i10) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    return null;
                }
                return APPEND_PATH_TO_ADDRESS;
            }
            return CONSTANT_ADDRESS;
        }
        return PATH_TRANSLATION_UNSPECIFIED;
    }

    public static c0.d<BackendRule$PathTranslation> internalGetValueMap() {
        return internalValueMap;
    }

    public static c0.e internalGetVerifier() {
        return b.f18126a;
    }

    @Override // com.google.protobuf.c0.c
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static BackendRule$PathTranslation valueOf(int i10) {
        return forNumber(i10);
    }
}
