package com.ironsource;

import android.content.Context;
import com.ironsource.e2;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.ISContainerParams;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.wt;
import com.unity3d.mediation.LevelPlayAdSize;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
/* loaded from: classes4.dex */
public final class l1 extends wl {

    /* renamed from: b */
    private final ac f25090b;

    /* renamed from: c */
    private final wt.b f25091c;

    /* renamed from: d */
    private final xh f25092d;

    public l1() {
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.BANNER;
        this.f25090b = new ac(ad_unit, e2.b.MEDIATION, null, null, 12, null);
        wt.b a10 = wt.a(ad_unit);
        kotlin.jvm.internal.r.f(a10, "createLogFactory(IronSource.AD_UNIT.BANNER)");
        this.f25091c = a10;
        this.f25092d = nm.f26352r.d().t();
    }

    private final ISBannerSize c(LevelPlayAdSize levelPlayAdSize) {
        return kotlin.jvm.internal.r.b(levelPlayAdSize, LevelPlayAdSize.LARGE) ? new ISBannerSize(com.ironsource.mediationsdk.l.f25739b, levelPlayAdSize.getWidth(), levelPlayAdSize.getHeight()) : kotlin.jvm.internal.r.b(levelPlayAdSize, LevelPlayAdSize.MEDIUM_RECTANGLE) ? new ISBannerSize(com.ironsource.mediationsdk.l.f25740c, levelPlayAdSize.getWidth(), levelPlayAdSize.getHeight()) : kotlin.jvm.internal.r.b(levelPlayAdSize, LevelPlayAdSize.LEADERBOARD) ? new ISBannerSize(com.ironsource.mediationsdk.l.f25742e, 0, 0) : kotlin.jvm.internal.r.b(levelPlayAdSize, LevelPlayAdSize.Companion.createCustomSize(levelPlayAdSize.getWidth(), levelPlayAdSize.getHeight())) ? new ISBannerSize(levelPlayAdSize.getWidth(), levelPlayAdSize.getHeight()) : new ISBannerSize(com.ironsource.mediationsdk.l.f25738a, levelPlayAdSize.getWidth(), levelPlayAdSize.getHeight());
    }

    public final int a(int i10) {
        return com.ironsource.mediationsdk.l.a(i10);
    }

    public final ISBannerSize b(LevelPlayAdSize size) {
        kotlin.jvm.internal.r.g(size, "size");
        boolean isAdaptive = size.isAdaptive();
        if (isAdaptive) {
            return a(size);
        }
        if (isAdaptive) {
            throw new NoWhenBranchMatchedException();
        }
        return c(size);
    }

    public final boolean d() {
        return nm.f26352r.d().t().c();
    }

    private final ISBannerSize a(LevelPlayAdSize levelPlayAdSize) {
        LevelPlayAdSize fallbackAdSize$mediationsdk_release = levelPlayAdSize.getFallbackAdSize$mediationsdk_release();
        if (fallbackAdSize$mediationsdk_release == null) {
            fallbackAdSize$mediationsdk_release = LevelPlayAdSize.BANNER;
        }
        ISBannerSize b10 = b(fallbackAdSize$mediationsdk_release);
        b10.setAdaptive(true);
        b10.containerParams = new ISContainerParams(levelPlayAdSize.getWidth(), levelPlayAdSize.getHeight());
        return b10;
    }

    private final Float c() {
        fl a10 = this.f25092d.a();
        Float valueOf = a10 != null ? Float.valueOf(a10.i()) : null;
        if (valueOf == null) {
            this.f25090b.h().f("MaxScreenSizePercentageForBannerHeight is null: Error getting sdk configurations");
            return null;
        }
        return valueOf;
    }

    public final Integer b(Context context) {
        int b10;
        kotlin.jvm.internal.r.g(context, "context");
        Float c10 = c();
        if (c10 != null) {
            b10 = lk.c.b(c10.floatValue() * bb.f23708a.a(context));
            return Integer.valueOf(b10);
        }
        return null;
    }

    public static /* synthetic */ String a(l1 l1Var, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        return l1Var.a(str, str2);
    }

    public final List<LevelPlayAdSize> b() {
        fl a10 = this.f25092d.a();
        if (a10 != null) {
            return a10.h();
        }
        throw new IllegalStateException("Error getting sdk configurations");
    }

    public final String a(String str, String str2) {
        String a10 = this.f25091c.a(str, str2);
        kotlin.jvm.internal.r.f(a10, "logFactory.createLogMessage(message, suffix)");
        return a10;
    }
}
