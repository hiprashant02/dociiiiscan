package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.model.Placement;
import com.unity3d.mediation.LevelPlay;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;
/* loaded from: classes4.dex */
public class f1 {

    /* renamed from: a  reason: collision with root package name */
    private final IronSource.AD_UNIT f24295a;

    /* renamed from: b  reason: collision with root package name */
    private final UUID f24296b;

    /* renamed from: c  reason: collision with root package name */
    private final String f24297c;

    /* renamed from: d  reason: collision with root package name */
    private Placement f24298d;

    /* renamed from: e  reason: collision with root package name */
    private final fu f24299e;

    /* loaded from: classes4.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f24300a;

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
            f24300a = iArr;
        }
    }

    public f1(IronSource.AD_UNIT adFormat, UUID adId, String adUnitId, Placement placement, fu fuVar) {
        kotlin.jvm.internal.r.g(adFormat, "adFormat");
        kotlin.jvm.internal.r.g(adId, "adId");
        kotlin.jvm.internal.r.g(adUnitId, "adUnitId");
        this.f24295a = adFormat;
        this.f24296b = adId;
        this.f24297c = adUnitId;
        this.f24298d = placement;
        this.f24299e = fuVar;
    }

    public final IronSource.AD_UNIT a() {
        return this.f24295a;
    }

    public final UUID b() {
        return this.f24296b;
    }

    public final String c() {
        return this.f24297c;
    }

    public final LevelPlay.AdFormat d() {
        int i10 = a.f24300a[this.f24295a.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 == 4) {
                        return LevelPlay.AdFormat.NATIVE_AD;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return LevelPlay.AdFormat.BANNER;
            }
            return LevelPlay.AdFormat.INTERSTITIAL;
        }
        return LevelPlay.AdFormat.REWARDED;
    }

    public final Placement e() {
        return this.f24298d;
    }

    public final fu f() {
        return this.f24299e;
    }

    public /* synthetic */ f1(IronSource.AD_UNIT ad_unit, UUID uuid, String str, Placement placement, fu fuVar, int i10, kotlin.jvm.internal.j jVar) {
        this(ad_unit, uuid, str, (i10 & 8) != 0 ? null : placement, (i10 & 16) != 0 ? null : fuVar);
    }

    public final void a(Placement placement) {
        this.f24298d = placement;
    }
}
