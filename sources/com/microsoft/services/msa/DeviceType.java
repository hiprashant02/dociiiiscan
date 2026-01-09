package com.microsoft.services.msa;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
abstract class DeviceType {
    private static final /* synthetic */ DeviceType[] $VALUES;
    public static final DeviceType PHONE;
    public static final DeviceType TABLET;

    /* renamed from: com.microsoft.services.msa.DeviceType$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    enum AnonymousClass1 extends DeviceType {
        AnonymousClass1(String str, int i10) {
            super(str, i10, null);
        }

        @Override // com.microsoft.services.msa.DeviceType
        public OAuth$DisplayType getDisplayParameter() {
            return OAuth$DisplayType.ANDROID_PHONE;
        }
    }

    /* renamed from: com.microsoft.services.msa.DeviceType$2  reason: invalid class name */
    /* loaded from: classes4.dex */
    enum AnonymousClass2 extends DeviceType {
        AnonymousClass2(String str, int i10) {
            super(str, i10, null);
        }

        @Override // com.microsoft.services.msa.DeviceType
        public OAuth$DisplayType getDisplayParameter() {
            return OAuth$DisplayType.ANDROID_TABLET;
        }
    }

    static {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1("PHONE", 0);
        PHONE = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2("TABLET", 1);
        TABLET = anonymousClass2;
        $VALUES = new DeviceType[]{anonymousClass1, anonymousClass2};
    }

    private DeviceType(String str, int i10) {
    }

    public static DeviceType valueOf(String str) {
        return (DeviceType) Enum.valueOf(DeviceType.class, str);
    }

    public static DeviceType[] values() {
        return (DeviceType[]) $VALUES.clone();
    }

    public abstract OAuth$DisplayType getDisplayParameter();

    /* synthetic */ DeviceType(String str, int i10, AnonymousClass1 anonymousClass1) {
        this(str, i10);
    }
}
