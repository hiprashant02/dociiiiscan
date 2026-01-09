package com.afollestad.materialdialogs;
/* loaded from: classes.dex */
public enum GravityEnum {
    START,
    CENTER,
    END;
    
    private static final boolean HAS_RTL = true;

    /* loaded from: classes.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f8319a;

        static {
            int[] iArr = new int[GravityEnum.values().length];
            f8319a = iArr;
            try {
                iArr[GravityEnum.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8319a[GravityEnum.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8319a[GravityEnum.END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public int getGravityInt() {
        int i10 = a.f8319a[ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                return 1;
            }
            if (i10 == 3) {
                if (HAS_RTL) {
                    return 8388613;
                }
                return 5;
            }
            throw new IllegalStateException("Invalid gravity constant");
        } else if (!HAS_RTL) {
            return 3;
        } else {
            return 8388611;
        }
    }

    public int getTextAlignment() {
        int i10 = a.f8319a[ordinal()];
        if (i10 != 2) {
            if (i10 != 3) {
                return 5;
            }
            return 6;
        }
        return 4;
    }
}
