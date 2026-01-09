package da;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.ads.mediation.vungle.VungleMediationAdapter;
import com.google.ads.mediation.vungle.b;
import com.google.ads.mediation.vungle.c;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAd;
import com.google.android.gms.ads.mediation.MediationAppOpenAdCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAdConfiguration;
import com.vungle.ads.VungleError;
import com.vungle.ads.h;
import com.vungle.ads.p;
import com.vungle.ads.q;
import kotlin.jvm.internal.r;
/* compiled from: VungleAppOpenAd.kt */
/* loaded from: classes2.dex */
public abstract class a implements MediationAppOpenAd, q {

    /* renamed from: a  reason: collision with root package name */
    private final MediationAppOpenAdConfiguration f41413a;

    /* renamed from: b  reason: collision with root package name */
    private final MediationAdLoadCallback<MediationAppOpenAd, MediationAppOpenAdCallback> f41414b;

    /* renamed from: c  reason: collision with root package name */
    private final b f41415c;

    /* renamed from: d  reason: collision with root package name */
    private p f41416d;

    /* renamed from: e  reason: collision with root package name */
    private MediationAppOpenAdCallback f41417e;

    /* compiled from: VungleAppOpenAd.kt */
    /* renamed from: da.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0504a implements c.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Bundle f41419b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Context f41420c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ String f41421d;

        C0504a(Bundle bundle, Context context, String str) {
            this.f41419b = bundle;
            this.f41420c = context;
            this.f41421d = str;
        }

        @Override // com.google.ads.mediation.vungle.c.a
        public void a(AdError error) {
            r.g(error, "error");
            Log.w(VungleMediationAdapter.TAG, error.toString());
            a.this.f41414b.onFailure(error);
        }

        @Override // com.google.ads.mediation.vungle.c.a
        public void b() {
            com.vungle.ads.b a10 = a.this.f41415c.a();
            if (this.f41419b.containsKey("adOrientation")) {
                a10.setAdOrientation(this.f41419b.getInt("adOrientation", 2));
            }
            a aVar = a.this;
            aVar.g(a10, aVar.f41413a);
            a aVar2 = a.this;
            b bVar = aVar2.f41415c;
            Context context = this.f41420c;
            String str = this.f41421d;
            r.d(str);
            aVar2.f41416d = bVar.c(context, str, a10);
            p pVar = a.this.f41416d;
            p pVar2 = null;
            if (pVar == null) {
                r.x("appOpenAd");
                pVar = null;
            }
            pVar.setAdListener(a.this);
            p pVar3 = a.this.f41416d;
            if (pVar3 == null) {
                r.x("appOpenAd");
            } else {
                pVar2 = pVar3;
            }
            a aVar3 = a.this;
            pVar2.load(aVar3.f(aVar3.f41413a));
        }
    }

    public a(MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration, MediationAdLoadCallback<MediationAppOpenAd, MediationAppOpenAdCallback> mediationAdLoadCallback, b vungleFactory) {
        r.g(mediationAppOpenAdConfiguration, "mediationAppOpenAdConfiguration");
        r.g(mediationAdLoadCallback, "mediationAdLoadCallback");
        r.g(vungleFactory, "vungleFactory");
        this.f41413a = mediationAppOpenAdConfiguration;
        this.f41414b = mediationAdLoadCallback;
        this.f41415c = vungleFactory;
    }

    public abstract String f(MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration);

    public abstract void g(com.vungle.ads.b bVar, MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration);

    public final void h() {
        boolean z10;
        Bundle mediationExtras = this.f41413a.getMediationExtras();
        r.f(mediationExtras, "getMediationExtras(...)");
        Bundle serverParameters = this.f41413a.getServerParameters();
        r.f(serverParameters, "getServerParameters(...)");
        String string = serverParameters.getString("appid");
        boolean z11 = false;
        if (string != null && string.length() != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            AdError adError = new AdError(101, "Failed to load app open ad from Liftoff Monetize. Missing or invalid App ID configured for this ad source instance in the AdMob or Ad Manager UI.", VungleMediationAdapter.ERROR_DOMAIN);
            Log.w(VungleMediationAdapter.TAG, adError.toString());
            this.f41414b.onFailure(adError);
            return;
        }
        String string2 = serverParameters.getString("placementID");
        if (string2 == null || string2.length() == 0) {
            z11 = true;
        }
        if (z11) {
            AdError adError2 = new AdError(101, "Failed to load app open ad from Liftoff Monetize. Missing or Invalid Placement ID configured for this ad source instance in the AdMob or Ad Manager UI.", VungleMediationAdapter.ERROR_DOMAIN);
            Log.w(VungleMediationAdapter.TAG, adError2.toString());
            this.f41414b.onFailure(adError2);
            return;
        }
        Context context = this.f41413a.getContext();
        r.f(context, "getContext(...)");
        c a10 = c.a();
        r.d(string);
        a10.b(string, context, new C0504a(mediationExtras, context, string2));
    }

    @Override // com.vungle.ads.q, com.vungle.ads.n, com.vungle.ads.i
    public void onAdClicked(h baseAd) {
        r.g(baseAd, "baseAd");
        MediationAppOpenAdCallback mediationAppOpenAdCallback = this.f41417e;
        if (mediationAppOpenAdCallback != null && mediationAppOpenAdCallback != null) {
            mediationAppOpenAdCallback.reportAdClicked();
        }
    }

    @Override // com.vungle.ads.q, com.vungle.ads.n, com.vungle.ads.i
    public void onAdEnd(h baseAd) {
        r.g(baseAd, "baseAd");
        MediationAppOpenAdCallback mediationAppOpenAdCallback = this.f41417e;
        if (mediationAppOpenAdCallback != null && mediationAppOpenAdCallback != null) {
            mediationAppOpenAdCallback.onAdClosed();
        }
    }

    @Override // com.vungle.ads.q, com.vungle.ads.n, com.vungle.ads.i
    public void onAdFailedToLoad(h baseAd, VungleError adError) {
        r.g(baseAd, "baseAd");
        r.g(adError, "adError");
        AdError adError2 = VungleMediationAdapter.getAdError(adError);
        r.f(adError2, "getAdError(...)");
        Log.w(VungleMediationAdapter.TAG, adError2.toString());
        this.f41414b.onFailure(adError2);
    }

    @Override // com.vungle.ads.q, com.vungle.ads.n, com.vungle.ads.i
    public void onAdFailedToPlay(h baseAd, VungleError adError) {
        r.g(baseAd, "baseAd");
        r.g(adError, "adError");
        AdError adError2 = VungleMediationAdapter.getAdError(adError);
        r.f(adError2, "getAdError(...)");
        Log.w(VungleMediationAdapter.TAG, adError2.toString());
        MediationAppOpenAdCallback mediationAppOpenAdCallback = this.f41417e;
        if (mediationAppOpenAdCallback != null && mediationAppOpenAdCallback != null) {
            mediationAppOpenAdCallback.onAdFailedToShow(adError2);
        }
    }

    @Override // com.vungle.ads.q, com.vungle.ads.n, com.vungle.ads.i
    public void onAdImpression(h baseAd) {
        r.g(baseAd, "baseAd");
        MediationAppOpenAdCallback mediationAppOpenAdCallback = this.f41417e;
        if (mediationAppOpenAdCallback != null && mediationAppOpenAdCallback != null) {
            mediationAppOpenAdCallback.reportAdImpression();
        }
    }

    @Override // com.vungle.ads.q, com.vungle.ads.n, com.vungle.ads.i
    public void onAdLeftApplication(h baseAd) {
        r.g(baseAd, "baseAd");
    }

    @Override // com.vungle.ads.q, com.vungle.ads.n, com.vungle.ads.i
    public void onAdLoaded(h baseAd) {
        r.g(baseAd, "baseAd");
        this.f41417e = this.f41414b.onSuccess(this);
    }

    @Override // com.vungle.ads.q, com.vungle.ads.n, com.vungle.ads.i
    public void onAdStart(h baseAd) {
        r.g(baseAd, "baseAd");
        MediationAppOpenAdCallback mediationAppOpenAdCallback = this.f41417e;
        if (mediationAppOpenAdCallback != null && mediationAppOpenAdCallback != null) {
            mediationAppOpenAdCallback.onAdOpened();
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationAppOpenAd
    public void showAd(Context context) {
        r.g(context, "context");
        p pVar = this.f41416d;
        p pVar2 = null;
        if (pVar == null) {
            r.x("appOpenAd");
            pVar = null;
        }
        if (pVar.canPlayAd().booleanValue()) {
            p pVar3 = this.f41416d;
            if (pVar3 == null) {
                r.x("appOpenAd");
            } else {
                pVar2 = pVar3;
            }
            pVar2.play(context);
            return;
        }
        AdError adError = new AdError(107, "Failed to show app open ad from Liftoff Monetize.", VungleMediationAdapter.ERROR_DOMAIN);
        Log.w(VungleMediationAdapter.TAG, adError.toString());
        MediationAppOpenAdCallback mediationAppOpenAdCallback = this.f41417e;
        if (mediationAppOpenAdCallback != null) {
            mediationAppOpenAdCallback.onAdFailedToShow(adError);
        }
    }
}
