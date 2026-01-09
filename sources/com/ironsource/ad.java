package com.ironsource;

import java.lang.ref.WeakReference;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class ad implements mo {

    /* renamed from: a  reason: collision with root package name */
    private bd f23314a;

    /* renamed from: b  reason: collision with root package name */
    private WeakReference<cd> f23315b = new WeakReference<>(null);

    /* loaded from: classes4.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public static final a f23316a = new a();

        /* renamed from: b  reason: collision with root package name */
        public static final String f23317b = "impressions";

        private a() {
        }
    }

    public final void a(bd loadListener) {
        kotlin.jvm.internal.r.g(loadListener, "loadListener");
        this.f23314a = loadListener;
    }

    @Override // com.ironsource.mo
    public void onInterstitialAdRewarded(String str, int i10) {
        cd cdVar = this.f23315b.get();
        if (cdVar != null) {
            cdVar.onAdInstanceDidReward(str, i10);
        }
    }

    @Override // com.ironsource.mo
    public void onInterstitialClick() {
        cd cdVar = this.f23315b.get();
        if (cdVar != null) {
            cdVar.onAdInstanceDidClick();
        }
    }

    @Override // com.ironsource.mo
    public void onInterstitialClose() {
        cd cdVar = this.f23315b.get();
        if (cdVar != null) {
            cdVar.onAdInstanceDidDismiss();
        }
    }

    @Override // com.ironsource.mo
    public void onInterstitialEventNotificationReceived(String str, JSONObject jSONObject) {
        cd cdVar;
        if (kotlin.jvm.internal.r.b(str, "impressions") && (cdVar = this.f23315b.get()) != null) {
            cdVar.onAdInstanceDidBecomeVisible();
        }
    }

    @Override // com.ironsource.mo
    public void onInterstitialLoadFailed(String description) {
        kotlin.jvm.internal.r.g(description, "description");
        bd bdVar = this.f23314a;
        if (bdVar != null) {
            bdVar.a(description);
        }
    }

    @Override // com.ironsource.mo
    public void onInterstitialLoadSuccess(sj adInstance) {
        kotlin.jvm.internal.r.g(adInstance, "adInstance");
        bd bdVar = this.f23314a;
        if (bdVar != null) {
            bdVar.a(adInstance);
        }
    }

    @Override // com.ironsource.mo
    public void onInterstitialOpen() {
        cd cdVar = this.f23315b.get();
        if (cdVar != null) {
            cdVar.onAdInstanceDidShow();
        }
    }

    @Override // com.ironsource.mo
    public void onInterstitialShowFailed(String str) {
        cd cdVar = this.f23315b.get();
        if (cdVar != null) {
            cdVar.a(str);
        }
    }

    public final void a(cd showListener) {
        kotlin.jvm.internal.r.g(showListener, "showListener");
        this.f23315b = new WeakReference<>(showListener);
    }

    @Override // com.ironsource.mo
    public void onInterstitialInitSuccess() {
    }

    @Override // com.ironsource.mo
    public void onInterstitialShowSuccess() {
    }

    @Override // com.ironsource.mo
    public void onInterstitialInitFailed(String str) {
    }
}
