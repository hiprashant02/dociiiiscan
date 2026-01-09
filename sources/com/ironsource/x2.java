package com.ironsource;

import com.ironsource.ge;
import com.ironsource.mediationsdk.IronSource;
import kotlin.NoWhenBranchMatchedException;
/* loaded from: classes4.dex */
public final class x2 {

    /* renamed from: a  reason: collision with root package name */
    public static final x2 f28329a = new x2();

    /* loaded from: classes4.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f28330a;

        static {
            int[] iArr = new int[IronSource.AD_UNIT.values().length];
            try {
                iArr[IronSource.AD_UNIT.REWARDED_VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IronSource.AD_UNIT.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IronSource.AD_UNIT.BANNER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[IronSource.AD_UNIT.NATIVE_AD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f28330a = iArr;
        }
    }

    private x2() {
    }

    public static final ge.a a(IronSource.AD_UNIT adUnit) {
        kotlin.jvm.internal.r.g(adUnit, "adUnit");
        int i10 = a.f28330a[adUnit.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 == 4) {
                        return ge.a.NATIVE_AD;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return ge.a.BANNER;
            }
            return ge.a.INTERSTITIAL;
        }
        return ge.a.REWARDED_VIDEO;
    }
}
