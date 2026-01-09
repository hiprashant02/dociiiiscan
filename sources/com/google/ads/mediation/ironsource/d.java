package com.google.ads.mediation.ironsource;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import com.ironsource.mediationsdk.IronSource;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
/* compiled from: IronSourceInterstitialAd.java */
/* loaded from: classes2.dex */
public class d implements MediationInterstitialAd {

    /* renamed from: e  reason: collision with root package name */
    static final ConcurrentHashMap<String, WeakReference<d>> f16398e = new ConcurrentHashMap<>();

    /* renamed from: f  reason: collision with root package name */
    private static final e f16399f = new e();

    /* renamed from: a  reason: collision with root package name */
    private MediationInterstitialAdCallback f16400a;

    /* renamed from: b  reason: collision with root package name */
    private final MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> f16401b;

    /* renamed from: c  reason: collision with root package name */
    private final Context f16402c;

    /* renamed from: d  reason: collision with root package name */
    private final String f16403d;

    public d(MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration, MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> mediationAdLoadCallback) {
        this.f16403d = mediationInterstitialAdConfiguration.getServerParameters().getString("instanceId", "0");
        this.f16402c = mediationInterstitialAdConfiguration.getContext();
        this.f16401b = mediationAdLoadCallback;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static d a(String str) {
        ConcurrentHashMap<String, WeakReference<d>> concurrentHashMap = f16398e;
        if (concurrentHashMap.containsKey(str)) {
            return concurrentHashMap.get(str).get();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static e c() {
        return f16399f;
    }

    private boolean e() {
        AdError i10 = aa.a.i(this.f16402c, this.f16403d);
        if (i10 != null) {
            h(i10);
            return false;
        } else if (aa.a.c(this.f16403d, f16398e)) {
            return true;
        } else {
            h(new AdError(103, String.format("An IronSource interstitial ad is already loading for instance ID: %s", this.f16403d), IronSourceMediationAdapter.ADAPTER_ERROR_DOMAIN));
            return false;
        }
    }

    private boolean f() {
        if (!e()) {
            return false;
        }
        f16398e.put(this.f16403d, new WeakReference<>(this));
        Log.d(c.f16397a, String.format("Loading IronSource interstitial ad with instance ID: %s", this.f16403d));
        return true;
    }

    private void h(AdError adError) {
        Log.e(c.f16397a, adError.toString());
        MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> mediationAdLoadCallback = this.f16401b;
        if (mediationAdLoadCallback != null) {
            mediationAdLoadCallback.onFailure(adError);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void i(String str) {
        f16398e.remove(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MediationInterstitialAdCallback b() {
        return this.f16400a;
    }

    public MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> d() {
        return this.f16401b;
    }

    public void g() {
        if (!f()) {
            return;
        }
        IronSource.loadISDemandOnlyInterstitial((Activity) this.f16402c, this.f16403d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j(MediationInterstitialAdCallback mediationInterstitialAdCallback) {
        this.f16400a = mediationInterstitialAdCallback;
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAd
    public void showAd(Context context) {
        IronSource.showISDemandOnlyInterstitial(this.f16403d);
    }
}
