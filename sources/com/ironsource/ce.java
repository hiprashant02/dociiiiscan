package com.ironsource;

import android.app.Activity;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.pd;
import com.ironsource.td;
import com.unity3d.mediation.LevelPlayAdInfo;
/* loaded from: classes4.dex */
public final class ce implements td, pd.a, y1 {

    /* renamed from: a  reason: collision with root package name */
    private final o1 f23854a;

    /* renamed from: b  reason: collision with root package name */
    private final td.a f23855b;

    /* renamed from: c  reason: collision with root package name */
    private final qd f23856c;

    /* renamed from: d  reason: collision with root package name */
    private final sd f23857d;

    /* renamed from: e  reason: collision with root package name */
    private final ud f23858e;

    /* renamed from: f  reason: collision with root package name */
    private pd f23859f;

    public ce(o1 adTools, td.a config, qd fullscreenAdUnitFactory, sd fullscreenAdUnitListener, ud listener) {
        kotlin.jvm.internal.r.g(adTools, "adTools");
        kotlin.jvm.internal.r.g(config, "config");
        kotlin.jvm.internal.r.g(fullscreenAdUnitFactory, "fullscreenAdUnitFactory");
        kotlin.jvm.internal.r.g(fullscreenAdUnitListener, "fullscreenAdUnitListener");
        kotlin.jvm.internal.r.g(listener, "listener");
        this.f23854a = adTools;
        this.f23855b = config;
        this.f23856c = fullscreenAdUnitFactory;
        this.f23857d = fullscreenAdUnitListener;
        this.f23858e = listener;
    }

    @Override // com.ironsource.pd.a
    public void a() {
        this.f23859f = null;
        this.f23858e.a();
    }

    @Override // com.ironsource.y1
    public void b() {
        this.f23858e.b();
    }

    public final o1 c() {
        return this.f23854a;
    }

    public final td.a d() {
        return this.f23855b;
    }

    @Override // com.ironsource.td
    public void loadAd() {
        pd a10 = this.f23856c.a(true, this.f23857d);
        a10.a(this);
        this.f23859f = a10;
    }

    @Override // com.ironsource.td
    public void a(Activity activity) {
        kotlin.jvm.internal.r.g(activity, "activity");
        pd pdVar = this.f23859f;
        if (pdVar != null) {
            pdVar.a(activity, this);
        }
    }

    @Override // com.ironsource.y1
    public void b(IronSourceError ironSourceError) {
        this.f23858e.b(ironSourceError);
    }

    @Override // com.ironsource.pd.a
    public void a(IronSourceError ironSourceError) {
        this.f23858e.a(ironSourceError);
    }

    @Override // com.ironsource.pd.a
    public void b(LevelPlayAdInfo adInfo) {
        kotlin.jvm.internal.r.g(adInfo, "adInfo");
        this.f23858e.a(adInfo);
    }

    @Override // com.ironsource.pd.a
    public void a(LevelPlayAdInfo adInfo) {
        kotlin.jvm.internal.r.g(adInfo, "adInfo");
        this.f23858e.onAdInfoChanged(adInfo);
    }
}
