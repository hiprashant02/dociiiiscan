package com.google.ads.mediation.ironsource;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationBannerAd;
import com.google.android.gms.ads.mediation.MediationBannerAdCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerLayout;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
/* compiled from: IronSourceBannerAd.java */
/* loaded from: classes2.dex */
public class a implements MediationBannerAd {

    /* renamed from: i  reason: collision with root package name */
    static final ConcurrentHashMap<String, WeakReference<a>> f16387i = new ConcurrentHashMap<>();

    /* renamed from: j  reason: collision with root package name */
    private static final b f16388j = new b();

    /* renamed from: a  reason: collision with root package name */
    private MediationBannerAdCallback f16389a;

    /* renamed from: b  reason: collision with root package name */
    private final MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> f16390b;

    /* renamed from: c  reason: collision with root package name */
    private FrameLayout f16391c;

    /* renamed from: d  reason: collision with root package name */
    private ISDemandOnlyBannerLayout f16392d;

    /* renamed from: e  reason: collision with root package name */
    private final AdSize f16393e;

    /* renamed from: f  reason: collision with root package name */
    private ISBannerSize f16394f;

    /* renamed from: g  reason: collision with root package name */
    private final Context f16395g;

    /* renamed from: h  reason: collision with root package name */
    private final String f16396h;

    public a(MediationBannerAdConfiguration mediationBannerAdConfiguration, MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> mediationAdLoadCallback) {
        this.f16396h = mediationBannerAdConfiguration.getServerParameters().getString("instanceId", "0");
        this.f16395g = mediationBannerAdConfiguration.getContext();
        this.f16393e = mediationBannerAdConfiguration.getAdSize();
        this.f16390b = mediationAdLoadCallback;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(String str) {
        for (String str2 : f16387i.keySet()) {
            if (!str2.equals(str)) {
                Log.d(c.f16397a, String.format("IronSource Banner Destroy ad with instance ID: %s", str2));
                IronSource.destroyISDemandOnlyBanner(str2);
                j(str2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static a d(String str) {
        ConcurrentHashMap<String, WeakReference<a>> concurrentHashMap = f16387i;
        if (concurrentHashMap.containsKey(str)) {
            return concurrentHashMap.get(str).get();
        }
        return null;
    }

    private boolean g() {
        AdError i10 = aa.a.i(this.f16395g, this.f16396h);
        if (i10 != null) {
            i(i10);
            return false;
        } else if (!aa.a.c(this.f16396h, f16387i)) {
            i(new AdError(103, "An IronSource banner is already loaded for instance ID: " + this.f16396h, IronSourceMediationAdapter.ADAPTER_ERROR_DOMAIN));
            return false;
        } else {
            ISBannerSize f10 = aa.a.f(this.f16395g, this.f16393e);
            this.f16394f = f10;
            if (f10 == null) {
                i(new AdError(105, "There is no matching IronSource banner ad size for Google ad size: " + this.f16393e, IronSourceMediationAdapter.ADAPTER_ERROR_DOMAIN));
                return false;
            }
            return true;
        }
    }

    private void i(AdError adError) {
        Log.w(c.f16397a, adError.toString());
        MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> mediationAdLoadCallback = this.f16390b;
        if (mediationAdLoadCallback != null) {
            mediationAdLoadCallback.onFailure(adError);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void j(String str) {
        f16387i.remove(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> b() {
        return this.f16390b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MediationBannerAdCallback c() {
        return this.f16389a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FrameLayout e() {
        return this.f16391c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ISDemandOnlyBannerLayout f() {
        return this.f16392d;
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAd
    public View getView() {
        return this.f16391c;
    }

    public void h() {
        if (!g()) {
            return;
        }
        Activity activity = (Activity) this.f16395g;
        f16387i.put(this.f16396h, new WeakReference<>(this));
        this.f16391c = new FrameLayout(this.f16395g);
        ISDemandOnlyBannerLayout createBannerForDemandOnly = IronSource.createBannerForDemandOnly(activity, this.f16394f);
        this.f16392d = createBannerForDemandOnly;
        createBannerForDemandOnly.setBannerDemandOnlyListener(f16388j);
        Log.d(c.f16397a, String.format("Loading IronSource banner ad with instance ID: %s", this.f16396h));
        IronSource.loadISDemandOnlyBanner(activity, this.f16392d, this.f16396h);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k(MediationBannerAdCallback mediationBannerAdCallback) {
        this.f16389a = mediationBannerAdCallback;
    }
}
