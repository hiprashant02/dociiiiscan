package com.google.api;

import com.google.protobuf.c0;
/* loaded from: classes3.dex */
public enum LaunchStage implements c0.c {
    LAUNCH_STAGE_UNSPECIFIED(0),
    EARLY_ACCESS(1),
    ALPHA(2),
    BETA(3),
    GA(4),
    DEPRECATED(5),
    UNRECOGNIZED(-1);
    
    public static final int ALPHA_VALUE = 2;
    public static final int BETA_VALUE = 3;
    public static final int DEPRECATED_VALUE = 5;
    public static final int EARLY_ACCESS_VALUE = 1;
    public static final int GA_VALUE = 4;
    public static final int LAUNCH_STAGE_UNSPECIFIED_VALUE = 0;
    private static final c0.d<LaunchStage> internalValueMap = new a();
    private final int value;

    /* loaded from: classes3.dex */
    class a implements c0.d<LaunchStage> {
        a() {
        }

        @Override // com.google.protobuf.c0.d
        /* renamed from: a */
        public LaunchStage findValueByNumber(int i10) {
            return LaunchStage.forNumber(i10);
        }
    }

    /* loaded from: classes3.dex */
    private static final class b implements c0.e {

        /* renamed from: a  reason: collision with root package name */
        static final c0.e f18130a = new b();

        private b() {
        }

        @Override // com.google.protobuf.c0.e
        public boolean isInRange(int i10) {
            if (LaunchStage.forNumber(i10) != null) {
                return true;
            }
            return false;
        }
    }

    LaunchStage(int i10) {
        this.value = i10;
    }

    public static LaunchStage forNumber(int i10) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            if (i10 != 5) {
                                return null;
                            }
                            return DEPRECATED;
                        }
                        return GA;
                    }
                    return BETA;
                }
                return ALPHA;
            }
            return EARLY_ACCESS;
        }
        return LAUNCH_STAGE_UNSPECIFIED;
    }

    public static c0.d<LaunchStage> internalGetValueMap() {
        return internalValueMap;
    }

    public static c0.e internalGetVerifier() {
        return b.f18130a;
    }

    @Override // com.google.protobuf.c0.c
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static LaunchStage valueOf(int i10) {
        return forNumber(i10);
    }
}
