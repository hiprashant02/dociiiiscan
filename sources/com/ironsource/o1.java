package com.ironsource;

import com.ironsource.e2;
import com.ironsource.i7;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.td;
import com.ironsource.wt;
import com.unity3d.mediation.LevelPlay;
import com.unity3d.mediation.LevelPlayAdSize;
import java.util.Map;
import java.util.concurrent.TimeUnit;
/* loaded from: classes4.dex */
public class o1 extends wl {

    /* renamed from: b */
    private final IronSource.AD_UNIT f26443b;

    /* renamed from: c */
    private final wt.b f26444c;

    /* renamed from: d */
    private final ac f26445d;

    /* renamed from: e */
    private final xh f26446e;

    /* renamed from: f */
    private final long f26447f;

    /* loaded from: classes4.dex */
    public static final class a {

        /* renamed from: a */
        public static final a f26448a = new a();

        private a() {
        }

        public static final o1 a(IronSource.AD_UNIT adFormat, e2.b level) {
            kotlin.jvm.internal.r.g(adFormat, "adFormat");
            kotlin.jvm.internal.r.g(level, "level");
            return new o1(adFormat, level);
        }
    }

    public o1(IronSource.AD_UNIT adFormat, e2.b level) {
        kotlin.jvm.internal.r.g(adFormat, "adFormat");
        kotlin.jvm.internal.r.g(level, "level");
        this.f26446e = nm.f26352r.d().t();
        this.f26447f = TimeUnit.HOURS.toMillis(1L);
        this.f26443b = adFormat;
        this.f26445d = new ac(adFormat, level, null, null, 12, null);
        wt.b a10 = wt.a(adFormat);
        kotlin.jvm.internal.r.f(a10, "createLogFactory(adFormat)");
        this.f26444c = a10;
    }

    public final ISBannerSize a(LevelPlayAdSize adSize) {
        kotlin.jvm.internal.r.g(adSize, "adSize");
        return new l1().b(adSize);
    }

    public final long b(LevelPlay.AdFormat adFormat) {
        kotlin.jvm.internal.r.g(adFormat, "adFormat");
        fl a10 = this.f26446e.a();
        return a10 != null ? a10.b(adFormat) : this.f26447f;
    }

    public final String c() {
        return a(this, (String) null, (String) null, 3, (Object) null);
    }

    protected final IronSource.AD_UNIT d() {
        return this.f26443b;
    }

    public final ac e() {
        return this.f26445d;
    }

    public final int f() {
        return nm.f26352r.d().k().a(this.f26443b);
    }

    public final boolean g() {
        return nm.f26352r.d().t().c();
    }

    public o1(o1 adTools, e2.b level) {
        kotlin.jvm.internal.r.g(adTools, "adTools");
        kotlin.jvm.internal.r.g(level, "level");
        this.f26446e = nm.f26352r.d().t();
        this.f26447f = TimeUnit.HOURS.toMillis(1L);
        IronSource.AD_UNIT ad_unit = adTools.f26443b;
        this.f26443b = ad_unit;
        this.f26444c = adTools.f26444c;
        this.f26445d = new ac(ad_unit, level, adTools.f26445d.c(), null, 8, null);
    }

    public final Placement a(LevelPlay.AdFormat adFormat, String str) {
        fl a10;
        kotlin.jvm.internal.r.g(adFormat, "adFormat");
        if (str == null || (a10 = this.f26446e.a()) == null) {
            return null;
        }
        return a10.b(adFormat, str);
    }

    public final i7.b b(String adUnitId) {
        kotlin.jvm.internal.r.g(adUnitId, "adUnitId");
        fl a10 = this.f26446e.a();
        if (a10 != null) {
            return a10.a(adUnitId);
        }
        throw new IllegalStateException("Error getting sdk configurations");
    }

    public final String c(String str) {
        return a(this, str, (String) null, 2, (Object) null);
    }

    public final Placement d(String placementName) {
        kotlin.jvm.internal.r.g(placementName, "placementName");
        fl a10 = this.f26446e.a();
        if (a10 != null) {
            Placement b10 = a10.b(LevelPlay.AdFormat.NATIVE_AD, placementName);
            if (b10 != null) {
                return b10;
            }
            throw new IllegalStateException("Error getting sdk configurations");
        }
        throw new IllegalStateException("Error getting sdk configurations");
    }

    public final Placement a(String placementName) {
        kotlin.jvm.internal.r.g(placementName, "placementName");
        fl a10 = this.f26446e.a();
        if (a10 != null) {
            Placement b10 = a10.b(LevelPlay.AdFormat.BANNER, placementName);
            if (b10 != null) {
                return b10;
            }
            throw new IllegalStateException("Error getting placement");
        }
        throw new IllegalStateException("Error getting sdk configurations");
    }

    public final com.ironsource.lifecycle.b b() {
        com.ironsource.lifecycle.b d10 = com.ironsource.lifecycle.b.d();
        kotlin.jvm.internal.r.f(d10, "getInstance()");
        return d10;
    }

    public static /* synthetic */ String a(o1 o1Var, String str, String str2, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 1) != 0) {
                str = null;
            }
            if ((i10 & 2) != 0) {
                str2 = null;
            }
            return o1Var.a(str, str2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createLogMessage");
    }

    public final td.a b(LevelPlay.AdFormat adFormat, String adUnitId) {
        kotlin.jvm.internal.r.g(adFormat, "adFormat");
        kotlin.jvm.internal.r.g(adUnitId, "adUnitId");
        fl a10 = this.f26446e.a();
        if (a10 != null) {
            return a10.a(adFormat, adUnitId);
        }
        throw new IllegalStateException("Error getting sdk configurations");
    }

    public final String a(String str, String str2) {
        String a10 = this.f26444c.a(str, str2);
        kotlin.jvm.internal.r.f(a10, "logFactory.createLogMessage(message, suffix)");
        return a10;
    }

    public final void a(Map<String, Object> data, ISBannerSize size) {
        kotlin.jvm.internal.r.g(data, "data");
        kotlin.jvm.internal.r.g(size, "size");
        com.ironsource.mediationsdk.l.a(data, size);
    }
}
