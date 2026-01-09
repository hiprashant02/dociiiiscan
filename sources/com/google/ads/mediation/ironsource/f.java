package com.google.ads.mediation.ironsource;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import com.ironsource.mediationsdk.IronSource;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
/* compiled from: IronSourceRewardedAd.java */
/* loaded from: classes2.dex */
public class f implements MediationRewardedAd {

    /* renamed from: e  reason: collision with root package name */
    static final ConcurrentHashMap<String, WeakReference<f>> f16404e = new ConcurrentHashMap<>();

    /* renamed from: f  reason: collision with root package name */
    private static final g f16405f = new g();

    /* renamed from: a  reason: collision with root package name */
    private MediationRewardedAdCallback f16406a;

    /* renamed from: b  reason: collision with root package name */
    private final MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> f16407b;

    /* renamed from: c  reason: collision with root package name */
    private final Context f16408c;

    /* renamed from: d  reason: collision with root package name */
    private final String f16409d;

    public f(MediationRewardedAdConfiguration mediationRewardedAdConfiguration, MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mediationAdLoadCallback) {
        this.f16409d = mediationRewardedAdConfiguration.getServerParameters().getString("instanceId", "0");
        this.f16408c = mediationRewardedAdConfiguration.getContext();
        this.f16407b = mediationAdLoadCallback;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static f a(String str) {
        ConcurrentHashMap<String, WeakReference<f>> concurrentHashMap = f16404e;
        if (concurrentHashMap.containsKey(str)) {
            return concurrentHashMap.get(str).get();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static g b() {
        return f16405f;
    }

    private boolean e() {
        AdError i10 = aa.a.i(this.f16408c, this.f16409d);
        if (i10 != null) {
            h(i10);
            return false;
        } else if (aa.a.c(this.f16409d, f16404e)) {
            return true;
        } else {
            h(new AdError(103, String.format("An IronSource Rewarded ad is already loading for instance ID: %s", this.f16409d), IronSourceMediationAdapter.ADAPTER_ERROR_DOMAIN));
            return false;
        }
    }

    private boolean f() {
        if (!e()) {
            return false;
        }
        f16404e.put(this.f16409d, new WeakReference<>(this));
        Log.d(c.f16397a, String.format("Loading IronSource rewarded ad with instance ID: %s", this.f16409d));
        return true;
    }

    private void h(AdError adError) {
        Log.w(c.f16397a, adError.toString());
        this.f16407b.onFailure(adError);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void i(String str) {
        f16404e.remove(str);
    }

    public MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> c() {
        return this.f16407b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MediationRewardedAdCallback d() {
        return this.f16406a;
    }

    public void g() {
        if (!f()) {
            return;
        }
        IronSource.loadISDemandOnlyRewardedVideo((Activity) this.f16408c, this.f16409d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j(MediationRewardedAdCallback mediationRewardedAdCallback) {
        this.f16406a = mediationRewardedAdCallback;
    }

    @Override // com.google.android.gms.ads.mediation.MediationRewardedAd
    public void showAd(Context context) {
        Log.d(c.f16397a, String.format("Showing IronSource rewarded ad for instance ID: %s", this.f16409d));
        IronSource.showISDemandOnlyRewardedVideo(this.f16409d);
    }
}
