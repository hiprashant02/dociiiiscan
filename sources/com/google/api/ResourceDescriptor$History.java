package com.google.api;

import com.google.protobuf.c0;
/* loaded from: classes3.dex */
public enum ResourceDescriptor$History implements c0.c {
    HISTORY_UNSPECIFIED(0),
    ORIGINALLY_SINGLE_PATTERN(1),
    FUTURE_MULTI_PATTERN(2),
    UNRECOGNIZED(-1);
    
    public static final int FUTURE_MULTI_PATTERN_VALUE = 2;
    public static final int HISTORY_UNSPECIFIED_VALUE = 0;
    public static final int ORIGINALLY_SINGLE_PATTERN_VALUE = 1;
    private static final c0.d<ResourceDescriptor$History> internalValueMap = new a();
    private final int value;

    /* loaded from: classes3.dex */
    class a implements c0.d<ResourceDescriptor$History> {
        a() {
        }

        @Override // com.google.protobuf.c0.d
        /* renamed from: a */
        public ResourceDescriptor$History findValueByNumber(int i10) {
            return ResourceDescriptor$History.forNumber(i10);
        }
    }

    /* loaded from: classes3.dex */
    private static final class b implements c0.e {

        /* renamed from: a  reason: collision with root package name */
        static final c0.e f18134a = new b();

        private b() {
        }

        @Override // com.google.protobuf.c0.e
        public boolean isInRange(int i10) {
            if (ResourceDescriptor$History.forNumber(i10) != null) {
                return true;
            }
            return false;
        }
    }

    ResourceDescriptor$History(int i10) {
        this.value = i10;
    }

    public static ResourceDescriptor$History forNumber(int i10) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    return null;
                }
                return FUTURE_MULTI_PATTERN;
            }
            return ORIGINALLY_SINGLE_PATTERN;
        }
        return HISTORY_UNSPECIFIED;
    }

    public static c0.d<ResourceDescriptor$History> internalGetValueMap() {
        return internalValueMap;
    }

    public static c0.e internalGetVerifier() {
        return b.f18134a;
    }

    @Override // com.google.protobuf.c0.c
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static ResourceDescriptor$History valueOf(int i10) {
        return forNumber(i10);
    }
}
