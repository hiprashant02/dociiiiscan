package com.inmobi.ads;

import android.content.Context;
import android.os.Build;
import com.box.androidsdk.content.models.BoxEvent;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.exceptions.SdkNotInitializedException;
import com.inmobi.ads.listeners.InterstitialAdEventListener;
import com.inmobi.media.AbstractC0834c5;
import com.inmobi.media.C0849d5;
import com.inmobi.media.C1127w5;
import com.inmobi.media.I6;
import com.inmobi.media.Kb;
import com.inmobi.media.L5;
import com.inmobi.media.Lb;
import com.inmobi.media.M5;
import com.inmobi.media.N3;
import com.inmobi.media.R5;
import com.inmobi.media.S5;
import com.inmobi.media.Y9;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.jvm.internal.r;
/* loaded from: classes2.dex */
public final class InMobiInterstitial {
    public static final C0849d5 Companion = new C0849d5();

    /* renamed from: a  reason: collision with root package name */
    public final Context f21240a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f21241b;

    /* renamed from: c  reason: collision with root package name */
    public final WeakReference f21242c;

    /* renamed from: d  reason: collision with root package name */
    public final Y9 f21243d;

    /* renamed from: e  reason: collision with root package name */
    public final a f21244e;

    /* renamed from: f  reason: collision with root package name */
    public final f f21245f;
    public S5 mAdManager;
    public L5 mPubListener;

    /* loaded from: classes2.dex */
    public static final class a extends R5 {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InMobiInterstitial interstitial) {
            super(interstitial);
            r.g(interstitial, "interstitial");
        }

        @Override // com.inmobi.media.R5, com.inmobi.ads.controllers.PublisherCallbacks
        public byte getType() {
            return (byte) 0;
        }

        @Override // com.inmobi.media.R5, com.inmobi.ads.controllers.PublisherCallbacks
        public void onAdFetchFailed(InMobiAdRequestStatus status) {
            L5 mPubListener$media_release;
            r.g(status, "status");
            InMobiInterstitial inMobiInterstitial = this.f21928a.get();
            if (inMobiInterstitial != null && (mPubListener$media_release = inMobiInterstitial.getMPubListener$media_release()) != null) {
                mPubListener$media_release.a(inMobiInterstitial, status);
            }
        }

        @Override // com.inmobi.media.R5, com.inmobi.ads.controllers.PublisherCallbacks
        public void onAdFetchSuccessful(AdMetaInfo info) {
            r.g(info, "info");
            super.onAdFetchSuccessful(info);
            InMobiInterstitial inMobiInterstitial = this.f21928a.get();
            if (inMobiInterstitial != null) {
                try {
                    inMobiInterstitial.getMAdManager$media_release().D();
                } catch (IllegalStateException e10) {
                    String access$getTAG$cp = InMobiInterstitial.access$getTAG$cp();
                    r.f(access$getTAG$cp, "access$getTAG$cp(...)");
                    I6.a((byte) 1, access$getTAG$cp, e10.getMessage());
                    inMobiInterstitial.getMPubListener$media_release().a(inMobiInterstitial, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                }
            }
        }
    }

    public InMobiInterstitial(Context context, long j10, InterstitialAdEventListener listener) {
        r.g(context, "context");
        r.g(listener, "listener");
        Y9 y92 = new Y9();
        this.f21243d = y92;
        this.f21244e = new a(this);
        this.f21245f = new f(this);
        if (Kb.q()) {
            Context applicationContext = context.getApplicationContext();
            r.f(applicationContext, "getApplicationContext(...)");
            this.f21240a = applicationContext;
            y92.f22116a = j10;
            this.f21242c = new WeakReference(context);
            setMPubListener$media_release(new M5(listener));
            setMAdManager$media_release(new S5());
            return;
        }
        r.f("InMobiInterstitial", "TAG");
        throw new SdkNotInitializedException("InMobiInterstitial");
    }

    public static final /* synthetic */ String access$getTAG$cp() {
        return "InMobiInterstitial";
    }

    public final void disableHardwareAcceleration() {
        this.f21243d.f22119d = true;
    }

    public final S5 getMAdManager$media_release() {
        S5 s52 = this.mAdManager;
        if (s52 != null) {
            return s52;
        }
        r.x("mAdManager");
        return null;
    }

    public final L5 getMPubListener$media_release() {
        L5 l52 = this.mPubListener;
        if (l52 != null) {
            return l52;
        }
        r.x("mPubListener");
        return null;
    }

    public final PreloadManager getPreloadManager() {
        return this.f21245f;
    }

    public final void getSignals() {
        this.f21243d.f22120e = "AB";
        S5 mAdManager$media_release = getMAdManager$media_release();
        Y9 y92 = this.f21243d;
        Context context = this.f21240a;
        if (context == null) {
            r.x("mContext");
            context = null;
        }
        mAdManager$media_release.a(y92, context, false, "getToken");
        getMAdManager$media_release().a(this.f21244e);
    }

    public final boolean isReady() {
        boolean B = getMAdManager$media_release().B();
        if (!B) {
            getMAdManager$media_release().E();
        }
        return B;
    }

    public final void load(byte[] bArr) {
        this.f21241b = true;
        this.f21243d.f22120e = "AB";
        S5 mAdManager$media_release = getMAdManager$media_release();
        Y9 y92 = this.f21243d;
        Context context = this.f21240a;
        if (context == null) {
            r.x("mContext");
            context = null;
        }
        S5.a(mAdManager$media_release, y92, context, false, null, 12, null);
        if (Build.VERSION.SDK_INT >= 29) {
            N3.b((Context) this.f21242c.get());
        }
        getMAdManager$media_release().a(bArr, this.f21244e);
    }

    public final void loadAdUnit() {
        getMAdManager$media_release().c(this.f21244e);
    }

    public final void setContentUrl(String contentUrl) {
        r.g(contentUrl, "contentUrl");
        this.f21243d.f22121f = contentUrl;
    }

    public final void setExtras(Map<String, String> map) {
        if (map != null) {
            Lb.a(map.get("tp"));
            Lb.b(map.get("tp-v"));
        }
        this.f21243d.f22118c = map;
    }

    public final void setKeywords(String str) {
        this.f21243d.f22117b = str;
    }

    public final void setListener(InterstitialAdEventListener listener) {
        r.g(listener, "listener");
        setMPubListener$media_release(new M5(listener));
    }

    public final void setMAdManager$media_release(S5 s52) {
        r.g(s52, "<set-?>");
        this.mAdManager = s52;
    }

    public final void setMPubListener$media_release(L5 l52) {
        r.g(l52, "<set-?>");
        this.mPubListener = l52;
    }

    public final void setWatermarkData(WatermarkData watermarkData) {
        r.g(watermarkData, "watermarkData");
        getMAdManager$media_release().a(watermarkData);
    }

    public final void show() {
        try {
            if (!this.f21241b) {
                r.f("InMobiInterstitial", "TAG");
                I6.a((byte) 1, "InMobiInterstitial", "load() must be called before trying to show the ad");
                return;
            }
            getMAdManager$media_release().F();
        } catch (Exception e10) {
            r.f("InMobiInterstitial", "TAG");
            I6.a((byte) 1, "InMobiInterstitial", "Unable to show ad; SDK encountered an unexpected error");
            r.f("InMobiInterstitial", "TAG");
            C1127w5 c1127w5 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
        }
    }

    public final void load() {
        try {
            this.f21241b = true;
            this.f21243d.f22120e = "NonAB";
            S5 mAdManager$media_release = getMAdManager$media_release();
            Y9 y92 = this.f21243d;
            Context context = this.f21240a;
            if (context == null) {
                r.x("mContext");
                context = null;
            }
            S5.a(mAdManager$media_release, y92, context, false, null, 12, null);
            if (Build.VERSION.SDK_INT >= 29) {
                N3.b((Context) this.f21242c.get());
            }
            loadAdUnit();
        } catch (Exception e10) {
            r.f("InMobiInterstitial", "TAG");
            I6.a((byte) 1, "InMobiInterstitial", "Unable to load ad; SDK encountered an unexpected error");
            r.f("InMobiInterstitial", "TAG");
            getMAdManager$media_release().a((short) 2000);
            getMAdManager$media_release().a(getMAdManager$media_release().j(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            C1127w5 c1127w5 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
        }
    }

    public static /* synthetic */ void getPreloadManager$annotations() {
    }
}
