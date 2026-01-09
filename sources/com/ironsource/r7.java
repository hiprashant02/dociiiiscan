package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.model.NetworkSettings;
/* loaded from: classes4.dex */
public final class r7 implements e3 {

    /* renamed from: a  reason: collision with root package name */
    private final s8 f26924a;

    /* renamed from: b  reason: collision with root package name */
    private final dq f26925b;

    /* renamed from: c  reason: collision with root package name */
    private final IronSource.AD_UNIT f26926c;

    /* loaded from: classes4.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f26927a;

        static {
            int[] iArr = new int[IronSource.AD_UNIT.values().length];
            try {
                iArr[IronSource.AD_UNIT.BANNER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IronSource.AD_UNIT.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IronSource.AD_UNIT.REWARDED_VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f26927a = iArr;
        }
    }

    public r7(s8 adFormatConfigurations, dq dqVar, IronSource.AD_UNIT adFormat) {
        kotlin.jvm.internal.r.g(adFormatConfigurations, "adFormatConfigurations");
        kotlin.jvm.internal.r.g(adFormat, "adFormat");
        this.f26924a = adFormatConfigurations;
        this.f26925b = dqVar;
        this.f26926c = adFormat;
    }

    @Override // com.ironsource.e3
    public vi a(zp providerName) {
        NetworkSettings b10;
        zq f10;
        kotlin.jvm.internal.r.g(providerName, "providerName");
        dq dqVar = this.f26925b;
        if (dqVar == null || (b10 = dqVar.b(providerName.value())) == null) {
            return null;
        }
        int i10 = a.f26927a[this.f26926c.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3 || (f10 = this.f26924a.f()) == null) {
                    return null;
                }
                return new mq(new c3(b10, b10.getRewardedVideoSettings(), this.f26926c), f10);
            }
            nj d10 = this.f26924a.d();
            if (d10 == null) {
                return null;
            }
            return new qj(new c3(b10, b10.getInterstitialSettings(), this.f26926c), d10);
        }
        u6 c10 = this.f26924a.c();
        if (c10 == null) {
            return null;
        }
        return new z6(new c3(b10, b10.getBannerSettings(), this.f26926c), c10);
    }
}
