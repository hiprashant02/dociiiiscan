package com.ironsource;

import com.ironsource.bi;
import com.ironsource.mediationsdk.IronSource;
import com.unity3d.mediation.LevelPlay;
import java.util.HashMap;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes4.dex */
public class ss implements bi, bi.a {

    /* renamed from: c  reason: collision with root package name */
    private static final int f27650c = 1;

    /* renamed from: a  reason: collision with root package name */
    private final Map<IronSource.AD_UNIT, Integer> f27651a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private final ik f27652b = new ik();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f27653a;

        static {
            int[] iArr = new int[IronSource.AD_UNIT.values().length];
            f27653a = iArr;
            try {
                iArr[IronSource.AD_UNIT.REWARDED_VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f27653a[IronSource.AD_UNIT.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f27653a[IronSource.AD_UNIT.BANNER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f27653a[IronSource.AD_UNIT.NATIVE_AD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ss() {
        for (IronSource.AD_UNIT ad_unit : IronSource.AD_UNIT.values()) {
            a(ad_unit, 1);
        }
    }

    @Override // com.ironsource.bi
    public synchronized int a(IronSource.AD_UNIT ad_unit) {
        int i10 = -1;
        if (ad_unit == null) {
            return -1;
        }
        Integer num = this.f27651a.get(ad_unit);
        if (num != null) {
            i10 = num.intValue();
        }
        return i10;
    }

    @Override // com.ironsource.bi.a
    public synchronized void b(IronSource.AD_UNIT ad_unit) {
        if (ad_unit == null) {
            return;
        }
        a(ad_unit, this.f27651a.get(ad_unit).intValue() + 1);
    }

    @Override // com.ironsource.bi
    public int a(LevelPlay.AdFormat adFormat) {
        if (adFormat == null) {
            return -1;
        }
        return a(com.unity3d.mediation.a.a(adFormat)) - 1;
    }

    private void a(IronSource.AD_UNIT ad_unit, int i10) {
        this.f27651a.put(ad_unit, Integer.valueOf(i10));
        int i11 = a.f27653a[ad_unit.ordinal()];
        if (i11 == 1) {
            this.f27652b.d(i10);
        } else if (i11 == 2) {
            this.f27652b.b(i10);
        } else if (i11 == 3) {
            this.f27652b.a(i10);
        } else if (i11 != 4) {
        } else {
            this.f27652b.c(i10);
        }
    }
}
