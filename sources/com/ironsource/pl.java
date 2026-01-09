package com.ironsource;

import com.ironsource.mediationsdk.ads.nativead.AdapterNativeAdData;
import com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdDataInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinder;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.ol;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import java.util.UUID;
/* loaded from: classes4.dex */
public final class pl extends cl implements xm {

    /* renamed from: d */
    private final UUID f26685d;

    /* renamed from: e */
    private final nl f26686e;

    /* renamed from: f */
    private um f26687f;

    /* renamed from: g */
    private String f26688g;

    /* renamed from: h */
    private Placement f26689h;

    /* renamed from: i */
    private rl f26690i;

    /* renamed from: j */
    private AdapterNativeAdData f26691j;

    /* renamed from: k */
    private AdapterNativeAdViewBinder f26692k;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public pl(java.util.UUID r4, com.ironsource.nl r5) {
        /*
            r3 = this;
            java.lang.String r0 = "adId"
            kotlin.jvm.internal.r.g(r4, r0)
            java.lang.String r0 = "nativeAd"
            kotlin.jvm.internal.r.g(r5, r0)
            com.ironsource.o1 r0 = new com.ironsource.o1
            com.ironsource.mediationsdk.IronSource$AD_UNIT r1 = com.ironsource.mediationsdk.IronSource.AD_UNIT.NATIVE_AD
            com.ironsource.e2$b r2 = com.ironsource.e2.b.MEDIATION
            r0.<init>(r1, r2)
            r3.<init>(r0)
            r3.f26685d = r4
            r3.f26686e = r5
            java.lang.String r5 = ""
            r3.f26688g = r5
            com.ironsource.o1 r5 = r3.a()
            com.ironsource.ac r5 = r5.e()
            com.ironsource.o r0 = new com.ironsource.o
            java.lang.String r2 = r3.b()
            r0.<init>(r1, r4, r2)
            r5.a(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.pl.<init>(java.util.UUID, com.ironsource.nl):void");
    }

    public static final void a(pl this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        IronLog.API.info(String.valueOf(this$0));
        try {
            um umVar = this$0.f26687f;
            if (umVar == null) {
                kotlin.jvm.internal.r.x("nativeAdController");
                umVar = null;
            }
            umVar.j();
            this$0.f26690i = null;
        } catch (Throwable th2) {
            o9.d().a(th2);
            IronLog.API.error("destroyNativeAd()");
        }
    }

    public static final void b(pl this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        um umVar = null;
        if (this$0.c()) {
            IronLog.INTERNAL.warning(o1.a(this$0.a(), "Native ad load already called", (String) null, 2, (Object) null));
            return;
        }
        this$0.a(true);
        if (this$0.d()) {
            um umVar2 = this$0.f26687f;
            if (umVar2 == null) {
                kotlin.jvm.internal.r.x("nativeAdController");
            } else {
                umVar = umVar2;
            }
            umVar.k();
        }
    }

    @Override // com.ironsource.cl
    public boolean d() {
        this.f26687f = e();
        return true;
    }

    public final AdapterNativeAdViewBinder l() {
        return this.f26692k;
    }

    public final String m() {
        AdapterNativeAdData adapterNativeAdData = this.f26691j;
        if (adapterNativeAdData != null) {
            return adapterNativeAdData.getTitle();
        }
        return null;
    }

    public final void n() {
        a(new f00(this));
    }

    @Override // com.ironsource.xm
    public void onNativeAdLoadFailed(IronSourceError ironSourceError) {
        String uuid = this.f26685d.toString();
        kotlin.jvm.internal.r.f(uuid, "adId.toString()");
        b(new i00(this, new LevelPlayAdError(ironSourceError, uuid, b())));
    }

    public /* synthetic */ pl(UUID uuid, nl nlVar, int i10, kotlin.jvm.internal.j jVar) {
        this((i10 & 1) != 0 ? mf.f26096a.a() : uuid, nlVar);
    }

    public static final void a(pl this$0, rl rlVar) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.f26690i = rlVar;
    }

    public static final void b(pl this$0, LevelPlayAdInfo adInfo) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(adInfo, "$adInfo");
        rl rlVar = this$0.f26690i;
        if (rlVar != null) {
            rlVar.c(this$0.f26686e, adInfo);
        }
    }

    private final um e() {
        this.f26689h = a().d(this.f26688g);
        UUID uuid = this.f26685d;
        String b10 = b();
        Placement placement = this.f26689h;
        if (placement == null) {
            kotlin.jvm.internal.r.x("placement");
            placement = null;
        }
        en enVar = new en(uuid, b10, placement);
        a(enVar);
        return new um(this, a(), enVar);
    }

    public final void f() {
        a(new k00(this));
    }

    public final UUID g() {
        return this.f26685d;
    }

    public final String h() {
        AdapterNativeAdData adapterNativeAdData = this.f26691j;
        if (adapterNativeAdData != null) {
            return adapterNativeAdData.getAdvertiser();
        }
        return null;
    }

    public final String i() {
        AdapterNativeAdData adapterNativeAdData = this.f26691j;
        if (adapterNativeAdData != null) {
            return adapterNativeAdData.getBody();
        }
        return null;
    }

    public final String j() {
        AdapterNativeAdData adapterNativeAdData = this.f26691j;
        if (adapterNativeAdData != null) {
            return adapterNativeAdData.getCallToAction();
        }
        return null;
    }

    public final ol.a k() {
        NativeAdDataInterface.Image icon;
        AdapterNativeAdData adapterNativeAdData = this.f26691j;
        if (adapterNativeAdData == null || (icon = adapterNativeAdData.getIcon()) == null) {
            return null;
        }
        return new ol.a(icon.getDrawable(), icon.getUri());
    }

    public static final void a(pl this$0, LevelPlayAdError levelPlayError) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(levelPlayError, "$levelPlayError");
        rl rlVar = this$0.f26690i;
        if (rlVar != null) {
            rlVar.a(this$0.f26686e, levelPlayError);
        }
    }

    @Override // com.ironsource.xm
    public void b(LevelPlayAdInfo adInfo) {
        kotlin.jvm.internal.r.g(adInfo, "adInfo");
        IronLog.CALLBACK.info(String.valueOf(this));
        rm rmVar = new rm();
        um umVar = this.f26687f;
        if (umVar == null) {
            kotlin.jvm.internal.r.x("nativeAdController");
            umVar = null;
        }
        umVar.a(rmVar);
        this.f26691j = rmVar.a();
        this.f26692k = rmVar.b();
        b(new j00(this, adInfo));
    }

    @Override // com.ironsource.xm
    public void f(LevelPlayAdInfo adInfo) {
        kotlin.jvm.internal.r.g(adInfo, "adInfo");
        b(new g00(this, adInfo));
    }

    public static final void a(pl this$0, LevelPlayAdInfo adInfo) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(adInfo, "$adInfo");
        rl rlVar = this$0.f26690i;
        if (rlVar != null) {
            rlVar.b(this$0.f26686e, adInfo);
        }
    }

    public final void b(String placementName) {
        kotlin.jvm.internal.r.g(placementName, "placementName");
        a(new e00(this, placementName));
    }

    public static final void a(pl this$0, String placementName) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(placementName, "$placementName");
        this$0.f26688g = placementName;
    }

    public final void a(rl rlVar) {
        a(new h00(this, rlVar));
    }
}
