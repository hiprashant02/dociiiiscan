package com.inmobi.ads;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.Animation;
import android.widget.RelativeLayout;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.banner.AudioListener;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.ads.exceptions.SdkNotInitializedException;
import com.inmobi.ads.listeners.BannerAdEventListener;
import com.inmobi.media.AbstractC0886fc;
import com.inmobi.media.AbstractC1152y2;
import com.inmobi.media.B1;
import com.inmobi.media.C0894g5;
import com.inmobi.media.F1;
import com.inmobi.media.G1;
import com.inmobi.media.I6;
import com.inmobi.media.InterfaceC0879f5;
import com.inmobi.media.Kb;
import com.inmobi.media.Lb;
import com.inmobi.media.M1;
import com.inmobi.media.N1;
import com.inmobi.media.N3;
import com.inmobi.media.O3;
import com.inmobi.media.P1;
import com.inmobi.media.ViewTreeObserver$OnGlobalLayoutListenerC0804a5;
import com.inmobi.media.Y4;
import com.inmobi.media.Y9;
import com.inmobi.media.Z4;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.jvm.internal.r;
/* loaded from: classes2.dex */
public final class InMobiBanner extends RelativeLayout {
    public static final Y4 Companion = new Y4();

    /* renamed from: a  reason: collision with root package name */
    public F1 f21225a;

    /* renamed from: b  reason: collision with root package name */
    public AudioListener f21226b;

    /* renamed from: c  reason: collision with root package name */
    public B1 f21227c;

    /* renamed from: d  reason: collision with root package name */
    public P1 f21228d;

    /* renamed from: e  reason: collision with root package name */
    public final a f21229e;

    /* renamed from: f  reason: collision with root package name */
    public int f21230f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f21231g;

    /* renamed from: h  reason: collision with root package name */
    public final N1 f21232h;

    /* renamed from: i  reason: collision with root package name */
    public int f21233i;

    /* renamed from: j  reason: collision with root package name */
    public int f21234j;

    /* renamed from: k  reason: collision with root package name */
    public AnimationType f21235k;

    /* renamed from: l  reason: collision with root package name */
    public long f21236l;

    /* renamed from: m  reason: collision with root package name */
    public WeakReference f21237m;

    /* renamed from: n  reason: collision with root package name */
    public final Y9 f21238n;

    /* renamed from: o  reason: collision with root package name */
    public final e f21239o;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes2.dex */
    public static final class AnimationType {
        private static final /* synthetic */ dk.a $ENTRIES;
        private static final /* synthetic */ AnimationType[] $VALUES;
        public static final AnimationType ANIMATION_OFF = new AnimationType("ANIMATION_OFF", 0);
        public static final AnimationType ROTATE_HORIZONTAL_AXIS = new AnimationType("ROTATE_HORIZONTAL_AXIS", 1);
        public static final AnimationType ANIMATION_ALPHA = new AnimationType("ANIMATION_ALPHA", 2);
        public static final AnimationType ROTATE_VERTICAL_AXIS = new AnimationType("ROTATE_VERTICAL_AXIS", 3);

        private static final /* synthetic */ AnimationType[] $values() {
            return new AnimationType[]{ANIMATION_OFF, ROTATE_HORIZONTAL_AXIS, ANIMATION_ALPHA, ROTATE_VERTICAL_AXIS};
        }

        static {
            AnimationType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = dk.b.a($values);
        }

        private AnimationType(String str, int i10) {
        }

        public static dk.a<AnimationType> getEntries() {
            return $ENTRIES;
        }

        public static AnimationType valueOf(String str) {
            return (AnimationType) Enum.valueOf(AnimationType.class, str);
        }

        public static AnimationType[] values() {
            return (AnimationType[]) $VALUES.clone();
        }
    }

    /* loaded from: classes2.dex */
    public static final class a extends M1 {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InMobiBanner banner) {
            super(banner);
            r.g(banner, "banner");
        }

        @Override // com.inmobi.media.M1, com.inmobi.ads.controllers.PublisherCallbacks
        public byte getType() {
            return (byte) 0;
        }

        @Override // com.inmobi.media.M1, com.inmobi.ads.controllers.PublisherCallbacks
        public void onAdFetchFailed(InMobiAdRequestStatus status) {
            r.g(status, "status");
            InMobiBanner inMobiBanner = a().get();
            if (inMobiBanner == null) {
                return;
            }
            F1 mPubListener$media_release = inMobiBanner.getMPubListener$media_release();
            if (mPubListener$media_release != null) {
                mPubListener$media_release.a(inMobiBanner, status);
            }
            inMobiBanner.scheduleRefresh$media_release();
        }

        @Override // com.inmobi.media.M1, com.inmobi.ads.controllers.PublisherCallbacks
        public void onAdFetchSuccessful(AdMetaInfo info) {
            r.g(info, "info");
            super.onAdFetchSuccessful(info);
            InMobiBanner inMobiBanner = a().get();
            if (inMobiBanner != null) {
                try {
                    P1 mAdManager$media_release = inMobiBanner.getMAdManager$media_release();
                    if (mAdManager$media_release != null) {
                        mAdManager$media_release.G();
                    }
                } catch (IllegalStateException e10) {
                    String access$getTAG$cp = InMobiBanner.access$getTAG$cp();
                    r.f(access$getTAG$cp, "access$getTAG$cp(...)");
                    I6.a((byte) 1, access$getTAG$cp, e10.getMessage());
                    F1 mPubListener$media_release = inMobiBanner.getMPubListener$media_release();
                    if (mPubListener$media_release != null) {
                        mPubListener$media_release.a(inMobiBanner, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:64:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0141  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public InMobiBanner(android.content.Context r14, android.util.AttributeSet r15) {
        /*
            Method dump skipped, instructions count: 442
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.ads.InMobiBanner.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public static final boolean access$checkForRefreshRate(InMobiBanner inMobiBanner) {
        P1 p12;
        long j10 = inMobiBanner.f21236l;
        if (j10 != 0 && (p12 = inMobiBanner.f21228d) != null && !p12.a(j10)) {
            return false;
        }
        inMobiBanner.f21236l = SystemClock.elapsedRealtime();
        return true;
    }

    public static final /* synthetic */ String access$getTAG$cp() {
        return "InMobiBanner";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getFrameSizeString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f21233i);
        sb2.append('x');
        sb2.append(this.f21234j);
        return sb2.toString();
    }

    public final boolean a(boolean z10) {
        InterfaceC0879f5 p10;
        InterfaceC0879f5 p11;
        P1 p12 = this.f21228d;
        if (p12 != null && (p11 = p12.p()) != null) {
            r.f("InMobiBanner", "TAG");
            ((C0894g5) p11).c("InMobiBanner", "checkStateAndLogError");
        }
        if (z10 && this.f21225a == null) {
            P1 p13 = this.f21228d;
            if (p13 != null && (p10 = p13.p()) != null) {
                r.f("InMobiBanner", "TAG");
                ((C0894g5) p10).b("InMobiBanner", "Listener supplied is null, Ignoring your call.");
            }
            return false;
        }
        return true;
    }

    public final boolean b() {
        if (this.f21233i > 0 && this.f21234j > 0) {
            return true;
        }
        return false;
    }

    public final void destroy() {
        a();
        removeAllViews();
        P1 p12 = this.f21228d;
        if (p12 != null) {
            p12.z();
        }
        this.f21225a = null;
    }

    public final void disableHardwareAcceleration() {
        this.f21238n.f22119d = true;
    }

    public final B1 getAudioStatusInternal$media_release() {
        return this.f21227c;
    }

    public final P1 getMAdManager$media_release() {
        return this.f21228d;
    }

    public final AudioListener getMAudioListener$media_release() {
        return this.f21226b;
    }

    public final F1 getMPubListener$media_release() {
        return this.f21225a;
    }

    public final Y9 getMPubSettings$media_release() {
        return this.f21238n;
    }

    public final long getPlacementId() {
        return this.f21238n.f22116a;
    }

    public final PreloadManager getPreloadManager() {
        return this.f21239o;
    }

    public final void getSignals() {
        InterfaceC0879f5 p10;
        if (a(true)) {
            if (a("getSignals()")) {
                P1 p12 = this.f21228d;
                if (p12 == null || !p12.D()) {
                    Context context = getContext();
                    r.f(context, "getContext(...)");
                    a(context, "getToken");
                }
                P1 p13 = this.f21228d;
                if (p13 != null && (p10 = p13.p()) != null) {
                    r.f("InMobiBanner", "TAG");
                    ((C0894g5) p10).a("InMobiBanner", "getSignals");
                }
                setEnableAutoRefresh(false);
                P1 p14 = this.f21228d;
                if (p14 != null) {
                    p14.a(this.f21229e);
                    return;
                }
                return;
            }
            this.f21229e.onRequestPayloadCreationFailed(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.CONFIGURATION_ERROR));
        }
    }

    public final boolean isAudioAd() {
        P1 p12 = this.f21228d;
        if (p12 != null) {
            return p12.C();
        }
        return false;
    }

    public final void load(byte[] bArr) {
        P1 p12;
        P1 p13;
        if (a(false)) {
            this.f21238n.f22120e = "AB";
            if (getLayoutParams() != null) {
                this.f21233i = AbstractC1152y2.b(getLayoutParams().width / N3.b());
                this.f21234j = AbstractC1152y2.b(getLayoutParams().height / N3.b());
            }
            P1 p14 = this.f21228d;
            if (p14 == null || !p14.D() || ((p12 = this.f21228d) != null && p12.D() && (p13 = this.f21228d) != null && p13.q() == 0)) {
                Context context = getContext();
                r.f(context, "getContext(...)");
                a(context, "banner");
            }
            P1 p15 = this.f21228d;
            if (p15 != null) {
                p15.w();
            }
            a("load(byte[])", new d(this, bArr));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        InterfaceC0879f5 p10;
        try {
            super.onAttachedToWindow();
            P1 p12 = this.f21228d;
            if (p12 != null) {
                p12.F();
            }
            if (getLayoutParams() != null) {
                this.f21233i = AbstractC1152y2.b(getLayoutParams().width / N3.b());
                this.f21234j = AbstractC1152y2.b(getLayoutParams().height / N3.b());
            }
            if (!b()) {
                setupBannerSizeObserver();
            }
            scheduleRefresh$media_release();
            if (Build.VERSION.SDK_INT >= 29) {
                O3 o32 = N3.f21744a;
                Context context = getContext();
                WindowInsets rootWindowInsets = getRootWindowInsets();
                r.f(rootWindowInsets, "getRootWindowInsets(...)");
                N3.a(rootWindowInsets, context);
            }
        } catch (Exception e10) {
            P1 p13 = this.f21228d;
            if (p13 != null && (p10 = p13.p()) != null) {
                r.f("InMobiBanner", "TAG");
                ((C0894g5) p10).a("InMobiBanner", "InMobiBanner#onAttachedToWindow() handler threw unexpected error: ", e10);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        InterfaceC0879f5 p10;
        try {
            super.onDetachedFromWindow();
            a();
            P1 p12 = this.f21228d;
            if (p12 != null) {
                p12.L();
            }
        } catch (Exception e10) {
            P1 p13 = this.f21228d;
            if (p13 != null && (p10 = p13.p()) != null) {
                r.f("InMobiBanner", "TAG");
                ((C0894g5) p10).a("InMobiBanner", "InMobiBanner.onDetachedFromWindow() handler threw unexpected error: ", e10);
            }
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(View changedView, int i10) {
        InterfaceC0879f5 p10;
        r.g(changedView, "changedView");
        try {
            super.onVisibilityChanged(changedView, i10);
            if (i10 == 0) {
                scheduleRefresh$media_release();
            } else {
                a();
            }
        } catch (Exception e10) {
            P1 p12 = this.f21228d;
            if (p12 != null && (p10 = p12.p()) != null) {
                r.f("InMobiBanner", "TAG");
                ((C0894g5) p10).a("InMobiBanner", "InMobiBanner$1.onVisibilityChanged() handler threw unexpected error: ", e10);
            }
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z10) {
        InterfaceC0879f5 p10;
        try {
            super.onWindowFocusChanged(z10);
            if (z10) {
                scheduleRefresh$media_release();
            } else {
                a();
            }
        } catch (Exception e10) {
            P1 p12 = this.f21228d;
            if (p12 != null && (p10 = p12.p()) != null) {
                r.f("InMobiBanner", "TAG");
                ((C0894g5) p10).a("InMobiBanner", "InMobiBanner$1.onWindowFocusChanged() handler threw unexpected error: ", e10);
            }
        }
    }

    public final void pause() {
        InterfaceC0879f5 p10;
        P1 p12;
        try {
            if (this.f21237m == null && (p12 = this.f21228d) != null) {
                p12.E();
            }
        } catch (Exception e10) {
            P1 p13 = this.f21228d;
            if (p13 != null && (p10 = p13.p()) != null) {
                r.f("InMobiBanner", "TAG");
                ((C0894g5) p10).a("InMobiBanner", "SDK encountered unexpected error in pausing ad; ", e10);
            }
        }
    }

    public final void refreshBanner$media_release() {
        a(this.f21229e, "NonAB", true);
    }

    public final void resume() {
        InterfaceC0879f5 p10;
        P1 p12;
        try {
            if (this.f21237m == null && (p12 = this.f21228d) != null) {
                p12.H();
            }
        } catch (Exception e10) {
            P1 p13 = this.f21228d;
            if (p13 != null && (p10 = p13.p()) != null) {
                r.f("InMobiBanner", "TAG");
                ((C0894g5) p10).a("InMobiBanner", "SDK encountered unexpected error in resuming ad; ", e10);
            }
        }
    }

    public final void scheduleRefresh$media_release() {
        N1 n12;
        if (isShown() && hasWindowFocus()) {
            N1 n13 = this.f21232h;
            if (n13 != null) {
                n13.removeMessages(1);
            }
            P1 p12 = this.f21228d;
            if (p12 != null && p12.y() && this.f21231g && (n12 = this.f21232h) != null) {
                n12.sendEmptyMessageDelayed(1, this.f21230f * 1000);
            }
        }
    }

    public final void setAnimationType(AnimationType animationType) {
        r.g(animationType, "animationType");
        this.f21235k = animationType;
    }

    public final void setAudioListener(AudioListener audioListener) {
        AudioStatus audioStatus;
        r.g(audioListener, "audioListener");
        this.f21226b = audioListener;
        B1 item = this.f21227c;
        if (item != B1.f21317d && audioListener != null) {
            B1.f21315b.getClass();
            r.g(item, "item");
            int ordinal = item.ordinal();
            if (ordinal != 1) {
                if (ordinal != 2) {
                    audioStatus = AudioStatus.COMPLETED;
                } else {
                    audioStatus = AudioStatus.PAUSED;
                }
            } else {
                audioStatus = AudioStatus.PLAYING;
            }
            audioListener.onAudioStatusChanged(this, audioStatus);
        }
    }

    public final void setAudioStatusInternal$media_release(B1 b12) {
        r.g(b12, "<set-?>");
        this.f21227c = b12;
    }

    public final void setBannerSize(int i10, int i11) {
        this.f21233i = i10;
        this.f21234j = i11;
    }

    public final void setContentUrl(String contentUrl) {
        r.g(contentUrl, "contentUrl");
        this.f21238n.f22121f = contentUrl;
    }

    public final void setEnableAutoRefresh(boolean z10) {
        InterfaceC0879f5 p10;
        try {
            if (this.f21231g == z10) {
                return;
            }
            this.f21231g = z10;
            if (z10) {
                scheduleRefresh$media_release();
            } else {
                a();
            }
        } catch (Exception e10) {
            P1 p12 = this.f21228d;
            if (p12 != null && (p10 = p12.p()) != null) {
                r.f("InMobiBanner", "TAG");
                ((C0894g5) p10).a("InMobiBanner", "Setting up auto-refresh failed with unexpected error: ", e10);
            }
        }
    }

    public final void setExtras(Map<String, String> map) {
        if (map != null) {
            Lb.a(map.get("tp"));
            Lb.b(map.get("tp-v"));
        }
        this.f21238n.f22118c = map;
    }

    public final void setKeywords(String str) {
        this.f21238n.f22117b = str;
    }

    public final void setListener(BannerAdEventListener listener) {
        r.g(listener, "listener");
        this.f21225a = new G1(listener);
    }

    public final void setMAdManager$media_release(P1 p12) {
        this.f21228d = p12;
    }

    public final void setMAudioListener$media_release(AudioListener audioListener) {
        this.f21226b = audioListener;
    }

    public final void setMPubListener$media_release(F1 f12) {
        this.f21225a = f12;
    }

    public final void setRefreshInterval(int i10) {
        InterfaceC0879f5 p10;
        int i11;
        try {
            this.f21238n.f22120e = "NonAB";
            Context context = getContext();
            r.f(context, "getContext(...)");
            a(context, "banner");
            P1 p12 = this.f21228d;
            if (p12 != null) {
                i11 = p12.a(i10, this.f21230f);
            } else {
                i11 = 0;
            }
            this.f21230f = i11;
        } catch (Exception e10) {
            P1 p13 = this.f21228d;
            if (p13 != null && (p10 = p13.p()) != null) {
                r.f("InMobiBanner", "TAG");
                ((C0894g5) p10).a("InMobiBanner", "Setting refresh interval failed with unexpected error: ", e10);
            }
        }
    }

    public final void setWatermarkData(WatermarkData watermarkData) {
        r.g(watermarkData, "watermarkData");
        P1 p12 = this.f21228d;
        if (p12 != null) {
            p12.a(watermarkData);
        }
    }

    public final void setupBannerSizeObserver() {
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver$OnGlobalLayoutListenerC0804a5(this));
    }

    public final void swapAdUnitsAndDisplayAd$media_release() {
        InterfaceC0879f5 p10;
        P1 p12 = this.f21228d;
        if (p12 != null) {
            p12.K();
        }
        try {
            Animation a10 = b.a(this.f21235k, getWidth(), getHeight());
            P1 p13 = this.f21228d;
            if (p13 != null) {
                p13.a(this);
            }
            if (a10 != null) {
                startAnimation(a10);
            }
        } catch (Exception e10) {
            P1 p14 = this.f21228d;
            if (p14 != null && (p10 = p14.p()) != null) {
                r.f("InMobiBanner", "TAG");
                ((C0894g5) p10).a("InMobiBanner", "Unexpected error while displaying Banner Ad : ", e10);
            }
        }
    }

    public final void a(PublisherCallbacks publisherCallbacks, String str, boolean z10) {
        InterfaceC0879f5 p10;
        InterfaceC0879f5 p11;
        InterfaceC0879f5 p12;
        InterfaceC0879f5 p13;
        InterfaceC0879f5 p14;
        try {
            this.f21238n.f22120e = str;
            P1 p15 = this.f21228d;
            if (p15 != null && p15.B()) {
                P1 p16 = this.f21228d;
                if (p16 != null) {
                    p16.w();
                }
                P1 p17 = this.f21228d;
                if (p17 != null && (p14 = p17.p()) != null) {
                    r.f("InMobiBanner", "TAG");
                    ((C0894g5) p14).a("InMobiBanner", "load called - placementType - " + str + ' ' + this);
                }
                P1 p18 = this.f21228d;
                if (p18 != null && (p13 = p18.p()) != null) {
                    r.f("InMobiBanner", "TAG");
                    ((C0894g5) p13).b("InMobiBanner", "load already in progress");
                }
                P1 p19 = this.f21228d;
                if (p19 != null) {
                    p19.b((short) 2169);
                }
                F1 f12 = this.f21225a;
                if (f12 != null) {
                    f12.a(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE));
                }
                P1 p110 = this.f21228d;
                if (p110 != null && (p12 = p110.p()) != null) {
                    r.f("InMobiBanner", "TAG");
                    ((C0894g5) p12).b("InMobiBanner", "An ad is currently being viewed by the user. Please wait for the user to close the ad before requesting for another ad.");
                }
                I6.a((byte) 1, "InMobi", "An ad is currently being viewed by the user. Please wait for the user to close the ad before requesting for another ad.");
                return;
            }
            Context context = getContext();
            r.f(context, "getContext(...)");
            a(context, "banner");
            P1 p111 = this.f21228d;
            if (p111 != null) {
                p111.w();
            }
            P1 p112 = this.f21228d;
            if (p112 != null && (p11 = p112.p()) != null) {
                r.f("InMobiBanner", "TAG");
                ((C0894g5) p11).a("InMobiBanner", "load called - placementType - " + str + ' ' + this);
            }
            a("load", new Z4(this, publisherCallbacks, z10));
        } catch (Exception e10) {
            P1 p113 = this.f21228d;
            if (p113 != null) {
                p113.a((short) 2172);
            }
            F1 f13 = this.f21225a;
            if (f13 != null) {
                f13.a(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            }
            P1 p114 = this.f21228d;
            if (p114 == null || (p10 = p114.p()) == null) {
                return;
            }
            r.f("InMobiBanner", "TAG");
            ((C0894g5) p10).a("InMobiBanner", "Load failed with unexpected error: ", e10);
        }
    }

    public final void load() {
        if (a(false)) {
            a(this.f21229e, "NonAB", false);
        }
    }

    public final void load(Context context) {
        r.g(context, "context");
        if (a(false)) {
            this.f21237m = context instanceof Activity ? new WeakReference(context) : null;
            a(this.f21229e, "NonAB", false);
        }
    }

    public static /* synthetic */ void getPreloadManager$annotations() {
    }

    public final void a(String str, jk.a aVar) {
        InterfaceC0879f5 p10;
        InterfaceC0879f5 p11;
        P1 p12 = this.f21228d;
        if (p12 != null && (p11 = p12.p()) != null) {
            r.f("InMobiBanner", "TAG");
            ((C0894g5) p11).c("InMobiBanner", "validateSizeAndLoad");
        }
        if (!a(str)) {
            P1 p13 = this.f21228d;
            if (p13 != null && (p10 = p13.p()) != null) {
                r.f("InMobiBanner", "TAG");
                ((C0894g5) p10).b("InMobiBanner", "invalid banner size. fail.");
            }
            P1 p14 = this.f21228d;
            if (p14 != null) {
                p14.a((short) 2170);
            }
            F1 f12 = this.f21225a;
            if (f12 != null) {
                f12.a(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.CONFIGURATION_ERROR));
            }
        } else if (!b()) {
            AbstractC0886fc.a(new ye.b(this, aVar), 200L);
        } else {
            aVar.invoke();
        }
    }

    public static final void a(InMobiBanner this$0, jk.a onSuccess) {
        InterfaceC0879f5 p10;
        InterfaceC0879f5 p11;
        r.g(this$0, "this$0");
        r.g(onSuccess, "$onSuccess");
        try {
            if (this$0.b()) {
                onSuccess.invoke();
                return;
            }
            P1 p12 = this$0.f21228d;
            if (p12 != null && (p11 = p12.p()) != null) {
                r.f("InMobiBanner", "TAG");
                ((C0894g5) p11).b("InMobiBanner", "The height or width of the banner can not be determined");
            }
            P1 p13 = this$0.f21228d;
            if (p13 != null) {
                p13.a((short) 2171);
            }
            F1 f12 = this$0.f21225a;
            if (f12 != null) {
                f12.a(this$0, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.CONFIGURATION_ERROR));
            }
        } catch (Exception e10) {
            P1 p14 = this$0.f21228d;
            if (p14 != null) {
                p14.a((short) 2172);
            }
            F1 f13 = this$0.f21225a;
            if (f13 != null) {
                f13.a(this$0, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            }
            P1 p15 = this$0.f21228d;
            if (p15 == null || (p10 = p15.p()) == null) {
                return;
            }
            r.f("InMobiBanner", "TAG");
            ((C0894g5) p10).a("InMobiBanner", "InMobiBanner$4.run() threw unexpected error: ", e10);
        }
    }

    public final boolean a(String str) {
        InterfaceC0879f5 p10;
        InterfaceC0879f5 p11;
        if (b()) {
            return true;
        }
        if (getLayoutParams() == null) {
            P1 p12 = this.f21228d;
            if (p12 != null && (p11 = p12.p()) != null) {
                r.f("InMobiBanner", "TAG");
                ((C0894g5) p11).b("InMobiBanner", "The layout params of the banner must be set before calling " + str + " or call setBannerSize(int widthInDp, int heightInDp) before " + str);
            }
            return false;
        } else if (getLayoutParams().width != -2 && getLayoutParams().height != -2) {
            if (getLayoutParams() != null) {
                this.f21233i = AbstractC1152y2.b(getLayoutParams().width / N3.b());
                this.f21234j = AbstractC1152y2.b(getLayoutParams().height / N3.b());
                return true;
            }
            return true;
        } else {
            P1 p13 = this.f21228d;
            if (p13 != null && (p10 = p13.p()) != null) {
                r.f("InMobiBanner", "TAG");
                ((C0894g5) p10).b("InMobiBanner", "The height or width of a Banner ad can't be WRAP_CONTENT or call setBannerSize(int widthInDp, int heightInDp) before ".concat(str));
            }
            return false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InMobiBanner(Context context, long j10) {
        super(context);
        r.g(context, "context");
        this.f21227c = B1.f21317d;
        this.f21229e = new a(this);
        this.f21231g = true;
        this.f21235k = AnimationType.ROTATE_HORIZONTAL_AXIS;
        Y9 y92 = new Y9();
        this.f21238n = y92;
        this.f21239o = new e(this);
        if (Kb.q()) {
            if (context instanceof Activity) {
                this.f21237m = new WeakReference(context);
            }
            this.f21228d = new P1();
            y92.f22116a = j10;
            a(context, "banner");
            P1 p12 = this.f21228d;
            this.f21230f = p12 != null ? p12.A() : 0;
            this.f21232h = new N1(this);
            return;
        }
        r.f("InMobiBanner", "TAG");
        throw new SdkNotInitializedException("InMobiBanner");
    }

    public final void a(Context context, String str) {
        int i10;
        P1 p12 = this.f21228d;
        if (p12 != null) {
            p12.a(context, this.f21238n, getFrameSizeString(), str);
        }
        P1 p13 = this.f21228d;
        if (p13 != null) {
            int i11 = this.f21230f;
            i10 = p13.a(i11, i11);
        } else {
            i10 = 0;
        }
        this.f21230f = i10;
    }

    public final void a() {
        N1 n12 = this.f21232h;
        if (n12 != null) {
            n12.removeMessages(1);
        }
    }
}
