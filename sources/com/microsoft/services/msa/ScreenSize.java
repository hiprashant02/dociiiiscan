package com.microsoft.services.msa;

import android.app.Activity;
import android.util.Log;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
abstract class ScreenSize {
    private static final /* synthetic */ ScreenSize[] $VALUES;
    public static final ScreenSize LARGE;
    public static final ScreenSize NORMAL;
    private static final int SCREENLAYOUT_SIZE_XLARGE = 4;
    public static final ScreenSize SMALL;
    public static final ScreenSize XLARGE;

    /* renamed from: com.microsoft.services.msa.ScreenSize$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    enum AnonymousClass1 extends ScreenSize {
        AnonymousClass1(String str, int i10) {
            super(str, i10, null);
        }

        @Override // com.microsoft.services.msa.ScreenSize
        public DeviceType getDeviceType() {
            return DeviceType.PHONE;
        }
    }

    /* renamed from: com.microsoft.services.msa.ScreenSize$2  reason: invalid class name */
    /* loaded from: classes4.dex */
    enum AnonymousClass2 extends ScreenSize {
        AnonymousClass2(String str, int i10) {
            super(str, i10, null);
        }

        @Override // com.microsoft.services.msa.ScreenSize
        public DeviceType getDeviceType() {
            return DeviceType.PHONE;
        }
    }

    /* renamed from: com.microsoft.services.msa.ScreenSize$3  reason: invalid class name */
    /* loaded from: classes4.dex */
    enum AnonymousClass3 extends ScreenSize {
        AnonymousClass3(String str, int i10) {
            super(str, i10, null);
        }

        @Override // com.microsoft.services.msa.ScreenSize
        public DeviceType getDeviceType() {
            return DeviceType.TABLET;
        }
    }

    /* renamed from: com.microsoft.services.msa.ScreenSize$4  reason: invalid class name */
    /* loaded from: classes4.dex */
    enum AnonymousClass4 extends ScreenSize {
        AnonymousClass4(String str, int i10) {
            super(str, i10, null);
        }

        @Override // com.microsoft.services.msa.ScreenSize
        public DeviceType getDeviceType() {
            return DeviceType.TABLET;
        }
    }

    static {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1("SMALL", 0);
        SMALL = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2("NORMAL", 1);
        NORMAL = anonymousClass2;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(com.ironsource.mediationsdk.l.f25739b, 2);
        LARGE = anonymousClass3;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4("XLARGE", 3);
        XLARGE = anonymousClass4;
        $VALUES = new ScreenSize[]{anonymousClass1, anonymousClass2, anonymousClass3, anonymousClass4};
    }

    private ScreenSize(String str, int i10) {
    }

    public static ScreenSize determineScreenSize(Activity activity) {
        int i10 = activity.getResources().getConfiguration().screenLayout & 15;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        Log.d("Live SDK ScreenSize", "Unable to determine ScreenSize. A Normal ScreenSize will be returned.");
                        return NORMAL;
                    }
                    return XLARGE;
                }
                return LARGE;
            }
            return NORMAL;
        }
        return SMALL;
    }

    public static ScreenSize valueOf(String str) {
        return (ScreenSize) Enum.valueOf(ScreenSize.class, str);
    }

    public static ScreenSize[] values() {
        return (ScreenSize[]) $VALUES.clone();
    }

    public abstract DeviceType getDeviceType();

    /* synthetic */ ScreenSize(String str, int i10, AnonymousClass1 anonymousClass1) {
        this(str, i10);
    }
}
