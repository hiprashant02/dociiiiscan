package com.ironsource;

import android.app.Activity;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.pd;
import com.unity3d.mediation.LevelPlayAdInfo;
/* loaded from: classes4.dex */
public final class vd implements td, pd.a, y1 {

    /* renamed from: f  reason: collision with root package name */
    public static final a f28069f = new a(null);

    /* renamed from: g  reason: collision with root package name */
    public static final String f28070g = "Fullscreen Progressive Strategy";

    /* renamed from: a  reason: collision with root package name */
    private final o1 f28071a;

    /* renamed from: b  reason: collision with root package name */
    private final qd f28072b;

    /* renamed from: c  reason: collision with root package name */
    private final sd f28073c;

    /* renamed from: d  reason: collision with root package name */
    private final ud f28074d;

    /* renamed from: e  reason: collision with root package name */
    private be f28075e;

    /* loaded from: classes4.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    public vd(o1 adTools, qd factory, sd fullscreenAdUnitListener, ud listener) {
        kotlin.jvm.internal.r.g(adTools, "adTools");
        kotlin.jvm.internal.r.g(factory, "factory");
        kotlin.jvm.internal.r.g(fullscreenAdUnitListener, "fullscreenAdUnitListener");
        kotlin.jvm.internal.r.g(listener, "listener");
        this.f28071a = adTools;
        this.f28072b = factory;
        this.f28073c = fullscreenAdUnitListener;
        this.f28074d = listener;
        this.f28075e = new wd(this, null, false, 4, null);
    }

    @Override // com.ironsource.pd.a
    public void a() {
        this.f28075e.a();
    }

    @Override // com.ironsource.y1
    public void b() {
        this.f28075e.b();
    }

    public final o1 c() {
        return this.f28071a;
    }

    public final qd d() {
        return this.f28072b;
    }

    public final sd e() {
        return this.f28073c;
    }

    public final ud f() {
        return this.f28074d;
    }

    @Override // com.ironsource.td
    public void loadAd() {
        this.f28075e.loadAd();
    }

    @Override // com.ironsource.td
    public void a(Activity activity) {
        kotlin.jvm.internal.r.g(activity, "activity");
        this.f28075e.a(activity);
    }

    @Override // com.ironsource.y1
    public void b(IronSourceError ironSourceError) {
        this.f28075e.b(ironSourceError);
    }

    public final void a(be state) {
        kotlin.jvm.internal.r.g(state, "state");
        this.f28075e = state;
    }

    @Override // com.ironsource.pd.a
    public void b(LevelPlayAdInfo adInfo) {
        kotlin.jvm.internal.r.g(adInfo, "adInfo");
        this.f28075e.b(adInfo);
    }

    @Override // com.ironsource.pd.a
    public void a(IronSourceError ironSourceError) {
        this.f28075e.a(ironSourceError);
    }

    @Override // com.ironsource.pd.a
    public void a(LevelPlayAdInfo adInfo) {
        kotlin.jvm.internal.r.g(adInfo, "adInfo");
        this.f28075e.a(adInfo);
    }

    public final void a(String message) {
        kotlin.jvm.internal.r.g(message, "message");
        gv h10 = this.f28071a.e().h();
        h10.f("Fullscreen Progressive Strategy - " + message);
    }
}
