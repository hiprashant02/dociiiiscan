package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Base64;
import android.util.SparseArray;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.webkit.CookieManager;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.widget.FrameLayout;
import com.box.androidsdk.content.models.BoxEvent;
import com.iab.omid.library.inmobi.Omid;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import com.inmobi.adquality.models.AdQualityControl;
import com.inmobi.ads.WatermarkData;
import com.inmobi.ads.rendering.InMobiAdActivity;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.media.Ya;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class Ya extends V1 implements InterfaceC1135x, InterfaceC0801a2, GestureDetector.OnGestureListener, GestureDetector.OnDoubleTapListener, L9, Aa {
    public static final Ia N0 = new Ia();
    public static final Ga O0 = new Ga();
    public static final String P0 = Ya.class.getSimpleName();
    public static final C1109v1 Q0 = new C1109v1((Object) Boolean.FALSE, (jk.a) Ha.f21541a, false, true);
    public boolean A;
    public Map A0;
    public boolean B;
    public final La B0;
    public String C;
    public final Xa C0;
    public final AtomicBoolean D;
    public String D0;
    public final Object E;
    public final Ra E0;
    public final Object F;
    public final Pa F0;
    public boolean G;
    public final Ja G0;
    public final boolean H;
    public boolean H0;
    public View I;
    public Z2 I0;
    public WebChromeClient.CustomViewCallback J;
    public final Sa J0;
    public int K;
    public final Ua K0;
    public long L;
    public final Ta L0;
    public String M;
    public Nd M0;
    public final AtomicBoolean N;
    public final C0885fb O;
    public String P;
    public Map Q;
    public Z1 R;
    public InterfaceC1135x S;
    public boolean T;
    public boolean U;
    public Z V;
    public AbstractC0992md W;

    /* renamed from: a0  reason: collision with root package name */
    public final boolean f22122a0;

    /* renamed from: b  reason: collision with root package name */
    public final byte f22123b;

    /* renamed from: b0  reason: collision with root package name */
    public int f22124b0;

    /* renamed from: c  reason: collision with root package name */
    public final Set f22125c;

    /* renamed from: c0  reason: collision with root package name */
    public String f22126c0;

    /* renamed from: d  reason: collision with root package name */
    public String f22127d;

    /* renamed from: d0  reason: collision with root package name */
    public int[] f22128d0;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f22129e;

    /* renamed from: e0  reason: collision with root package name */
    public long f22130e0;

    /* renamed from: f  reason: collision with root package name */
    public String f22131f;

    /* renamed from: f0  reason: collision with root package name */
    public int f22132f0;

    /* renamed from: g  reason: collision with root package name */
    public long f22133g;

    /* renamed from: g0  reason: collision with root package name */
    public final Ka f22134g0;

    /* renamed from: h  reason: collision with root package name */
    public final C0825bb f22135h;

    /* renamed from: h0  reason: collision with root package name */
    public final Qa f22136h0;

    /* renamed from: i  reason: collision with root package name */
    public final InterfaceC0879f5 f22137i;

    /* renamed from: i0  reason: collision with root package name */
    public int f22138i0;

    /* renamed from: j  reason: collision with root package name */
    public byte f22139j;

    /* renamed from: j0  reason: collision with root package name */
    public int f22140j0;

    /* renamed from: k  reason: collision with root package name */
    public WeakReference f22141k;

    /* renamed from: k0  reason: collision with root package name */
    public final Z6 f22142k0;

    /* renamed from: l  reason: collision with root package name */
    public WeakReference f22143l;

    /* renamed from: l0  reason: collision with root package name */
    public final GestureDetector f22144l0;

    /* renamed from: m  reason: collision with root package name */
    public AbstractC0810ab f22145m;

    /* renamed from: m0  reason: collision with root package name */
    public boolean f22146m0;

    /* renamed from: n  reason: collision with root package name */
    public final Va f22147n;

    /* renamed from: n0  reason: collision with root package name */
    public boolean f22148n0;

    /* renamed from: o  reason: collision with root package name */
    public String f22149o;

    /* renamed from: o0  reason: collision with root package name */
    public U3 f22150o0;

    /* renamed from: p  reason: collision with root package name */
    public C0881f7 f22151p;

    /* renamed from: p0  reason: collision with root package name */
    public S3 f22152p0;

    /* renamed from: q  reason: collision with root package name */
    public AdConfig f22153q;

    /* renamed from: q0  reason: collision with root package name */
    public String f22154q0;

    /* renamed from: r  reason: collision with root package name */
    public boolean f22155r;

    /* renamed from: r0  reason: collision with root package name */
    public K9 f22156r0;

    /* renamed from: s  reason: collision with root package name */
    public boolean f22157s;

    /* renamed from: s0  reason: collision with root package name */
    public C0994n0 f22158s0;

    /* renamed from: t  reason: collision with root package name */
    public JSONObject f22159t;

    /* renamed from: t0  reason: collision with root package name */
    public final AtomicBoolean f22160t0;

    /* renamed from: u  reason: collision with root package name */
    public JSONObject f22161u;

    /* renamed from: u0  reason: collision with root package name */
    public boolean f22162u0;

    /* renamed from: v  reason: collision with root package name */
    public boolean f22163v;

    /* renamed from: v0  reason: collision with root package name */
    public I f22164v0;

    /* renamed from: w  reason: collision with root package name */
    public boolean f22165w;

    /* renamed from: w0  reason: collision with root package name */
    public String f22166w0;

    /* renamed from: x  reason: collision with root package name */
    public boolean f22167x;

    /* renamed from: x0  reason: collision with root package name */
    public boolean f22168x0;

    /* renamed from: y  reason: collision with root package name */
    public boolean f22169y;

    /* renamed from: y0  reason: collision with root package name */
    public Pd f22170y0;

    /* renamed from: z  reason: collision with root package name */
    public qd f22171z;

    /* renamed from: z0  reason: collision with root package name */
    public boolean f22172z0;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public Ya(android.content.Context r4, byte r5, java.util.Set r6, java.lang.String r7, boolean r8, java.lang.String r9, long r10, com.inmobi.media.C0825bb r12, com.inmobi.media.InterfaceC0879f5 r13, int r14) {
        /*
            Method dump skipped, instructions count: 319
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Ya.<init>(android.content.Context, byte, java.util.Set, java.lang.String, boolean, java.lang.String, long, com.inmobi.media.bb, com.inmobi.media.f5, int):void");
    }

    public static final void a(Ya renderView, byte[] overlayBytes, WatermarkData watermarkData) {
        kotlin.jvm.internal.r.g(renderView, "this$0");
        kotlin.jvm.internal.r.g(overlayBytes, "$overlayBytes");
        kotlin.jvm.internal.r.g(watermarkData, "$watermarkData");
        if (renderView.N.get()) {
            return;
        }
        InterfaceC0879f5 interfaceC0879f5 = renderView.f22137i;
        if (interfaceC0879f5 != null) {
            String TAG = P0;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).c(TAG, "adding overlay to renderview");
        }
        Context context = renderView.getContext();
        kotlin.jvm.internal.r.f(context, "getContext(...)");
        FrameLayout overlayLayout = Ad.a(context, overlayBytes, watermarkData.getAlpha());
        kotlin.jvm.internal.r.g(overlayLayout, "overlayLayout");
        kotlin.jvm.internal.r.g(renderView, "renderView");
        if (renderView.getParent() != null) {
            ViewParent parent = renderView.getParent();
            kotlin.jvm.internal.r.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).addView(overlayLayout, 0);
        }
        renderView.getViewableAd().a(overlayLayout, FriendlyObstructionPurpose.NOT_VISIBLE);
        renderView.N.set(true);
    }

    private final AdConfig.MraidConfig getMraidConfig() {
        AdConfig adConfig = this.f22153q;
        if (adConfig == null) {
            kotlin.jvm.internal.r.x("mAdConfig");
            adConfig = null;
        }
        return adConfig.getMraidConfig();
    }

    private final int getVisibilityTrackingMinPercentage() {
        AdConfig adConfig = null;
        if (kotlin.jvm.internal.r.b("audio", getAdType())) {
            AdConfig adConfig2 = this.f22153q;
            if (adConfig2 == null) {
                kotlin.jvm.internal.r.x("mAdConfig");
            } else {
                adConfig = adConfig2;
            }
            return adConfig.getViewability().getAudioImpressionMinPercentageViewed();
        }
        AdConfig adConfig3 = this.f22153q;
        if (adConfig3 == null) {
            kotlin.jvm.internal.r.x("mAdConfig");
        } else {
            adConfig = adConfig3;
        }
        return adConfig.getViewability().getWebImpressionMinPercentageViewed();
    }

    @Override // com.inmobi.media.InterfaceC1135x
    public final void b() {
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String str = P0;
            ((C0894g5) interfaceC0879f5).a(str, Wa.a(this, str, "TAG", "destroyContainer "));
        }
        if (this.D.get()) {
            return;
        }
        if (!this.f22169y) {
            this.f22169y = true;
            return;
        }
        this.D.set(true);
        Pd pd2 = this.f22170y0;
        if (pd2 != null) {
            pd2.a();
        }
        Z2 z22 = this.I0;
        if (z22 != null) {
            z22.b();
        }
        this.G = true;
        this.K = -1;
        removeJavascriptInterface("sdkController");
        C0881f7 c0881f7 = this.f22151p;
        AdConfig adConfig = null;
        if (c0881f7 != null) {
            S6 s62 = c0881f7.f22452d;
            if (s62 != null) {
                s62.a();
            }
            c0881f7.f22452d = null;
            S6 s63 = c0881f7.f22453e;
            if (s63 != null) {
                s63.a();
            }
            c0881f7.f22453e = null;
            S6 s64 = c0881f7.f22454f;
            if (s64 != null) {
                s64.a();
            }
            c0881f7.f22454f = null;
        }
        this.f22141k.clear();
        WeakReference weakReference = this.f22143l;
        if (weakReference != null) {
            weakReference.clear();
        }
        AbstractC0992md abstractC0992md = this.W;
        if (abstractC0992md != null) {
            abstractC0992md.e();
        }
        AbstractC0992md abstractC0992md2 = this.W;
        if (abstractC0992md2 != null) {
            abstractC0992md2.a();
        }
        u();
        InterfaceC0879f5 interfaceC0879f52 = this.f22137i;
        if (interfaceC0879f52 != null) {
            String str2 = P0;
            ((C0894g5) interfaceC0879f52).a(str2, Wa.a(this, str2, "TAG", "stopTrackingAudioVolume "));
        }
        C1065s c1065s = C1065s.f22903a;
        C1065s.c(this.f22137i, this.f22134g0);
        setFriendlyViews(null);
        this.f22152p0 = null;
        this.f22145m = null;
        this.S = null;
        this.V = null;
        this.f22146m0 = false;
        ViewParent parent = getParent();
        if (parent != null) {
            ((ViewGroup) parent).removeView(this);
            removeAllViews();
        }
        AdConfig adConfig2 = this.f22153q;
        if (adConfig2 == null) {
            kotlin.jvm.internal.r.x("mAdConfig");
        } else {
            adConfig = adConfig2;
        }
        AdConfig.OmidConfig omidConfig = adConfig.getViewability().getOmidConfig();
        if (this.f22122a0 && omidConfig.isOmidEnabled()) {
            G9.f21522a.getClass();
            if (Omid.isActive()) {
                new C0840cb(this, omidConfig.getWebViewRetainTime()).a();
                return;
            }
        }
        destroy();
    }

    public final void c(boolean z10) {
        C0994n0 c0994n0;
        AdQualityControl adQualityControl;
        Activity activity;
        C0994n0 c0994n02;
        AdQualityControl adQualityControl2;
        qd qdVar = z10 ? qd.f22859c : qd.f22858b;
        if (this.f22171z == qdVar || this.G) {
            return;
        }
        this.f22171z = qdVar;
        if (z10) {
            getListener().i(this);
        }
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String TAG = P0;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).a(TAG, "fireViewableChange " + this + ' ' + z10);
        }
        b("window.mraidview.broadcastEvent('viewableChange'," + z10 + ");");
        C0994n0 c0994n03 = this.f22158s0;
        if (c0994n03 != null) {
            qd adViewableStatus = this.f22171z;
            kotlin.jvm.internal.r.g(adViewableStatus, "adViewableStatus");
            c0994n03.f22750h = adViewableStatus;
        }
        InterfaceC0879f5 interfaceC0879f52 = this.f22137i;
        if (interfaceC0879f52 != null) {
            String str = P0;
            StringBuilder a10 = AbstractC0940j6.a(str, "TAG", "fireAQSession - ");
            a10.append(getAdType());
            a10.append(" type - sdk - ");
            a10.append(Build.VERSION.SDK_INT);
            ((C0894g5) interfaceC0879f52).a(str, a10.toString());
        }
        if (kotlin.jvm.internal.r.b(getAdType(), "int") && Build.VERSION.SDK_INT >= 29 && (activity = (Activity) this.f22141k.get()) != null) {
            C0994n0 c0994n04 = this.f22158s0;
            if (c0994n04 == null) {
                kotlin.jvm.internal.r.x("adQualityManager");
                c0994n02 = null;
            } else {
                c0994n02 = c0994n04;
            }
            c0994n02.getClass();
            kotlin.jvm.internal.r.g(activity, "activity");
            if (!c0994n02.a()) {
                c0994n02.a("session state invalid");
                return;
            }
            c0994n02.a("session start trigger...");
            c0994n02.f22745c.set(true);
            AdQualityControl adQualityControl3 = c0994n02.f22749g;
            if (adQualityControl3 == null || !adQualityControl3.getTakeScreenshot() || (adQualityControl2 = c0994n02.f22749g) == null) {
                return;
            }
            c0994n02.a(activity, adQualityControl2.getScreenshotDelayInSeconds() * 1000, false, (La) null);
            return;
        }
        C0994n0 c0994n05 = this.f22158s0;
        if (c0994n05 == null) {
            kotlin.jvm.internal.r.x("adQualityManager");
            c0994n0 = null;
        } else {
            c0994n0 = c0994n05;
        }
        c0994n0.getClass();
        kotlin.jvm.internal.r.g(this, "adView");
        if (!c0994n0.a()) {
            c0994n0.a("session state invalid");
            return;
        }
        c0994n0.a("session start trigger...");
        c0994n0.f22745c.set(true);
        AdQualityControl adQualityControl4 = c0994n0.f22749g;
        if (adQualityControl4 == null || !adQualityControl4.getTakeScreenshot() || (adQualityControl = c0994n0.f22749g) == null) {
            return;
        }
        c0994n0.a(this, adQualityControl.getScreenshotDelayInSeconds() * 1000, false, (La) null);
    }

    public final void d(String str) {
        C0885fb c0885fb = this.O;
        if (c0885fb != null) {
            c0885fb.b();
        }
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String str2 = P0;
            ((C0894g5) interfaceC0879f5).a(str2, Wa.a(this, str2, "TAG", "loadUrlInWebView "));
        }
        this.G = false;
        if (this.D.get() || str == null) {
            return;
        }
        loadUrl(str);
    }

    public final void e(boolean z10) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String TAG = P0;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).a(TAG, "processUseCustomCloseRequest " + this + ' ' + z10);
        }
        setUseCustomClose(z10);
        v();
    }

    @Override // com.inmobi.media.V1
    public final C1015o6 f() {
        C1100u6 c1100u6;
        long j10;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        boolean z10;
        String str6;
        Y y10;
        String b10;
        Y y11;
        String m10;
        Y y12;
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String str7 = P0;
            ((C0894g5) interfaceC0879f5).a(str7, Wa.a(this, str7, "TAG", "initLandingPageHandler "));
        }
        C1030p6 c1030p6 = new C1030p6(this.f22129e, this.f22131f, getAdConfig().isCCTEnabled(), getAdConfig().getPartialTabsEnabled());
        Context context = getContext();
        kotlin.jvm.internal.r.f(context, "getContext(...)");
        Pa pa2 = this.F0;
        Ra ra2 = this.E0;
        if (this.f22129e) {
            c1100u6 = null;
        } else {
            C0825bb c0825bb = this.f22135h;
            if (c0825bb != null && (y12 = c0825bb.f22275a) != null) {
                j10 = y12.l();
            } else {
                j10 = 0;
            }
            long j11 = j10;
            String impressionId = getImpressionId();
            String str8 = "";
            if (impressionId == null) {
                str = "";
            } else {
                str = impressionId;
            }
            C0825bb c0825bb2 = this.f22135h;
            if (c0825bb2 == null || (y11 = c0825bb2.f22275a) == null || (m10 = y11.m()) == null) {
                str2 = "";
            } else {
                str2 = m10;
            }
            C0825bb c0825bb3 = this.f22135h;
            if (c0825bb3 == null || (y10 = c0825bb3.f22275a) == null || (b10 = y10.b()) == null) {
                str3 = "";
            } else {
                str3 = b10;
            }
            C0825bb c0825bb4 = this.f22135h;
            if (c0825bb4 == null || (str6 = c0825bb4.f22276b) == null) {
                str4 = "";
            } else {
                str4 = str6;
            }
            if (c0825bb4 == null) {
                str5 = "";
            } else {
                str5 = c0825bb4.f22279e;
            }
            if (c0825bb4 != null) {
                str8 = c0825bb4.f22277c;
            }
            String str9 = str8;
            if (c0825bb4 != null) {
                z10 = c0825bb4.f22281g;
            } else {
                z10 = false;
            }
            c1100u6 = new C1100u6(j11, str, str2, str3, str4, str5, str9, z10, this.f22131f);
        }
        return new C1015o6(context, c1030p6, pa2, ra2, this, c1100u6, this.f22137i);
    }

    public final void g() {
        if (this.f22172z0) {
            InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
            if (interfaceC0879f5 != null) {
                String TAG = P0;
                kotlin.jvm.internal.r.f(TAG, "TAG");
                ((C0894g5) interfaceC0879f5).a(TAG, "fireAdFailed " + this + " - Ad is already unloaded");
                return;
            }
            return;
        }
        this.f22148n0 = true;
        C0885fb c0885fb = this.O;
        if (c0885fb != null) {
            Map a10 = c0885fb.a();
            long j10 = c0885fb.f22464b;
            ScheduledExecutorService scheduledExecutorService = Xc.f22080a;
            a10.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j10));
            C0931ic c0931ic = C0931ic.f22580a;
            C0931ic.b("FireAdFailed", a10, EnumC0991mc.f22736a);
        }
        getListener().g(this);
    }

    @Override // com.inmobi.media.InterfaceC1135x
    public AdConfig getAdConfig() {
        AdConfig adConfig = this.f22153q;
        if (adConfig == null) {
            kotlin.jvm.internal.r.x("mAdConfig");
            return null;
        }
        return adConfig;
    }

    public final Z getAdPodHandler() {
        return this.V;
    }

    public final C0994n0 getAdQualityManager() {
        C0994n0 c0994n0 = this.f22158s0;
        if (c0994n0 == null) {
            kotlin.jvm.internal.r.x("adQualityManager");
            return null;
        }
        return c0994n0;
    }

    @Override // com.inmobi.media.InterfaceC1135x
    public String getAdType() {
        return this.P;
    }

    public final boolean getAllowAutoRedirection() {
        return this.U;
    }

    public final int getArea() {
        return getHeight() * getWidth();
    }

    public final String getBeaconUrl() {
        return this.f22166w0;
    }

    public final Nd getCloseAssetArea() {
        return this.M0;
    }

    public final long getConfiguredArea() {
        return this.f22130e0;
    }

    public Context getContainerContext() {
        Activity activity = (Activity) this.f22141k.get();
        if (activity == null) {
            Context context = getContext();
            kotlin.jvm.internal.r.f(context, "getContext(...)");
            return context;
        }
        return activity;
    }

    public final String getContentURL() {
        return this.f22126c0;
    }

    public final String getCreativeID() {
        String creativeId = getCreativeId();
        if (creativeId == null) {
            return "";
        }
        return creativeId;
    }

    @Override // com.inmobi.media.InterfaceC1135x
    public String getCreativeId() {
        return this.M;
    }

    public final String getCurrentPosition() {
        String str;
        JSONObject jSONObject = this.f22161u;
        if (jSONObject != null) {
            str = jSONObject.toString();
        } else {
            str = null;
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    public final Object getCurrentPositionMonitor() {
        return this.F;
    }

    public final int getCurrentRenderingPodAdIndex() {
        Z z10 = this.V;
        if (z10 != null) {
            return ((Q0) z10).l(this);
        }
        return 0;
    }

    @Override // com.inmobi.media.InterfaceC1135x
    public Object getDataModel() {
        return null;
    }

    public final String getDefaultPosition() {
        String str;
        JSONObject jSONObject = this.f22159t;
        if (jSONObject != null) {
            str = jSONObject.toString();
        } else {
            str = null;
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    public final Object getDefaultPositionMonitor() {
        return this.E;
    }

    public final S3 getEmbeddedBrowserJSCallbacks() {
        return this.f22152p0;
    }

    public Map<View, FriendlyObstructionPurpose> getFriendlyViews() {
        return this.Q;
    }

    public final Activity getFullScreenActivity() {
        return (Activity) this.f22141k.get();
    }

    @Override // com.inmobi.media.InterfaceC1135x
    public InterfaceC1121w getFullScreenEventsListener() {
        return this.J0;
    }

    @Override // com.inmobi.media.InterfaceC1135x
    public String getImpressionId() {
        return this.f22127d;
    }

    public final byte getImpressionType() {
        return this.f22139j;
    }

    public final String getLandingScheme() {
        return this.f22131f;
    }

    public final AbstractC0810ab getListener() {
        AbstractC0810ab abstractC0810ab = this.f22145m;
        if (abstractC0810ab == null) {
            InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
            if (interfaceC0879f5 != null) {
                String str = P0;
                ((C0894g5) interfaceC0879f5).c(str, Wa.a(this, str, "TAG", "listener getter "));
            }
            Ga ga2 = O0;
            this.f22145m = ga2;
            return ga2;
        }
        return abstractC0810ab;
    }

    @Override // com.inmobi.media.InterfaceC1135x
    public String getMarkupType() {
        return this.D0;
    }

    public final String getMarkupTypeAdUnit() {
        return this.D0;
    }

    public final C0881f7 getMediaProcessor() {
        return this.f22151p;
    }

    public final int getMinimumPixelsPainted() {
        return this.f22132f0;
    }

    public final String getMraidJsString() {
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String str = P0;
            ((C0894g5) interfaceC0879f5).c(str, Wa.a(this, str, "TAG", "mraidJsString getter "));
        }
        Context context = getContext();
        kotlin.jvm.internal.r.f(context, "getContext(...)");
        String a10 = new U9(context, "mraid_js_store").a("mraid_js_string");
        if (a10 == null) {
            InterfaceC0879f5 interfaceC0879f52 = this.f22137i;
            if (interfaceC0879f52 != null) {
                String TAG = P0;
                kotlin.jvm.internal.r.f(TAG, "TAG");
                ((C0894g5) interfaceC0879f52).a(TAG, "Returning default Mraid Js string.");
            }
            return "var imIsObjValid=function(a){return\"undefined\"!=typeof a&&null!=a?!0:!1},EventListeners=function(a){this.event=a;this.count=0;var b=[];this.add=function(a){b.push(a);++this.count};this.remove=function(a){var f=!1,d=this;b=b.filter(function(b){if(b=b===a)--d.count,f=!0;return!b});return f};this.removeAll=function(){b=[];this.count=0};this.broadcast=function(a){b.forEach(function(f){try{f.apply({},a)}catch(b){}})};this.toString=function(){var c=[a,\":\"];b.forEach(function(a){c.push(\"|\",String(a),\"|\")});\nreturn c.join(\"\")}},InmobiObj=function(){this.listeners=[];this.addEventListener=function(a,b){try{if(imIsObjValid(b)&&imIsObjValid(a)){var c=this.listeners;c[a]||(c[a]=new EventListeners);c[a].add(b);\"micIntensityChange\"==a&&window.imraidview.startListeningMicIntensity();\"deviceMuted\"==a&&window.imraidview.startListeningDeviceMuteEvents();\"deviceVolumeChange\"==a&&window.imraidview.startListeningDeviceVolumeChange();\"volumeChange\"==a&&window.imraidview.startListeningVolumeChange();\"headphones\"==a&&\nwindow.imraidview.startListeningHeadphonePluggedEvents();\"backButtonPressed\"==a&&window.imraidview.startListeningForBackButtonPressedEvent();\"downloadStatusChanged\"==a&&window.imraidview.registerDownloaderCallbacks()}}catch(f){this.log(f)}};this.removeEventListener=function(a,b){if(imIsObjValid(a)){var c=this.listeners;imIsObjValid(c[a])&&(imIsObjValid(b)?c[a].remove(b):c[a].removeAll());\"micIntensityChange\"==a&&0==c[a].count&&window.imraidview.stopListeningMicIntensity();\"deviceMuted\"==a&&0==c[a].count&&\nwindow.imraidview.stopListeningDeviceMuteEvents();\"deviceVolumeChange\"==a&&0==c[a].count&&window.imraidview.stopListeningDeviceVolumeChange();\"volumeChange\"==a&&0==c[a].count&&window.imraidview.stopListeningVolumeChange();\"headphones\"==a&&0==c[a].count&&window.imraidview.stopListeningHeadphonePluggedEvents();\"backButtonPressed\"==a&&0==c[a].count&&window.imraidview.stopListeningForBackButtonPressedEvent();\"downloadStatusChanged\"==a&&0==c[a].count&&window.imraidview.unregisterDownloaderCallbacks()}};\nthis.broadcastEvent=function(a){if(imIsObjValid(a)){for(var b=Array(arguments.length),c=0;c<arguments.length;c++)b[c]=arguments[c];c=b.shift();try{this.listeners[c]&&this.listeners[c].broadcast(b)}catch(f){}}};this.sendSaveContentResult=function(a){if(imIsObjValid(a)){for(var b=Array(arguments.length),c=0;c<arguments.length;c++)if(2==c){var f=arguments[c],f=JSON.parse(f);b[c]=f}else b[c]=arguments[c];f=b[1];\"success\"!=f&&(c=b[0].substring(b[0].indexOf(\"_\")+1),imraid.saveContentIDMap[c]&&delete imraid.saveContentIDMap[c]);\nwindow.imraid.broadcastEvent(b[0],b[1],b[2])}}},__im__iosNativeMessageHandler=void 0;window.webkit&&(window.webkit.messageHandlers&&window.webkit.messageHandlers.nativeMessageHandler)&&(__im__iosNativeMessageHandler=window.webkit.messageHandlers.nativeMessageHandler);\nvar __im__iosNativeCall={nativeCallInFlight:!1,nativeCallQueue:[],executeNativeCall:function(a){this.nativeCallInFlight?this.nativeCallQueue.push(a):(this.nativeCallInFlight=!0,imIsObjValid(__im__iosNativeMessageHandler)?__im__iosNativeMessageHandler.postMessage(a):window.location=a)},nativeCallComplete:function(a){0==this.nativeCallQueue.length?this.nativeCallInFlight=!1:(a=this.nativeCallQueue.shift(),imIsObjValid(__im__iosNativeMessageHandler)?__im__iosNativeMessageHandler.postMessage(a):window.location=\na)}},IOSNativeCall=function(){this.urlScheme=\"\";this.executeNativeCall=function(a){if(imIsObjValid(__im__iosNativeMessageHandler)){f={};f.command=a;f.scheme=this.urlScheme;for(var b={},c=1;c<arguments.length;c+=2)d=arguments[c+1],null!=d&&(b[arguments[c]]=\"\"+d);f.params=b}else for(var f=this.urlScheme+\"://\"+a,d,b=!0,c=1;c<arguments.length;c+=2)d=arguments[c+1],null!=d&&(b?(f+=\"?\",b=!1):f+=\"&\",f+=arguments[c]+\"=\"+escape(d));__im__iosNativeCall.executeNativeCall(f);return\"OK\"};this.nativeCallComplete=\nfunction(a){__im__iosNativeCall.nativeCallComplete(a);return\"OK\"};this.updateKV=function(a,b){this[a]=b;var c=this.broadcastMap[a];c&&this.broadcastEvent(c,b)}};\n(function(){var a=window.mraidview={};a.orientationProperties={allowOrientationChange:!0,forceOrientation:\"none\",direction:\"right\"};var b=[],c=!1;a.detectAndBlockFraud=function(f){a.isPossibleFraud()&&a.fireRedirectFraudBeacon(f);return!1};a.popupBlocked=function(f){a.firePopupBlockedBeacon(f)};a.zeroPad=function(a){var c=\"\";10>a&&(c+=\"0\");return c+a};a.supports=function(a){console.log(\"bridge: supports (MRAID)\");if(\"string\"!=typeof a)window.mraid.broadcastEvent(\"error\",\"Supports method expects string parameter\",\n\"supports\");else return\"false\"!=sdkController.supports(\"window.mraidview\",a)};a.useCustomClose=function(a){try{sdkController.useCustomClose(\"window.mraidview\",a)}catch(c){imraidview.showAlert(\"use CustomClose: \"+c)}};a.close=function(){try{sdkController.close(\"window.mraidview\")}catch(a){imraidview.showAlert(\"close: \"+a)}};a.stackCommands=function(a,d){c?b.push(a):(eval(a),d&&(c=!0))};a.setOrientationProperties=function(f){try{f?(\"undefined\"!=typeof f.allowOrientationChange&&(a.orientationProperties.allowOrientationChange=\nf.allowOrientationChange),\"undefined\"!=typeof f.forceOrientation&&(a.orientationProperties.forceOrientation=f.forceOrientation)):f=null,sdkController.setOrientationProperties(\"window.mraidview\",a.stringify(a.orientationProperties))}catch(c){imraidview.showAlert(\"setOrientationProperties: \"+c+\", props = \"+f)}};a.getOrientationProperties=function(){return{forceOrientation:a.orientationProperties.forceOrientation,allowOrientationChange:a.orientationProperties.allowOrientationChange}};a.resizeProps=null;\na.open=function(a){\"undefined\"==typeof a&&(a=null);try{sdkController.open(\"window.mraidview\",a)}catch(c){imraidview.showAlert(\"open: \"+c)}};a.getScreenSize=function(){try{return eval(\"(\"+sdkController.getScreenSize(\"window.mraidview\")+\")\")}catch(a){imraidview.showAlert(\"getScreenSize: \"+a)}};a.getMaxSize=function(){try{return eval(\"(\"+sdkController.getMaxSize(\"window.mraidview\")+\")\")}catch(a){imraidview.showAlert(\"getMaxSize: \"+a)}};a.getCurrentPosition=function(){try{return eval(\"(\"+sdkController.getCurrentPosition(\"window.mraidview\")+\n\")\")}catch(a){imraidview.showAlert(\"getCurrentPosition: \"+a)}};a.getDefaultPosition=function(){try{return eval(\"(\"+sdkController.getDefaultPosition(\"window.mraidview\")+\")\")}catch(a){imraidview.showAlert(\"getDefaultPosition: \"+a)}};a.getState=function(){try{return String(sdkController.getState(\"window.mraidview\"))}catch(a){imraidview.showAlert(\"getState: \"+a)}};a.isViewable=function(){if(imraidview.fallbackViewabilityEnabled())return imraidview.checkFallbackViewable();try{return sdkController.isViewable(\"window.mraidview\")}catch(a){imraidview.showAlert(\"isViewable: \"+\na)}};a.getPlacementType=function(){return sdkController.getPlacementType(\"window.mraidview\")};a.close=function(){try{sdkController.close(\"window.mraidview\")}catch(a){imraidview.showAlert(\"close: \"+a)}};\"function\"!=typeof String.prototype.startsWith&&(String.prototype.startsWith=function(a){return 0==this.indexOf(a)});a.playVideo=function(a){var c=\"\";null!=a&&(c=a);try{sdkController.playVideo(\"window.mraidview\",c)}catch(b){imraidview.showAlert(\"playVideo: \"+b)}};a.stringify=function(c){if(\"undefined\"===\ntypeof JSON){var b=\"\",e;if(\"undefined\"==typeof c.length)return a.stringifyArg(c);for(e=0;e<c.length;e++)0<e&&(b+=\",\"),b+=a.stringifyArg(c[e]);return b+\"]\"}return JSON.stringify(c)};a.stringifyArg=function(a){var c,b,g;b=typeof a;c=\"\";if(\"number\"===b||\"boolean\"===b)c+=args;else if(a instanceof Array)c=c+\"[\"+a+\"]\";else if(a instanceof Object){b=!0;c+=\"{\";for(g in a)null!==a[g]&&(b||(c+=\",\"),c=c+'\"'+g+'\":',b=typeof a[g],c=\"number\"===b||\"boolean\"===b?c+a[g]:\"function\"===typeof a[g]?c+'\"\"':a[g]instanceof\nObject?c+this.stringify(args[i][g]):c+'\"'+a[g]+'\"',b=!1);c+=\"}\"}else a=a.replace(/\\\\/g,\"\\\\\\\\\"),a=a.replace(/\"/g,'\\\\\"'),c=c+'\"'+a+'\"';imraidview.showAlert(\"json:\"+c);return c};getPID=function(a){var c=\"\";null!=a&&(\"undefined\"!=typeof a.id&&null!=a.id)&&(c=a.id);return c};a.storePicture=function(c){console.log(\"bridge: storePicture\");if(\"string\"!=typeof c)window.mraid.broadcastEvent(\"error\",\"storePicture method expects url as string parameter\",\"storePicture\");else{if(a.supports(\"storePicture\"))return!window.confirm(\"Do you want to download the file?\")?\n(window.mraid.broadcastEvent(\"error\",\"Store picture on \"+c+\" was cancelled by user.\",\"storePicture\"),!1):sdkController.storePicture(\"window.mraidview\",c);window.mraid.broadcastEvent(\"error\",\"Store picture on \"+c+\" was cancelled because it is unsupported in this device/app.\",\"storePicture\")}};a.fireMediaTrackingEvent=function(a,c){};a.fireMediaErrorEvent=function(a,c){};a.fireMediaTimeUpdateEvent=function(a,c,b){};a.fireMediaCloseEvent=function(a,c,b){};a.fireMediaVolumeChangeEvent=function(a,c,b){};\na.broadcastEvent=function(){window.mraid.broadcastEvent.apply(window.mraid,arguments)};a.unload=function(){try{sdkController.unload(\"window.mraidview\")}catch(a){}};a.getCurrentAppOrientation=function(){var c;switch(a.orientation){case 0:case 180:c=\"portrait\";break;case 90:case 270:c=\"landscape\";break;default:c=\"none\"}return{orientation:c,locked:!1}};a.expand=function(a){try{\"undefined\"==typeof a&&(a=null),sdkController.expand(\"window.mraidview\",a)}catch(c){imraidview.showAlert(\"executeNativeExpand: \"+\nc+\", URL = \"+a)}};a.setExpandProperties=function(c){try{c?this.props=c:c=null;if(\"undefined\"!=typeof c.lockOrientation&&null!=c.lockOrientation&&\"undefined\"!=typeof c.orientation&&null!=c.orientation){var b={};b.allowOrientationChange=!c.lockOrientation;b.forceOrientation=c.orientation;a.setOrientationProperties(b)}sdkController.setExpandProperties(\"window.mraidview\",a.stringify(c))}catch(e){imraidview.showAlert(\"executeNativesetExpandProperties: \"+e+\", props = \"+c)}};a.getExpandProperties=function(){try{return eval(\"(\"+\nsdkController.getExpandProperties(\"window.mraidview\")+\")\")}catch(a){imraidview.showAlert(\"getExpandProperties: \"+a)}};a.resizeProps=null;a.setResizeProperties=function(c){var b,e;try{b=parseInt(c.width);e=parseInt(c.height);if(isNaN(b)||isNaN(e)||1>b||1>e)throw\"Invalid\";c.width=b;c.height=e;a.resizeProps=c;sdkController.setResizeProperties(\"window.mraidview\",a.stringify(c))}catch(g){window.mraid.broadcastEvent(\"error\",\"Invalid properties.\",\"setResizeProperties\")}};a.getResizeProperties=function(){try{return eval(\"(\"+\nsdkController.getResizeProperties(\"window.mraidview\")+\")\")}catch(a){imraidview.showAlert(\"getResizeProperties: \"+a)}};a.resize=function(){if(null==a.resizeProps)window.mraid.broadcastEvent(\"error\",\"Valid resize dimensions must be provided before calling resize\",\"resize\");else try{sdkController.resize(\"window.mraidview\")}catch(c){imraidview.showAlert(\"resize called in bridge\")}}})();\n(function(){var a=window.mraid=new InmobiObj,b=window.mraidview,c=!1;b.isAdShownToUser=!1;b.onUserInteraction=function(){imraidview.onUserInteraction();c=!0};b.isPossibleFraud=function(){return a.supports(\"redirectFraudDetection\")&&(!b.isAdShownToUser||!c)};b.fireRedirectFraudBeacon=function(a){if(\"undefined\"!=typeof inmobi&&inmobi.recordEvent){var c={};c.trigger=a;c.isAdShown=b.isAdShownToUser.toString();inmobi.recordEvent(135,c)}};b.getSdkVersionInt=function(){for(var a=imraid.getSdkVersion().split(\".\"),\nc=a.length,b=\"\",g=0;g<c;g++)b+=a[g];return parseInt(b)};b.firePopupBlockedBeacon=function(a){if(\"undefined\"!=typeof inmobi&&inmobi.recordEvent){var c={};c.trigger=a;inmobi.recordEvent(136,c)}};window.onbeforeunload=function(){b.detectAndBlockFraud(\"redirect\")};a.addEventListener(\"viewableChange\",function(a){a&&!b.isAdShownToUser&&(b.isAdShownToUser=!0)});a.useCustomClose=b.useCustomClose;a.close=b.close;a.getExpandProperties=function(){if(1083<=b.getSdkVersionInt())return window.mraid.broadcastEvent(\"error\",\n\"Method not supported\",\"getExpandProperties\"),null;window.mraid.broadcastEvent(\"error\",\"MRAID getExpandProperties is deprecated\",\"getExpandProperties\");return b.getExpandProperties()};a.setExpandProperties=function(c){1083<=b.getSdkVersionInt()?window.mraid.broadcastEvent(\"error\",\"Method not supported\",\"setExpandProperties\"):(\"undefined\"!=typeof c&&(\"useCustomClose\"in c&&\"undefined\"!=typeof a.getState()&&\"expanded\"!=a.getState())&&a.useCustomClose(c.useCustomClose),window.mraid.broadcastEvent(\"error\",\n\"MRAID setExpandProperties is deprecated\",\"setExpandProperties\"),b.setExpandProperties(c))};a.getResizeProperties=function(){if(1083<=b.getSdkVersionInt())return window.mraid.broadcastEvent(\"error\",\"Method not supported\",\"getResizeProperties\"),null;window.mraid.broadcastEvent(\"error\",\"MRAID getResizeProperties is deprecated\",\"getResizeProperties\");return b.getResizeProperties()};a.setResizeProperties=function(a){1083<=b.getSdkVersionInt()?window.mraid.broadcastEvent(\"error\",\"Method not supported\",\n\"setResizeProperties\"):(window.mraid.broadcastEvent(\"error\",\"MRAID setResizeProperties is deprecated\",\"setResizeProperties\"),b.setResizeProperties(a))};a.getOrientationProperties=b.getOrientationProperties;a.setOrientationProperties=b.setOrientationProperties;a.expand=function(a){try{1083<=b.getSdkVersionInt()?window.mraid.broadcastEvent(\"error\",\"Method not supported\",\"expand\"):(window.mraid.broadcastEvent(\"error\",\"MRAID expand is deprecated\",\"expand\"),b.expand(a))}catch(c){window.mraid.broadcastEvent(\"error\",\n\"error\",\"expand\")}};a.getMaxSize=b.getMaxSize;a.getState=b.getState;a.isViewable=b.isViewable;a.createCalendarEvent=function(a){window.mraid.broadcastEvent(\"error\",\"Method not supported\",\"createCalendarEvent\")};a.open=function(c){b.detectAndBlockFraud(\"mraid.open\")||(\"string\"!=typeof c?a.broadcastEvent(\"error\",\"URL is required.\",\"open\"):b.open(c))};a.resize=function(){try{1083<=b.getSdkVersionInt()?window.mraid.broadcastEvent(\"error\",\"MRAID resize not supported\",\"resize\"):(window.mraid.broadcastEvent(\"error\",\n\"MRAID resize is deprecated\",\"resize\"),b.expand())}catch(a){window.mraid.broadcastEvent(\"error\",\"error\",\"expand\")}};a.getVersion=function(){return\"3.0\"};a.getPlacementType=b.getPlacementType;a.playVideo=function(a){b.playVideo(a)};a.getScreenSize=b.getScreenSize;a.getCurrentPosition=b.getCurrentPosition;a.getDefaultPosition=b.getDefaultPosition;a.supports=function(a){return b.supports(a)};a.storePicture=function(c){\"string\"!=typeof c?a.broadcastEvent(\"error\",\"Request must specify a valid URL\",\"storePicture\"):\nb.storePicture(c)};a.unload=function(){b.unload()};a.getCurrentAppOrientation=b.getCurrentAppOrientation;a.getLocation=function(){return null};a.getAudioVolume=b.getAudioVolume})();\n(function(){var a=window.imraidview={},b=!1;a.setOrientationProperties=function(c){try{c?(\"undefined\"!=typeof c.allowOrientationChange&&(mraidview.orientationProperties.allowOrientationChange=c.allowOrientationChange),\"undefined\"!=typeof c.forceOrientation&&(mraidview.orientationProperties.forceOrientation=c.forceOrientation),\"undefined\"!=typeof c.direction&&(mraidview.orientationProperties.direction=c.direction)):c=null,sdkController.setOrientationProperties(\"window.imraidview\",mraidview.stringify(mraidview.orientationProperties))}catch(b){a.showAlert(\"setOrientationProperties: \"+\nb+\", props = \"+c)}};a.getOrientationProperties=function(){return mraidview.orientationProperties};a.firePostStatusEvent=function(a){window.imraid.broadcastEvent(\"postStatus\",a)};a.fireMediaTrackingEvent=function(a,b){var d={};d.name=a;var e=\"inmobi_media_\"+a;\"undefined\"!=typeof b&&(null!=b&&\"\"!=b)&&(e=e+\"_\"+b);window.imraid.broadcastEvent(e,d)};a.fireMediaErrorEvent=function(a,b){var d={name:\"error\"};d.code=b;var e=\"inmobi_media_\"+d.name;\"undefined\"!=typeof a&&(null!=a&&\"\"!=a)&&(e=e+\"_\"+a);window.imraid.broadcastEvent(e,\nd)};a.fireMediaTimeUpdateEvent=function(a,b,d){var e={name:\"timeupdate\",target:{}};e.target.currentTime=b;e.target.duration=d;b=\"inmobi_media_\"+e.name;\"undefined\"!=typeof a&&(null!=a&&\"\"!=a)&&(b=b+\"_\"+a);window.imraid.broadcastEvent(b,e)};a.saveContent=function(a,b,d){window.imraid.addEventListener(\"saveContent_\"+a,d);sdkController.saveContent(\"window.imraidview\",a,b)};a.cancelSaveContent=function(a){sdkController.cancelSaveContent(\"window.imraidview\",a)};a.disableCloseRegion=function(a){sdkController.disableCloseRegion(\"window.imraidview\",\na)};a.fireGalleryImageSelectedEvent=function(a,b,d){var e=new Image;e.src=\"data:image/jpeg;base64,\"+a;e.width=b;e.height=d;window.imraid.broadcastEvent(\"galleryImageSelected\",e)};a.fireCameraPictureCatpturedEvent=function(a,b,d){var e=new Image;e.src=\"data:image/jpeg;base64,\"+a;e.width=b;e.height=d;window.imraid.broadcastEvent(\"cameraPictureCaptured\",e)};a.fireMediaCloseEvent=function(a,b,d){var e={name:\"close\"};e.viaUserInteraction=b;e.target={};e.target.currentTime=d;b=\"inmobi_media_\"+e.name;\"undefined\"!=\ntypeof a&&(null!=a&&\"\"!=a)&&(b=b+\"_\"+a);window.imraid.broadcastEvent(b,e)};a.fireMediaVolumeChangeEvent=function(a,b,d){var e={name:\"volumechange\",target:{}};e.target.volume=b;e.target.muted=d;b=\"inmobi_media_\"+e.name;\"undefined\"!=typeof a&&(null!=a&&\"\"!=a)&&(b=b+\"_\"+a);window.imraid.broadcastEvent(b,e)};a.fireDeviceMuteChangeEvent=function(a){window.imraid.broadcastEvent(\"deviceMuted\",a)};a.fireDeviceVolumeChangeEvent=function(a){window.imraid.broadcastEvent(\"deviceVolumeChange\",a)};a.fireHeadphonePluggedEvent=\nfunction(a){window.imraid.broadcastEvent(\"headphones\",a)};a.showAlert=function(a){sdkController.showAlert(\"window.imraidview\",a)};a.openExternal=function(c,b){try{600<=getSdkVersionInt()?sdkController.openExternal(\"window.imraidview\",c,b):sdkController.openExternal(\"window.imraidview\",c)}catch(d){a.showAlert(\"openExternal: \"+d)}};a.log=function(c){try{sdkController.log(\"window.imraidview\",c)}catch(b){a.showAlert(\"log: \"+b)}};a.getPlatform=function(){return\"android\"};a.asyncPing=function(c){try{sdkController.asyncPing(\"window.imraidview\",\nc)}catch(b){a.showAlert(\"asyncPing: \"+b)}};a.startListeningDeviceMuteEvents=function(){sdkController.registerDeviceMuteEventListener(\"window.imraidview\")};a.stopListeningDeviceMuteEvents=function(){sdkController.unregisterDeviceMuteEventListener(\"window.imraidview\")};a.startListeningDeviceVolumeChange=function(){sdkController.registerDeviceVolumeChangeEventListener(\"window.imraidview\")};a.stopListeningDeviceVolumeChange=function(){sdkController.unregisterDeviceVolumeChangeEventListener(\"window.imraidview\")};\na.startListeningHeadphonePluggedEvents=function(){sdkController.registerHeadphonePluggedEventListener(\"window.imraidview\")};a.stopListeningHeadphonePluggedEvents=function(){sdkController.unregisterHeadphonePluggedEventListener(\"window.imraidview\")};getSdkVersionInt=function(){for(var c=a.getSdkVersion().split(\".\"),b=c.length,d=\"\",e=0;e<b;e++)d+=c[e];return parseInt(d)};a.getSdkVersionInt=getSdkVersionInt;a.getSdkVersion=function(){return window._im_imaiview.getSdkVersion()};a.supports=function(a){console.log(\"bridge: supports (IMRAID)\");\nif(\"string\"!=typeof a)window.imraid.broadcastEvent(\"error\",\"Supports method expects string parameter\",\"supports\");else return\"false\"!=sdkController.supports(\"window.imraidview\",a)};a.postToSocial=function(c,b,d,e){window.imraid.broadcastEvent(\"error\",\"Method not supported\",\"postToSocial\");a.log(\"Method postToSocial not supported\")};a.incentCompleted=function(a){if(\"object\"!=typeof a||null==a)sdkController.incentCompleted(\"window.imraidview\",null);else try{sdkController.incentCompleted(\"window.imraidview\",\nJSON.stringify(a))}catch(b){sdkController.incentCompleted(\"window.imraidview\",null)}};a.getOrientation=function(){try{return String(sdkController.getOrientation(\"window.imraidview\"))}catch(c){a.showAlert(\"getOrientation: \"+c)}};a.acceptAction=function(c){try{sdkController.acceptAction(\"window.imraidview\",mraidview.stringify(c))}catch(b){a.showAlert(\"acceptAction: \"+b+\", params = \"+c)}};a.rejectAction=function(c){try{sdkController.rejectAction(\"window.imraidview\",mraidview.stringify(c))}catch(b){a.showAlert(\"rejectAction: \"+\nb+\", params = \"+c)}};a.updateToPassbook=function(c){window.imraid.broadcastEvent(\"error\",\"Method not supported\",\"updateToPassbook\");a.log(\"Method not supported\")};a.isDeviceMuted=function(){return\"false\"!=sdkController.isDeviceMuted(\"window.imraidview\")};a.getDeviceVolume=function(){return 603>=getSdkVersionInt()?-1:sdkController.getDeviceVolume(\"window.imraidview\")};a.isHeadPhonesPlugged=function(){return\"false\"!=sdkController.isHeadphonePlugged(\"window.imraidview\")};a.sendSaveContentResult=function(){window.imraid.sendSaveContentResult.apply(window.imraid,\narguments)};a.broadcastEvent=function(){window.imraid.broadcastEvent.apply(window.imraid,arguments)};a.disableBackButton=function(a){void 0==a||\"boolean\"!=typeof a?console.log(\"disableBackButton called with invalid params\"):sdkController.disableBackButton(\"window.imraidview\",a)};a.isBackButtonDisabled=function(){return sdkController.isBackButtonDisabled(\"window.imraidview\")};a.startListeningForBackButtonPressedEvent=function(){sdkController.registerBackButtonPressedEventListener(\"window.imraidview\")};\na.stopListeningForBackButtonPressedEvent=function(){sdkController.unregisterBackButtonPressedEventListener(\"window.imraidview\")};a.hideStatusBar=function(){};a.setOpaqueBackground=function(){};a.startDownloader=function(a,b,d){682<=getSdkVersionInt()&&sdkController.startDownloader(\"window.imraidview\",a,b,d)};a.registerDownloaderCallbacks=function(){682<=getSdkVersionInt()&&sdkController.registerDownloaderCallbacks(\"window.imraidview\")};a.unregisterDownloaderCallbacks=function(){682<=getSdkVersionInt()&&\nsdkController.unregisterDownloaderCallbacks(\"window.imraidview\")};a.getDownloadProgress=function(){return 682<=getSdkVersionInt()?sdkController.getDownloadProgress(\"window.imraidview\"):-1};a.getDownloadStatus=function(){return 682<=getSdkVersionInt()?sdkController.getDownloadStatus(\"window.imraidview\"):-1};a.fireEvent=function(a){700<=getSdkVersionInt()&&(\"fireSkip\"===a?sdkController.fireSkip(\"window.imraidview\"):\"fireComplete\"===a?sdkController.fireComplete(\"window.imraidview\"):\"showEndCard\"===a&&\nsdkController.showEndCard(\"window.imraidview\"))};a.saveBlob=function(a){700<=getSdkVersionInt()&&sdkController.saveBlob(\"window.imraidview\",a)};a.getBlob=function(a,b){700<=getSdkVersionInt()&&sdkController.getBlob(a,b)};a.setCloseEndCardTracker=function(a){700<=getSdkVersionInt()&&sdkController.setCloseEndCardTracker(\"window.imraidview\",a)};a.getRenderableAdIndexes=function(){try{if(917<=getSdkVersionInt())return sdkController.getRenderableAdIndexes(\"window.imraidview\")}catch(a){}return\"[]\"};a.getCurrentRenderingIndex=\nfunction(){try{if(917<=getSdkVersionInt())return sdkController.getCurrentRenderingIndex(\"window.imraidview\")}catch(a){}return-1};a.showAd=function(a){try{917<=getSdkVersionInt()&&sdkController.showAd(\"window.imraidview\",a)}catch(b){}};a.timeSinceShow=function(){try{if(917<=getSdkVersionInt())return sdkController.timeSinceShow(\"window.imraidview\")}catch(a){}return-1};a.getShowTimeStamp=function(){try{if(917<=getSdkVersionInt())return sdkController.getShowTimeStamp(\"window.imraidview\")}catch(a){}return-1};\na.closeAll=function(){try{917<=getSdkVersionInt()&&sdkController.closeAll(\"window.imraidview\")}catch(a){}};a.loadAd=function(a){try{917<=getSdkVersionInt()&&sdkController.loadAd(\"window.imraidview\",a)}catch(b){}};a.setAdContext=function(a){try{917<=getSdkVersionInt()&&sdkController.setAdContext(\"window.imraidview\",a)}catch(b){}};a.getAdContext=function(){try{if(917<=getSdkVersionInt())return sdkController.getAdContext(\"window.imraidview\")}catch(a){}return\"\"};a.openWithoutTracker=function(a){try{\"undefined\"==\ntypeof a&&(a=null),sdkController.openWithoutTracker(\"window.imraidview\",a)}catch(b){}};a.impressionRendered=function(){window.imraid.broadcastEvent(\"impressionRendered\")};a.customExpandInNative=function(a,b,d){try{void 0==a||\"string\"!=typeof a?console.log(\"url called with invalid params\"):void 0==b||\"number\"!=typeof b?console.log(\"screenPercentage called with invalid params\"):void 0==d||\"boolean\"!=typeof d?console.log(\"hideCloseButton called with invalid params\"):sdkController.customExpandInNative(\"window.imraidview\",\na,b,d)}catch(e){}};a.customExpand=function(b,f,d,e,g){try{void 0==d||\"number\"!=typeof d?console.log(\"screenPercentage called with invalid params\"):void 0==f||\"number\"!=typeof f?console.log(\"inputType called with invalid params\"):void 0==e||\"boolean\"!=typeof e?console.log(\"topNavBarVisible called with invalid params\"):void 0==g||\"boolean\"!=typeof g?console.log(\"bottomNavBarVisible called with invalid params\"):sdkController.customExpand(\"window.imraidview\",b,f,d,e,g)}catch(h){a.showAlert(\"executeNativeCustomExpand: \"+\nh+\", input = \"+b+\", inputType = \"+f+\", screenPercentage = \"+d+\", bottomNavBarVisible = \"+g+\", topNavBarVisible = \"+e)}};a.closeCustomExpand=function(){try{sdkController.closeCustomExpand(\"window.imraidview\")}catch(a){}};a.onGestureDetected=function(a,b){window.imraid.broadcastEvent(\"onGestureDetected\",a,b)};a.onUserLandingCompleted=function(){window.imraid.broadcastEvent(\"onUserLandingCompleted\")};a.onUserInteraction=function(){window.imraid.broadcastEvent(\"onUserInteraction\")};a.impressionFired=\nfunction(){try{sdkController.impressionFired(\"window.imraidview\")}catch(a){}};a.getMaxDeviceVolume=function(){try{return sdkController.getMaxDeviceVolume(\"window.imraidview\")}catch(a){return 15}};a.zoom=function(a){try{sdkController.zoom(\"window.imraidview\",a)}catch(b){}};a.onAudioStateChanged=function(a){try{sdkController.onAudioStateChanged(\"window.imraidview\",a)}catch(b){}};a.submitAdReport=function(a){try{sdkController.submitAdReport(\"window.imraidview\",void 0!=a.adQualityUrl?a.adQualityUrl:null,\nvoid 0!=a.enableUserAdReportScreenshot?a.enableUserAdReportScreenshot:null,void 0!=a.templateInfo?a.templateInfo:null)}catch(b){}};a.logTelemetryEvent=function(a){try{var b=void 0!=a.eventType?a.eventType:null,d=void 0!=a.payload?a.payload:null;a=null;null!=d&&(a=mraidview.stringify(d));sdkController.logTelemetryEvent(\"window.imraidview\",b,a)}catch(e){}};a.onUserAudioMuteInteraction=function(a){try{sdkController.onUserAudioMuteInteraction(\"window.imraidview\",a)}catch(b){}};a.enableFallbackViewabilityFunctionality=\nfunction(){b=!0;a.checkFallbackViewable()&&window.mraid.broadcastEvent(\"viewableChange\",!0);mraid.addEventListener(\"sizeChange\",function(){window.mraid.broadcastEvent(\"viewableChange\",a.checkFallbackViewable())})};a.checkFallbackViewable=function(){try{var b=mraidview.getCurrentPosition(),f=b.height;return 40<=b.width&&40<=f?!0:!1}catch(d){a.showAlert(\"checkFallbackViewable: \"+d)}};a.fallbackViewabilityEnabled=function(){return b};a.getSafeArea=function(){try{return JSON.parse(sdkController.getSafeArea(\"window.imraidview\"))}catch(a){return null}}})();\n(function(){var a=window.imraid=new InmobiObj,b=window.imraidview;a.getOrientation=b.getOrientation;a.setOrientationProperties=b.setOrientationProperties;a.getOrientationProperties=b.getOrientationProperties;a.saveContentIDMap={};a.saveContent=function(c,d,e){var g=arguments.length,h,k=null;if(3>g){if(\"function\"===typeof arguments[g-1])h=arguments[g-1];else return;k={reason:1}}else a.saveContentIDMap[c]&&(h=arguments[2],k={reason:11,url:arguments[1]});\"function\"!==!h&&(k?(window.imraid.addEventListener(\"saveContent_failed_\"+\nc,h),window.imraid.sendSaveContentResult(\"saveContent_failed_\"+c,\"failed\",JSON.stringify(k))):(a.removeEventListener(\"saveContent_\"+c),a.saveContentIDMap[c]=!0,b.saveContent(c,d,e)))};a.cancelSaveContent=function(a){b.cancelSaveContent(a)};a.asyncPing=function(c){\"string\"!=typeof c?a.broadcastEvent(\"error\",\"URL is required.\",\"asyncPing\"):b.asyncPing(c)};a.disableCloseRegion=b.disableCloseRegion;a.getSdkVersion=b.getSdkVersion;a.log=function(c){\"undefined\"==typeof c?a.broadcastEvent(\"error\",\"message is required.\",\n\"log\"):\"string\"==typeof c?b.log(c):b.log(JSON.stringify(c))};a.getInMobiAIVersion=function(){return\"2.0\"};a.getVendorName=function(){return\"inmobi\"};a.openExternal=function(a,c){console.log(\"openExternal is deprecated, will be removed in future version\");mraidview.detectAndBlockFraud(\"imraid.openExternal\")||b.openExternal(a,c)};a.updateToPassbook=function(c){mraidview.detectAndBlockFraud(\"imraid.updateToPassbook\")||(\"string\"!=typeof c?a.broadcastEvent(\"error\",\"Request must specify a valid URL\",\"updateToPassbook\"):\nb.updateToPassbook(c))};a.postToSocial=function(a,c,e,g){mraidview.detectAndBlockFraud(\"imraid.postToSocial\")||b.postToSocial(a,c,e,g)};a.getPlatform=b.getPlatform;a.incentCompleted=b.incentCompleted;a.loadSKStore=b.loadSKStore;a.showSKStore=function(a){mraidview.detectAndBlockFraud(\"imraid.showSKStore\")||b.showSKStore(a)};a.skoverlay=b.skoverlay;a.skoverlayWithSkan=b.skoverlayWithSkan;a.zoom=b.zoom;a.dismissSKOverlay=b.dismissSKOverlay;a.supports=function(a){return b.supports(a)};a.isDeviceMuted=\nfunction(){return!imIsObjValid(a.listeners.deviceMuted)?-1:b.isDeviceMuted()};a.isHeadPhonesPlugged=function(){return!imIsObjValid(a.listeners.headphones)?!1:b.isHeadPhonesPlugged()};a.getDeviceVolume=function(){return b.getDeviceVolume()};a.setDeviceVolume=function(a){b.setDeviceVolume(a)};a.hideStatusBar=function(){b.hideStatusBar()};a.setOpaqueBackground=function(){b.setOpaqueBackground()};a.getRenderableAdIndexes=b.getRenderableAdIndexes;a.getCurrentRenderingIndex=b.getCurrentRenderingIndex;a.showAd=\nb.showAd;a.timeSinceShow=b.timeSinceShow;a.closeAll=b.closeAll;a.loadAd=b.loadAd;a.setAdContext=b.setAdContext;a.getAdContext=b.getAdContext;a.getShowTimeStamp=b.getShowTimeStamp;a.disableBackButton=b.disableBackButton;a.isBackButtonDisabled=b.isBackButtonDisabled;a.startDownloader=b.startDownloader;a.getDownloadProgress=b.getDownloadProgress;a.getDownloadStatus=b.getDownloadStatus;a.fireEvent=b.fireEvent;a.saveBlob=b.saveBlob;a.getBlob=b.getBlob;a.setCloseEndCardTracker=b.setCloseEndCardTracker;\na.openWithoutTracker=b.openWithoutTracker;a.impressionRendered=b.impressionRendered;a.onGestureDetected=b.onGestureDetected;a.onUserLandingCompleted=b.onUserLandingCompleted;a.customExpand=b.customExpand;a.closeCustomExpand=b.closeCustomExpand;a.customExpandInNative=b.customExpandInNative;a.impressionFired=b.impressionFired;a.getImraidVersion=b.getImraidVersion;a.getMaxDeviceVolume=b.getMaxDeviceVolume;a.onAudioStateChanged=b.onAudioStateChanged;a.onUserAudioMuteInteraction=b.onUserAudioMuteInteraction;\na.submitAdReport=b.submitAdReport;a.enableFallbackViewabilityFunctionality=b.enableFallbackViewabilityFunctionality;a.logTelemetryEvent=b.logTelemetryEvent;a.getSafeArea=b.getSafeArea;a.onReceviedSKANCallback=b.onReceviedSKANCallback;a.getOpenMode=b.getOpenMode;try{a.addEventListener(\"onUserLandingCompleted\",function(){1080>b.getSdkVersionInt()&&a.broadcastEvent(\"onUserLandingInitialized\")})}catch(c){}})();\n(function(){var a=window._im_imaiview={ios:{}};window.imaiview=a;a.broadcastEvent=function(){for(var a=Array(arguments.length),c=0;c<arguments.length;c++)a[c]=arguments[c];c=a.shift();try{window.mraid.broadcastEvent(c,a)}catch(f){}};a.getPlatform=function(){return\"android\"};a.getPlatformVersion=function(){return sdkController.getPlatformVersion(\"window.imaiview\")};a.log=function(a){sdkController.log(\"window.imaiview\",a)};a.openEmbedded=function(a){sdkController.openEmbedded(\"window.imaiview\",a)};\na.openExternal=function(a,c){600<=getSdkVersionInt()?sdkController.openExternal(\"window.imaiview\",a,c):sdkController.openExternal(\"window.imaiview\",a)};a.ping=function(a,c){sdkController.ping(\"window.imaiview\",a,c)};a.pingInWebView=function(a,c){sdkController.pingInWebView(\"window.imaiview\",a,c)};a.getSdkVersion=function(){try{var a=sdkController.getSdkVersion(\"window.imaiview\");if(\"string\"==typeof a&&null!=a)return a}catch(c){return\"3.7.0\"}};a.onUserInteraction=function(a){if(\"object\"!=typeof a||\nnull==a)sdkController.onUserInteraction(\"window.imaiview\",null);else try{sdkController.onUserInteraction(\"window.imaiview\",JSON.stringify(a))}catch(c){sdkController.onUserInteraction(\"window.imaiview\",null)}};a.fireAdReady=function(){sdkController.fireAdReady(\"window.imaiview\")};a.fireAdFailed=function(){sdkController.fireAdFailed(\"window.imaiview\")};a.broadcastEvent=function(){window.imai.broadcastEvent.apply(window.imai,arguments)}})();\n(function(){var a=window._im_imaiview;window._im_imai=new InmobiObj;window._im_imai.ios=new InmobiObj;var b=window._im_imai;window.imai=window._im_imai;b.matchString=function(a,b){if(\"string\"!=typeof a||null==a||null==b)return-1;var d=-1;try{d=a.indexOf(b)}catch(e){}return d};b.isHttpUrl=function(a){return\"string\"!=typeof a||null==a?!1:0==b.matchString(a,\"http://\")?!0:0==b.matchString(a,\"https://\")?!0:!1};b.appendTapParams=function(a,f,d){if(!imIsObjValid(f)||!imIsObjValid(d))return a;b.isHttpUrl(a)&&\n(a=-1==b.matchString(a,\"?\")?a+(\"?u-tap-o=\"+f+\",\"+d):a+(\"&u-tap-o=\"+f+\",\"+d));return a};b.performAdClick=function(a,f){f=f||event;if(imIsObjValid(a)){var d=a.clickConfig,e=a.landingConfig;if(!imIsObjValid(d)&&!imIsObjValid(e))b.log(\"click/landing config are invalid, Nothing to process .\"),this.broadcastEvent(\"error\",\"click/landing config are invalid, Nothing to process .\");else{var g=null,h=null,k=null,m=null,n=null,l=null,q=null,p=null;if(imIsObjValid(f))try{m=f.changedTouches[0].pageX,n=f.changedTouches[0].pageY}catch(r){n=\nm=0}imIsObjValid(e)?imIsObjValid(d)?(l=e.url,q=e.fallbackUrl,p=e.urlType,g=d.url,h=d.pingWV,k=d.fr):(l=e.url,p=e.urlType):(l=d.url,p=d.urlType);d=b.getPlatform();try{if(\"boolean\"!=typeof k&&\"number\"!=typeof k||null==k)k=!0;if(0>k||1<k)k=!0;if(\"boolean\"!=typeof h&&\"number\"!=typeof h||null==h)h=!0;if(0>h||1<h)h=!0;if(\"number\"!=typeof p||null==p)p=0;g=b.appendTapParams(g,m,n);imIsObjValid(g)?!0==h?b.pingInWebView(g,k):b.ping(g,k):b.log(\"clickurl provided is null.\");if(imIsObjValid(l))switch(imIsObjValid(g)||\n(l=b.appendTapParams(l,m,n)),p){case 1:b.openEmbedded(l);break;case 2:\"ios\"==d?b.ios.openItunesProductView(l):this.broadcastEvent(\"error\",\"Cannot process openItunesProductView for os\"+d);break;default:b.openExternal(l,q)}else b.log(\"Landing url provided is null.\")}catch(s){}}}else b.log(\" invalid config, nothing to process .\"),this.broadcastEvent(\"error\",\"invalid config, nothing to process .\")};b.performActionClick=function(a,f){f=f||event;if(imIsObjValid(a)){var d=a.clickConfig,e=a.landingConfig;\nif(!imIsObjValid(d)&&!imIsObjValid(e))b.log(\"click/landing config are invalid, Nothing to process .\"),this.broadcastEvent(\"error\",\"click/landing config are invalid, Nothing to process .\");else{var g=null,h=null,k=null,m=null,n=null;if(imIsObjValid(f))try{m=f.changedTouches[0].pageX,n=f.changedTouches[0].pageY}catch(l){n=m=0}imIsObjValid(d)&&(g=d.url,h=d.pingWV,k=d.fr);try{if(\"boolean\"!=typeof k&&\"number\"!=typeof k||null==k)k=!0;if(0>k||1<k)k=!0;if(\"boolean\"!=typeof h&&\"number\"!=typeof h||null==h)h=\n!0;if(0>h||1<h)h=!0;g=b.appendTapParams(g,m,n);imIsObjValid(g)?!0==h?b.pingInWebView(g,k):b.ping(g,k):b.log(\"clickurl provided is null.\");b.onUserInteraction(e)}catch(q){}}}else b.log(\" invalid config, nothing to process .\"),this.broadcastEvent(\"error\",\"invalid config, nothing to process .\")};b.getVersion=function(){return\"1.0\"};b.getPlatform=a.getPlatform;b.getPlatformVersion=a.getPlatformVersion;b.log=a.log;b.openEmbedded=function(b){console.log(\"openEmbedded is deprecated, will be removed in future version\");\nmraidview.detectAndBlockFraud(\"imai.openEmbedded\")||a.openEmbedded(b)};b.openExternal=function(b,f){console.log(\"openExternal is deprecated, will be removed in future version\");mraidview.detectAndBlockFraud(\"imai.openExternal\")||a.openExternal(b,f)};b.ping=a.ping;b.pingInWebView=a.pingInWebView;b.onUserInteraction=a.onUserInteraction;b.getSdkVersion=a.getSdkVersion;b.loadSKStore=a.loadSKStore;b.showSKStore=function(b){mraidview.detectAndBlockFraud(\"imai.showSKStore\")||a.showSKStore(b)};b.ios.openItunesProductView=\nfunction(b){mraidview.detectAndBlockFraud(\"imai.ios.openItunesProductView\")||a.ios.openItunesProductView(b)};b.fireAdReady=a.fireAdReady;b.fireAdFailed=a.fireAdFailed})();";
        }
        InterfaceC0879f5 interfaceC0879f53 = this.f22137i;
        if (interfaceC0879f53 != null) {
            String TAG2 = P0;
            kotlin.jvm.internal.r.f(TAG2, "TAG");
            ((C0894g5) interfaceC0879f53).a(TAG2, "Returning fetched Mraid Js string.");
            return a10;
        }
        return a10;
    }

    public final K9 getOrientationProperties() {
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String str = P0;
            ((C0894g5) interfaceC0879f5).a(str, Wa.a(this, str, "TAG", "getOrientationProperties "));
        }
        return this.f22156r0;
    }

    public final long getPlacementId() {
        return this.L;
    }

    @Override // com.inmobi.media.InterfaceC1135x
    public byte getPlacementType() {
        return this.f22123b;
    }

    public InterfaceC1135x getReferenceContainer() {
        return this.S;
    }

    public final JSONArray getRenderableAdIndexes() {
        JSONArray N;
        Z z10 = this.V;
        if (z10 == null || (N = ((Q0) z10).N()) == null) {
            return new JSONArray();
        }
        return N;
    }

    public final AdConfig.RenderingConfig getRenderingConfig() {
        AdConfig adConfig = this.f22153q;
        if (adConfig == null) {
            kotlin.jvm.internal.r.x("mAdConfig");
            adConfig = null;
        }
        return adConfig.getRendering();
    }

    public final JSONObject getSafeArea() {
        Od od2;
        Pd pd2 = this.f22170y0;
        if (pd2 == null) {
            return null;
        }
        Integer f10 = N3.f();
        if (f10 != null || (f10 = N3.f21750g) != null) {
            od2 = (Od) pd2.f21864d.get(Integer.valueOf(f10.intValue()));
        } else {
            od2 = null;
        }
        if (od2 == null) {
            return null;
        }
        return od2.a();
    }

    public final boolean getShouldFireLandingPageBeacons() {
        return this.f22168x0;
    }

    public final long getShowTimeStamp() {
        Z z10 = this.V;
        if (z10 != null) {
            return ((Q0) z10).O();
        }
        return 0L;
    }

    public Map<String, S0> getTelemetryManagerMap() {
        return this.A0;
    }

    public C1064rc getTelemetryOnAdImpression() {
        S0 s02;
        Map<String, S0> telemetryManagerMap = getTelemetryManagerMap();
        if (telemetryManagerMap != null) {
            s02 = telemetryManagerMap.get("AdImpressionSuccessful");
        } else {
            s02 = null;
        }
        return new C1064rc(s02, this.f22154q0, getCreativeId(), getMarkupType());
    }

    public final boolean getUnloaded() {
        return this.f22172z0;
    }

    public final rd getVISIBILITY_CHANGE_LISTENER() {
        return this.G0;
    }

    @Override // com.inmobi.media.InterfaceC1135x
    public View getVideoContainerView() {
        return null;
    }

    public final String getViewState() {
        return this.f22149o;
    }

    @Override // com.inmobi.media.Aa
    public long getViewTouchTimestamp() {
        return this.f22133g;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0090 A[Catch: Exception -> 0x00d7, TryCatch #0 {Exception -> 0x00d7, blocks: (B:13:0x0050, B:15:0x0055, B:17:0x0062, B:19:0x0066, B:21:0x006e, B:25:0x0084, B:27:0x0090, B:30:0x0097, B:33:0x00b2, B:35:0x00b6, B:36:0x00c5, B:38:0x00c9), top: B:46:0x0050 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b2 A[Catch: Exception -> 0x00d7, TryCatch #0 {Exception -> 0x00d7, blocks: (B:13:0x0050, B:15:0x0055, B:17:0x0062, B:19:0x0066, B:21:0x006e, B:25:0x0084, B:27:0x0090, B:30:0x0097, B:33:0x00b2, B:35:0x00b6, B:36:0x00c5, B:38:0x00c9), top: B:46:0x0050 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b6 A[SYNTHETIC] */
    @Override // com.inmobi.media.InterfaceC1135x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.inmobi.media.AbstractC0992md getViewableAd() {
        /*
            Method dump skipped, instructions count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Ya.getViewableAd():com.inmobi.media.md");
    }

    public final int[] getViewableFrameArray() {
        return this.f22128d0;
    }

    public final Md getWindowInsetListener() {
        return this.C0;
    }

    public final void h() {
        if (this.D.get()) {
            InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
            if (interfaceC0879f5 != null) {
                String TAG = P0;
                kotlin.jvm.internal.r.f(TAG, "TAG");
                ((C0894g5) interfaceC0879f5).b(TAG, "fireAdReady called on destroyed view");
            }
        } else if (this.f22172z0) {
            InterfaceC0879f5 interfaceC0879f52 = this.f22137i;
            if (interfaceC0879f52 != null) {
                String TAG2 = P0;
                kotlin.jvm.internal.r.f(TAG2, "TAG");
                ((C0894g5) interfaceC0879f52).a(TAG2, "fireAdReady " + this + " - Ad is already unloaded");
            }
        } else {
            C0885fb c0885fb = this.O;
            if (c0885fb != null) {
                Map a10 = c0885fb.a();
                long j10 = c0885fb.f22464b;
                ScheduledExecutorService scheduledExecutorService = Xc.f22080a;
                a10.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j10));
                C0931ic c0931ic = C0931ic.f22580a;
                C0931ic.b("FireAdReady", a10, EnumC0991mc.f22736a);
            }
            InterfaceC0879f5 interfaceC0879f53 = this.f22137i;
            if (interfaceC0879f53 != null) {
                String str = P0;
                ((C0894g5) interfaceC0879f53).a(str, Wa.a(this, str, "TAG", "fireAdReady "));
            }
            this.f22146m0 = true;
            if (this.f22139j == 0) {
                j();
            }
            y();
            getListener().h(this);
        }
    }

    public final void i() {
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String str = P0;
            ((C0894g5) interfaceC0879f5).a(str, Wa.a(this, str, "TAG", "fireClickTrackers "));
        }
        Z2 z22 = this.I0;
        if (z22 != null && !z22.f22187g.get()) {
            z22.f22184d.f22369g = 1;
            kotlin.jvm.internal.r.d(z22.f22183c);
        }
        InterfaceC0879f5 interfaceC0879f52 = this.f22137i;
        if (interfaceC0879f52 != null) {
            String str2 = P0;
            ((C0894g5) interfaceC0879f52).a(str2, Wa.a(this, str2, "TAG", "fireOnUserInteraction "));
        }
        b("window.imraidview.onUserInteraction();");
        getListener().b(this);
    }

    public final void j() {
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String str = P0;
            ((C0894g5) interfaceC0879f5).a(str, Wa.a(this, str, "TAG", "fireImpression "));
        }
        if (!kotlin.jvm.internal.r.b("video", this.f22154q0) && !kotlin.jvm.internal.r.b("audio", this.f22154q0)) {
            InterfaceC0879f5 interfaceC0879f52 = this.f22137i;
            if (interfaceC0879f52 != null) {
                String str2 = P0;
                ((C0894g5) interfaceC0879f52).a(str2, Wa.a(this, str2, "TAG", "recordContextualData "));
            }
            Z2 z22 = this.I0;
            if (z22 != null) {
                z22.a();
            }
            b("window.imraidview.impressionRendered();");
            getListener().c(this);
        }
    }

    public final boolean k() {
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String str = P0;
            StringBuilder a10 = AbstractC0940j6.a(str, "TAG", "hasUserInteracted ");
            a10.append(getViewTouchTimestamp());
            a10.append(' ');
            a10.append(getRenderingConfig().getUserTouchResetTime());
            ((C0894g5) interfaceC0879f5).a(str, a10.toString());
        }
        if (getRenderingConfig().getAutoRedirectionEnforcement() && !this.U && (getViewTouchTimestamp() == -1 || SystemClock.elapsedRealtime() - getViewTouchTimestamp() >= getRenderingConfig().getUserTouchResetTime())) {
            return false;
        }
        return true;
    }

    public final boolean l() {
        if ((kotlin.jvm.internal.r.b(getAdType(), "banner") && getAdConfig().getMraid3Config().getBannerEnabled()) || (kotlin.jvm.internal.r.b(getAdType(), "int") && getAdConfig().getMraid3Config().getInterstitialEnabled())) {
            return true;
        }
        return false;
    }

    public final void m() {
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String str = P0;
            ((C0894g5) interfaceC0879f5).a(str, Wa.a(this, str, "TAG", "onUserLandingCompleted "));
        }
        b("window.imraid.broadcastEvent('onUserLandingCompleted');");
    }

    public final void n() {
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String str = P0;
            ((C0894g5) interfaceC0879f5).a(str, Wa.a(this, str, "TAG", "processUnload "));
        }
        if (this.D.get()) {
            InterfaceC0879f5 interfaceC0879f52 = this.f22137i;
            if (interfaceC0879f52 != null) {
                String TAG = P0;
                kotlin.jvm.internal.r.f(TAG, "TAG");
                ((C0894g5) interfaceC0879f52).b(TAG, "unload called on destroyed view");
            }
        } else if (!l()) {
            InterfaceC0879f5 interfaceC0879f53 = this.f22137i;
            if (interfaceC0879f53 != null) {
                String TAG2 = P0;
                kotlin.jvm.internal.r.f(TAG2, "TAG");
                ((C0894g5) interfaceC0879f53).b(TAG2, "mraid 3.0 is not enabled");
            }
        } else if (this.f22148n0) {
            InterfaceC0879f5 interfaceC0879f54 = this.f22137i;
            if (interfaceC0879f54 != null) {
                String TAG3 = P0;
                kotlin.jvm.internal.r.f(TAG3, "TAG");
                ((C0894g5) interfaceC0879f54).b(TAG3, "unload called on failed view");
            }
        } else if (!this.f22172z0) {
            this.f22172z0 = true;
            P6 p62 = (P6) AbstractC0983m4.f22708d.getValue();
            Runnable runnable = new Runnable() { // from class: af.k4
                @Override // java.lang.Runnable
                public final void run() {
                    Ya.b(Ya.this);
                }
            };
            p62.getClass();
            kotlin.jvm.internal.r.g(runnable, "runnable");
            p62.f21825a.post(runnable);
        }
    }

    public final void o() {
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String str = P0;
            ((C0894g5) interfaceC0879f5).c(str, Wa.a(this, str, "TAG", "setCurrentPosition "));
        }
        this.f22161u = new JSONObject();
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        try {
            JSONObject jSONObject = this.f22161u;
            if (jSONObject != null) {
                jSONObject.put("x", AbstractC1152y2.b(iArr[0] / N3.b()));
            }
            JSONObject jSONObject2 = this.f22161u;
            if (jSONObject2 != null) {
                jSONObject2.put("y", AbstractC1152y2.b(iArr[1] / N3.b()));
            }
            int b10 = AbstractC1152y2.b(getWidth() / N3.b());
            int b11 = AbstractC1152y2.b(getHeight() / N3.b());
            JSONObject jSONObject3 = this.f22161u;
            if (jSONObject3 != null) {
                jSONObject3.put("width", b10);
            }
            JSONObject jSONObject4 = this.f22161u;
            if (jSONObject4 != null) {
                jSONObject4.put("height", b11);
            }
        } catch (JSONException unused) {
        }
        synchronized (this.F) {
            this.f22165w = false;
            this.F.notifyAll();
            xj.e0 e0Var = xj.e0.f54843a;
        }
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        ViewGroup viewGroup;
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String str = P0;
            ((C0894g5) interfaceC0879f5).a(str, Wa.a(this, str, "TAG", "onAttachedToWindow "));
        }
        super.onAttachedToWindow();
        C0881f7 c0881f7 = this.f22151p;
        if (c0881f7 != null) {
            S6 s62 = c0881f7.f22452d;
            if (s62 != null) {
                s62.b();
            }
            S6 s63 = c0881f7.f22453e;
            if (s63 != null) {
                s63.b();
            }
            S6 s64 = c0881f7.f22454f;
            if (s64 != null) {
                s64.b();
            }
        }
        InterfaceC0879f5 interfaceC0879f52 = this.f22137i;
        if (interfaceC0879f52 != null) {
            String str2 = P0;
            ((C0894g5) interfaceC0879f52).c(str2, Wa.a(this, str2, "TAG", "setIsViewHardwareAccelerated "));
        }
        this.f22155r = isHardwareAccelerated();
        if (this.f22143l == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewGroup) {
                viewGroup = (ViewGroup) parent;
            } else {
                viewGroup = null;
            }
            this.f22143l = new WeakReference(viewGroup);
        }
        v();
        InterfaceC0879f5 interfaceC0879f53 = this.f22137i;
        if (interfaceC0879f53 != null) {
            String str3 = P0;
            ((C0894g5) interfaceC0879f53).a(str3, Wa.a(this, str3, "TAG", "startTrackingExposure "));
        }
        if (l() && !this.f22129e) {
            this.f22164v0 = new I(this, getAdConfig().getMraid3Config().getExposureChangeInterval(), this.f22136h0, this.f22137i);
        } else {
            InterfaceC0879f5 interfaceC0879f54 = this.f22137i;
            if (interfaceC0879f54 != null) {
                String TAG = P0;
                kotlin.jvm.internal.r.f(TAG, "TAG");
                ((C0894g5) interfaceC0879f54).b(TAG, "exposureTracker is already initialized");
            }
        }
        I i10 = this.f22164v0;
        if (i10 != null) {
            if (i10.f21556i.compareAndSet(false, true)) {
                Throwable e10 = xj.p.e(AbstractC1166z2.a(new F(i10)));
                if (e10 != null) {
                    InterfaceC0879f5 interfaceC0879f55 = i10.f21551d;
                    if (interfaceC0879f55 != null) {
                        ((C0894g5) interfaceC0879f55).b("AdExposureTracker", "Error starting exposure tracking - " + e10.getMessage());
                    }
                    i10.f21556i.set(false);
                    C1127w5 c1127w5 = C1127w5.f23075a;
                    C0846d2 event = new C0846d2(e10);
                    kotlin.jvm.internal.r.g(event, "event");
                    C1127w5.f23078d.a(event);
                }
            } else {
                InterfaceC0879f5 interfaceC0879f56 = i10.f21551d;
                if (interfaceC0879f56 != null) {
                    ((C0894g5) interfaceC0879f56).c("AdExposureTracker", "Exposure tracking is already started");
                }
            }
        }
        InterfaceC0879f5 interfaceC0879f57 = this.f22137i;
        if (interfaceC0879f57 != null) {
            String str4 = P0;
            ((C0894g5) interfaceC0879f57).a(str4, Wa.a(this, str4, "TAG", "startTrackingAudioVolume "));
        }
        if (l() && !this.f22129e) {
            C1065s c1065s = C1065s.f22903a;
            C1065s.a(this.f22137i, this.f22134g0);
        }
        InterfaceC0879f5 interfaceC0879f58 = this.f22137i;
        if (interfaceC0879f58 != null) {
            String TAG2 = P0;
            kotlin.jvm.internal.r.f(TAG2, "TAG");
            ((C0894g5) interfaceC0879f58).a(TAG2, "==== CHECKPOINT REACHED - VISIBLE ====");
        }
        InterfaceC0879f5 interfaceC0879f59 = this.f22137i;
        if (interfaceC0879f59 != null) {
            ((C0894g5) interfaceC0879f59).b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String str = P0;
            ((C0894g5) interfaceC0879f5).a(str, Wa.a(this, str, "TAG", "onDetachedFromWindow "));
        }
        U3 u32 = this.f22150o0;
        C0994n0 c0994n0 = null;
        if (u32 != null) {
            U3.a(u32, 8, true, null, 12);
        }
        C0881f7 c0881f7 = this.f22151p;
        if (c0881f7 != null) {
            S6 s62 = c0881f7.f22452d;
            if (s62 != null) {
                s62.a();
            }
            S6 s63 = c0881f7.f22453e;
            if (s63 != null) {
                s63.a();
            }
            S6 s64 = c0881f7.f22454f;
            if (s64 != null) {
                s64.a();
            }
        }
        InterfaceC0879f5 interfaceC0879f52 = this.f22137i;
        if (interfaceC0879f52 != null) {
            String TAG = P0;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f52).a(TAG, "Detached from window");
        }
        C0994n0 c0994n02 = this.f22158s0;
        if (c0994n02 == null) {
            kotlin.jvm.internal.r.x("adQualityManager");
        } else {
            c0994n0 = c0994n02;
        }
        if (c0994n0.f22746d.get()) {
            c0994n0.a("session end is already triggered");
        } else if (!c0994n0.f22743a.getEnabled()) {
            c0994n0.a("config kill switch - false. ad quality will skip");
        } else if (c0994n0.f22749g == null) {
            c0994n0.a("setup not done. ignore trigger");
        } else {
            c0994n0.f22746d.set(true);
            c0994n0.a(false);
        }
        if (this.f22160t0.get()) {
            ((ScheduledThreadPoolExecutor) AbstractC0983m4.f22706b.getValue()).schedule(new Runnable() { // from class: af.j4
                @Override // java.lang.Runnable
                public final void run() {
                    Ya.a(Ya.this);
                }
            }, 1L, TimeUnit.SECONDS);
        }
        v();
        u();
        InterfaceC0879f5 interfaceC0879f53 = this.f22137i;
        if (interfaceC0879f53 != null) {
            String str2 = P0;
            ((C0894g5) interfaceC0879f53).a(str2, Wa.a(this, str2, "TAG", "stopTrackingAudioVolume "));
        }
        C1065s c1065s = C1065s.f22903a;
        C1065s.c(this.f22137i, this.f22134g0);
        try {
            super.onDetachedFromWindow();
        } catch (IllegalArgumentException e10) {
            InterfaceC0879f5 interfaceC0879f54 = this.f22137i;
            if (interfaceC0879f54 != null) {
                String str3 = P0;
                StringBuilder a10 = AbstractC0940j6.a(str3, "TAG", "Detaching WebView from window encountered an error ( ");
                a10.append(e10.getMessage());
                a10.append(" )");
                ((C0894g5) interfaceC0879f54).b(str3, a10.toString());
            }
        }
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent e10) {
        kotlin.jvm.internal.r.g(e10, "e");
        if (!getRenderingConfig().getSupportedGestures().contains(1)) {
            InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
            if (interfaceC0879f5 != null) {
                String TAG = P0;
                kotlin.jvm.internal.r.f(TAG, "TAG");
                ((C0894g5) interfaceC0879f5).c(TAG, "Double tap gesture is disabled from config");
            }
            return false;
        }
        InterfaceC0879f5 interfaceC0879f52 = this.f22137i;
        if (interfaceC0879f52 != null) {
            String TAG2 = P0;
            kotlin.jvm.internal.r.f(TAG2, "TAG");
            ((C0894g5) interfaceC0879f52).a(TAG2, "onDoubleTapEvent detected \n " + e10);
        }
        setViewTouchTimestamp(SystemClock.elapsedRealtime());
        if (e10.getAction() == 1) {
            JSONArray jSONArray = new JSONArray();
            try {
                jSONArray.put(AbstractC1152y2.c(e10.getX()));
                jSONArray.put(AbstractC1152y2.c(e10.getY()));
            } catch (JSONException e11) {
                InterfaceC0879f5 interfaceC0879f53 = this.f22137i;
                if (interfaceC0879f53 != null) {
                    String TAG3 = P0;
                    kotlin.jvm.internal.r.f(TAG3, "TAG");
                    ((C0894g5) interfaceC0879f53).a(TAG3, "Exception in onDoubleTap", e11);
                }
            }
            JSONArray jSONArray2 = new JSONArray();
            jSONArray2.put(jSONArray);
            b("window.imraidview.onGestureDetected('1', '" + jSONArray2 + "');");
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent e10) {
        kotlin.jvm.internal.r.g(e10, "e");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent e10) {
        kotlin.jvm.internal.r.g(e10, "e");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent e22, float f10, float f11) {
        kotlin.jvm.internal.r.g(e22, "e2");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent e10) {
        kotlin.jvm.internal.r.g(e10, "e");
        if (!getRenderingConfig().getSupportedGestures().contains(5)) {
            InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
            if (interfaceC0879f5 != null) {
                String TAG = P0;
                kotlin.jvm.internal.r.f(TAG, "TAG");
                ((C0894g5) interfaceC0879f5).c(TAG, "LongPress gesture is disabled from config");
                return;
            }
            return;
        }
        InterfaceC0879f5 interfaceC0879f52 = this.f22137i;
        if (interfaceC0879f52 != null) {
            String TAG2 = P0;
            kotlin.jvm.internal.r.f(TAG2, "TAG");
            ((C0894g5) interfaceC0879f52).a(TAG2, "onLongPress detected \n " + e10);
        }
        JSONArray jSONArray = new JSONArray();
        try {
            jSONArray.put(AbstractC1152y2.c(e10.getX()));
            jSONArray.put(AbstractC1152y2.c(e10.getY()));
        } catch (JSONException e11) {
            InterfaceC0879f5 interfaceC0879f53 = this.f22137i;
            if (interfaceC0879f53 != null) {
                String TAG3 = P0;
                kotlin.jvm.internal.r.f(TAG3, "TAG");
                ((C0894g5) interfaceC0879f53).a(TAG3, "Exception in onLongPress", e11);
            }
        }
        JSONArray jSONArray2 = new JSONArray();
        jSONArray2.put(jSONArray);
        b("window.imraidview.onGestureDetected('5', '" + jSONArray2 + "');");
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent e22, float f10, float f11) {
        kotlin.jvm.internal.r.g(e22, "e2");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent e10) {
        kotlin.jvm.internal.r.g(e10, "e");
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent e10) {
        kotlin.jvm.internal.r.g(e10, "e");
        if (!getRenderingConfig().getSupportedGestures().contains(0)) {
            InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
            if (interfaceC0879f5 != null) {
                String TAG = P0;
                kotlin.jvm.internal.r.f(TAG, "TAG");
                ((C0894g5) interfaceC0879f5).c(TAG, "Click gesture is disabled from config");
            }
            return false;
        }
        InterfaceC0879f5 interfaceC0879f52 = this.f22137i;
        if (interfaceC0879f52 != null) {
            String TAG2 = P0;
            kotlin.jvm.internal.r.f(TAG2, "TAG");
            ((C0894g5) interfaceC0879f52).a(TAG2, "onSingleTapConfirmed detected \n " + e10);
        }
        JSONArray jSONArray = new JSONArray();
        try {
            jSONArray.put(AbstractC1152y2.c(e10.getX()));
            jSONArray.put(AbstractC1152y2.c(e10.getY()));
        } catch (JSONException e11) {
            InterfaceC0879f5 interfaceC0879f53 = this.f22137i;
            if (interfaceC0879f53 != null) {
                String TAG3 = P0;
                kotlin.jvm.internal.r.f(TAG3, "TAG");
                ((C0894g5) interfaceC0879f53).a(TAG3, "Exception in onSingleTapConfirmed", e11);
            }
        }
        JSONArray jSONArray2 = new JSONArray();
        jSONArray2.put(jSONArray);
        b("window.imraidview.onGestureDetected('0', '" + jSONArray2 + "');");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent e10) {
        kotlin.jvm.internal.r.g(e10, "e");
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String TAG = P0;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).a(TAG, "onSingleTapUp detected \n " + e10);
        }
        setViewTouchTimestamp(SystemClock.elapsedRealtime());
        return false;
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String str = P0;
            ((C0894g5) interfaceC0879f5).c(str, Wa.a(this, str, "TAG", "onSizeChanged "));
        }
        super.onSizeChanged(i10, i11, i12, i13);
        InterfaceC0879f5 interfaceC0879f52 = this.f22137i;
        if (interfaceC0879f52 != null) {
            String TAG = P0;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f52).a(TAG, "onSizeChanged (" + i10 + ", " + i11 + ')');
        }
        if (i10 != 0 && i11 != 0) {
            int b10 = AbstractC1152y2.b(i10 / N3.b());
            int b11 = AbstractC1152y2.b(i11 / N3.b());
            InterfaceC0879f5 interfaceC0879f53 = this.f22137i;
            if (interfaceC0879f53 != null) {
                String TAG2 = P0;
                kotlin.jvm.internal.r.f(TAG2, "TAG");
                ((C0894g5) interfaceC0879f53).a(TAG2, "fireSizeChanged " + this + " w-" + b10 + " h-" + b11);
            }
            b("window.mraidview.broadcastEvent('sizeChange'," + b10 + ',' + b11 + ");");
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        kotlin.jvm.internal.r.g(event, "event");
        if (!Float.isNaN(event.getX()) && !Float.isNaN(event.getY())) {
            InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
            if (interfaceC0879f5 != null) {
                String str = P0;
                ((C0894g5) interfaceC0879f5).a(str, Wa.a(this, str, "TAG", "onTouchEvent "));
            }
            if (this.f22123b == 1) {
                this.f22142k0.a(event);
            }
            this.f22144l0.onTouchEvent(event);
            setViewTouchTimestamp(SystemClock.elapsedRealtime());
            return super.onTouchEvent(event);
        }
        if (!this.f22162u0) {
            InterfaceC0879f5 interfaceC0879f52 = this.f22137i;
            if (interfaceC0879f52 != null) {
                String TAG = P0;
                kotlin.jvm.internal.r.f(TAG, "TAG");
                ((C0894g5) interfaceC0879f52).b(TAG, "onTouchEvent Invalid Coordinates " + event);
            }
            this.f22162u0 = true;
        }
        return super.onTouchEvent(event);
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onWindowFocusChanged(boolean z10) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String TAG = P0;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).a(TAG, "onWindowFocusChanged " + this + " - " + z10);
        }
        super.onWindowFocusChanged(z10);
        if (z10) {
            if (isShown()) {
                C1168z4 c1168z4 = C4.f21346k;
                if (c1168z4.a(this, this, this.f22140j0, null) && c1168z4.a(this, this, this.f22140j0)) {
                    z10 = true;
                }
            }
            z10 = false;
        }
        Activity fullScreenActivity = getFullScreenActivity();
        if (fullScreenActivity == null || !fullScreenActivity.isInMultiWindowMode()) {
            c(z10);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0049, code lost:
        if (r2.a(r4, r4, r5) != false) goto L14;
     */
    @Override // android.webkit.WebView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onWindowVisibilityChanged(int r5) {
        /*
            r4 = this;
            com.inmobi.media.f5 r0 = r4.f22137i
            if (r0 == 0) goto L26
            java.lang.String r1 = com.inmobi.media.Ya.P0
            java.lang.String r2 = "TAG"
            kotlin.jvm.internal.r.f(r1, r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "onWindowVisibilityChanged "
            r2.<init>(r3)
            r2.append(r4)
            r3 = 32
            r2.append(r3)
            r2.append(r5)
            java.lang.String r2 = r2.toString()
            com.inmobi.media.g5 r0 = (com.inmobi.media.C0894g5) r0
            r0.c(r1, r2)
        L26:
            super.onWindowVisibilityChanged(r5)
            r0 = 1
            r1 = 0
            if (r5 != 0) goto L2f
            r5 = r0
            goto L30
        L2f:
            r5 = r1
        L30:
            if (r5 == 0) goto L4e
            int r5 = r4.getVisibilityTrackingMinPercentage()
            boolean r2 = r4.isShown()
            if (r2 == 0) goto L4c
            com.inmobi.media.z4 r2 = com.inmobi.media.C4.f21346k
            r3 = 0
            boolean r3 = r2.a(r4, r4, r5, r3)
            if (r3 == 0) goto L4c
            boolean r5 = r2.a(r4, r4, r5)
            if (r5 == 0) goto L4c
            goto L4f
        L4c:
            r0 = r1
            goto L4f
        L4e:
            r0 = r5
        L4f:
            r4.c(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Ya.onWindowVisibilityChanged(int):void");
    }

    public final void p() {
        int i10;
        int i11;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        ViewGroup viewGroup4;
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String str = P0;
            ((C0894g5) interfaceC0879f5).c(str, Wa.a(this, str, "TAG", "setDefaultPosition "));
        }
        int[] iArr = new int[2];
        this.f22159t = new JSONObject();
        ViewGroup viewGroup5 = null;
        if (this.f22143l == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewGroup) {
                viewGroup4 = (ViewGroup) parent;
            } else {
                viewGroup4 = null;
            }
            this.f22143l = new WeakReference(viewGroup4);
        }
        WeakReference weakReference = this.f22143l;
        if (weakReference != null) {
            viewGroup5 = (ViewGroup) weakReference.get();
        }
        try {
            if (viewGroup5 != null) {
                WeakReference weakReference2 = this.f22143l;
                if (weakReference2 != null && (viewGroup3 = (ViewGroup) weakReference2.get()) != null) {
                    viewGroup3.getLocationOnScreen(iArr);
                }
                JSONObject jSONObject = this.f22159t;
                if (jSONObject != null) {
                    jSONObject.put("x", AbstractC1152y2.b(iArr[0] / N3.b()));
                }
                JSONObject jSONObject2 = this.f22159t;
                if (jSONObject2 != null) {
                    jSONObject2.put("y", AbstractC1152y2.b(iArr[1] / N3.b()));
                }
                WeakReference weakReference3 = this.f22143l;
                if (weakReference3 != null && (viewGroup2 = (ViewGroup) weakReference3.get()) != null) {
                    i10 = viewGroup2.getWidth();
                } else {
                    i10 = 0;
                }
                int b10 = AbstractC1152y2.b(i10 / N3.b());
                WeakReference weakReference4 = this.f22143l;
                if (weakReference4 != null && (viewGroup = (ViewGroup) weakReference4.get()) != null) {
                    i11 = viewGroup.getHeight();
                } else {
                    i11 = 0;
                }
                int b11 = AbstractC1152y2.b(i11 / N3.b());
                JSONObject jSONObject3 = this.f22159t;
                if (jSONObject3 != null) {
                    jSONObject3.put("width", b10);
                }
                JSONObject jSONObject4 = this.f22159t;
                if (jSONObject4 != null) {
                    jSONObject4.put("height", b11);
                }
            } else {
                JSONObject jSONObject5 = this.f22159t;
                if (jSONObject5 != null) {
                    jSONObject5.put("x", 0);
                }
                JSONObject jSONObject6 = this.f22159t;
                if (jSONObject6 != null) {
                    jSONObject6.put("y", 0);
                }
                JSONObject jSONObject7 = this.f22159t;
                if (jSONObject7 != null) {
                    jSONObject7.put("width", 0);
                }
                JSONObject jSONObject8 = this.f22159t;
                if (jSONObject8 != null) {
                    jSONObject8.put("height", 0);
                }
            }
        } catch (JSONException unused) {
        }
        synchronized (this.E) {
            this.f22163v = false;
            this.E.notifyAll();
            xj.e0 e0Var = xj.e0.f54843a;
        }
    }

    public final void q() {
        int webImpressionMinPercentageViewed;
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String str = P0;
            ((C0894g5) interfaceC0879f5).a(str, Wa.a(this, str, "TAG", "setFallbackImpressionMinPercentageViewed "));
        }
        AdConfig adConfig = null;
        if (kotlin.jvm.internal.r.b("video", this.f22154q0)) {
            AdConfig adConfig2 = this.f22153q;
            if (adConfig2 == null) {
                kotlin.jvm.internal.r.x("mAdConfig");
            } else {
                adConfig = adConfig2;
            }
            webImpressionMinPercentageViewed = adConfig.getViewability().getVideoImpressionMinPercentageViewed();
        } else if (kotlin.jvm.internal.r.b("audio", this.f22154q0)) {
            if (kotlin.jvm.internal.r.b("audio", getAdType())) {
                AdConfig adConfig3 = this.f22153q;
                if (adConfig3 == null) {
                    kotlin.jvm.internal.r.x("mAdConfig");
                } else {
                    adConfig = adConfig3;
                }
                webImpressionMinPercentageViewed = adConfig.getViewability().getAudioImpressionMinPercentageViewed();
            } else {
                AdConfig adConfig4 = this.f22153q;
                if (adConfig4 == null) {
                    kotlin.jvm.internal.r.x("mAdConfig");
                } else {
                    adConfig = adConfig4;
                }
                webImpressionMinPercentageViewed = adConfig.getViewability().getWebImpressionMinPercentageViewed();
            }
        } else {
            AdConfig adConfig5 = this.f22153q;
            if (adConfig5 == null) {
                kotlin.jvm.internal.r.x("mAdConfig");
            } else {
                adConfig = adConfig5;
            }
            webImpressionMinPercentageViewed = adConfig.getViewability().getWebImpressionMinPercentageViewed();
        }
        this.f22140j0 = webImpressionMinPercentageViewed;
    }

    public final void r() {
        int webImpressionMinTimeViewed;
        AdConfig adConfig = null;
        if (kotlin.jvm.internal.r.b("video", this.f22154q0)) {
            AdConfig adConfig2 = this.f22153q;
            if (adConfig2 == null) {
                kotlin.jvm.internal.r.x("mAdConfig");
            } else {
                adConfig = adConfig2;
            }
            webImpressionMinTimeViewed = adConfig.getViewability().getVideoImpressionMinTimeViewed();
        } else if (kotlin.jvm.internal.r.b("audio", this.f22154q0)) {
            if (kotlin.jvm.internal.r.b("audio", getAdType())) {
                AdConfig adConfig3 = this.f22153q;
                if (adConfig3 == null) {
                    kotlin.jvm.internal.r.x("mAdConfig");
                } else {
                    adConfig = adConfig3;
                }
                webImpressionMinTimeViewed = adConfig.getViewability().getAudioImpressionMinTimeViewed();
            } else {
                AdConfig adConfig4 = this.f22153q;
                if (adConfig4 == null) {
                    kotlin.jvm.internal.r.x("mAdConfig");
                } else {
                    adConfig = adConfig4;
                }
                webImpressionMinTimeViewed = adConfig.getViewability().getWebImpressionMinTimeViewed();
            }
        } else {
            AdConfig adConfig5 = this.f22153q;
            if (adConfig5 == null) {
                kotlin.jvm.internal.r.x("mAdConfig");
            } else {
                adConfig = adConfig5;
            }
            webImpressionMinTimeViewed = adConfig.getViewability().getWebImpressionMinTimeViewed();
        }
        this.f22138i0 = webImpressionMinTimeViewed;
    }

    public final void s() {
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String str = P0;
            ((C0894g5) interfaceC0879f5).a(str, Wa.a(this, str, "TAG", "setFallbackImpressionParams "));
        }
        r();
        q();
        t();
    }

    public final void setAdPodHandler(Z z10) {
        this.V = z10;
    }

    public final void setAdSize(String adSize) {
        kotlin.jvm.internal.r.g(adSize, "adSize");
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String str = P0;
            ((C0894g5) interfaceC0879f5).a(str, Wa.a(this, str, "TAG", "setAdSize "));
        }
        O3 o32 = N3.f21744a;
        this.f22124b0 = (int) (N3.b() * Integer.parseInt(((String[]) new kotlin.text.h("x").d(adSize, 0).toArray(new String[0]))[0]));
        this.f22130e0 = ((int) (N3.b() * Integer.parseInt(((String[]) new kotlin.text.h("x").d(adSize, 0).toArray(new String[0]))[1]))) * this.f22124b0;
    }

    public void setAdType(String str) {
        this.P = str;
    }

    public final void setAllowAutoRedirection(boolean z10) {
        this.U = z10;
    }

    public final void setAndUpdateViewState(String state) {
        kotlin.jvm.internal.r.g(state, "state");
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String str = P0;
            ((C0894g5) interfaceC0879f5).c(str, Wa.a(this, str, "TAG", "setAndUpdateViewState "));
        }
        this.f22149o = state;
        InterfaceC0879f5 interfaceC0879f52 = this.f22137i;
        if (interfaceC0879f52 != null) {
            String str2 = P0;
            StringBuilder a10 = AbstractC0940j6.a(str2, "TAG", "set state:");
            a10.append(this.f22149o);
            ((C0894g5) interfaceC0879f52).a(str2, a10.toString());
        }
        Locale ENGLISH = Locale.ENGLISH;
        kotlin.jvm.internal.r.f(ENGLISH, "ENGLISH");
        String lowerCase = state.toLowerCase(ENGLISH);
        kotlin.jvm.internal.r.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        InterfaceC0879f5 interfaceC0879f53 = this.f22137i;
        if (interfaceC0879f53 != null) {
            String TAG = P0;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f53).a(TAG, "fireStateChange " + this + ' ' + lowerCase);
        }
        b("window.mraidview.broadcastEvent('stateChange','" + lowerCase + "');");
    }

    public final void setBeaconUrl(String str) {
        this.f22166w0 = str;
    }

    public final void setBlobProvider(Z1 z12) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String str = P0;
            ((C0894g5) interfaceC0879f5).c(str, Wa.a(this, str, "TAG", "setBlobProvider "));
        }
        this.R = z12;
    }

    public final void setCloseAssetArea(Nd value) {
        kotlin.jvm.internal.r.g(value, "value");
        if (!this.H0) {
            Context context = getContext();
            kotlin.jvm.internal.r.f(context, "getContext(...)");
            if (!AbstractC1152y2.a(context)) {
                return;
            }
        }
        this.M0 = new Nd(0, value.f21774b, value.f21775c, 0);
    }

    public final void setCloseEndCardTracker(String url) {
        C8 c82;
        InterfaceC0962kd d10;
        C0812ad c0812ad;
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String str = P0;
            ((C0894g5) interfaceC0879f5).a(str, Wa.a(this, str, "TAG", "setCloseEndCardTracker "));
        }
        InterfaceC1135x referenceContainer = getReferenceContainer();
        if ((referenceContainer instanceof A8) && url != null) {
            A8 a82 = (A8) referenceContainer;
            a82.getClass();
            kotlin.jvm.internal.r.g(url, "url");
            InterfaceC0879f5 interfaceC0879f52 = a82.W;
            if (interfaceC0879f52 != null) {
                String str2 = a82.X;
                ((C0894g5) interfaceC0879f52).c(str2, AbstractC0955k6.a(str2, "TAG", "Setting close end tracker with URL : ", url));
            }
            View videoContainerView = a82.getVideoContainerView();
            if (videoContainerView instanceof M8) {
                Object tag = ((M8) videoContainerView).getVideoView().getTag();
                if (tag instanceof C8) {
                    c82 = (C8) tag;
                } else {
                    c82 = null;
                }
                if (c82 != null && (d10 = c82.d()) != null && (c0812ad = ((C0947jd) d10).f22627j) != null) {
                    C1102u8 tracker = new C1102u8(url, 0, "closeEndCard", null);
                    kotlin.jvm.internal.r.g(tracker, "tracker");
                    c0812ad.f22248f.add(tracker);
                }
            }
        }
    }

    public final void setConfiguredArea(long j10) {
        this.f22130e0 = getWidth() * getHeight();
    }

    public final void setContentURL(String str) {
        this.f22126c0 = str;
    }

    public void setCreativeId(String str) {
        this.M = str;
    }

    public final void setDisableBackButton(boolean z10) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String str = P0;
            ((C0894g5) interfaceC0879f5).a(str, Wa.a(this, str, "TAG", "setDisableBackButton "));
        }
        this.B = z10;
    }

    public final void setEmbeddedBrowserJSCallbacks(S3 s32) {
        this.f22152p0 = s32;
    }

    public void setExitAnimation(int i10) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String str = P0;
            ((C0894g5) interfaceC0879f5).c(str, Wa.a(this, str, "TAG", "setExitAnimation "));
        }
        this.K = i10;
    }

    public void setFriendlyViews(Map<View, ? extends FriendlyObstructionPurpose> map) {
        this.Q = map;
    }

    @Override // com.inmobi.media.InterfaceC1135x
    public void setFullScreenActivityContext(Activity activity) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String str = P0;
            ((C0894g5) interfaceC0879f5).a(str, Wa.a(this, str, "TAG", "setFullScreenActivityContext "));
        }
        this.f22141k = new WeakReference(activity);
        x();
        if (!this.f22129e && activity != null) {
            Pd pd2 = this.f22170y0;
            if (pd2 != null) {
                pd2.a();
            }
            this.f22170y0 = new Pd(activity, this.C0, this.f22137i);
        }
    }

    public final void setImmersiveMode(boolean z10) {
        this.H0 = z10;
    }

    public void setImpressionId(String str) {
        this.f22127d = str;
    }

    public final void setLandingPageTelemetryControlInfoOnWebViewClient(C1086t6 c1086t6) {
        U3 u32 = this.f22150o0;
        if (u32 != null) {
            u32.f21992i = c1086t6;
            u32.f21993j = new C1045q6(c1086t6, u32);
        }
    }

    public final void setLandingScheme(String str) {
        kotlin.jvm.internal.r.g(str, "<set-?>");
        this.f22131f = str;
    }

    public final void setMarkupTypeAdUnit(String str) {
        kotlin.jvm.internal.r.g(str, "<set-?>");
        this.D0 = str;
    }

    public final void setOrientationProperties(K9 orientationProperties) {
        kotlin.jvm.internal.r.g(orientationProperties, "orientationProperties");
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String str = P0;
            ((C0894g5) interfaceC0879f5).a(str, Wa.a(this, str, "TAG", "setOrientationProperties "));
        }
        this.f22156r0 = orientationProperties;
        x();
    }

    public final void setPlacementId(long j10) {
        this.L = j10;
    }

    public final void setPreloadView(boolean z10) {
        this.T = z10;
    }

    public void setReferenceContainer(InterfaceC1135x interfaceC1135x) {
        this.S = interfaceC1135x;
    }

    public final void setRenderViewEventListener(AbstractC0810ab abstractC0810ab) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String str = P0;
            ((C0894g5) interfaceC0879f5).c(str, Wa.a(this, str, "TAG", "setRenderViewEventListener "));
        }
        this.f22145m = abstractC0810ab;
    }

    public final void setScrollable(boolean z10) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String str = P0;
            ((C0894g5) interfaceC0879f5).c(str, Wa.a(this, str, "TAG", "setScrollable "));
        }
        setScrollContainer(z10);
        setVerticalScrollBarEnabled(z10);
        setHorizontalScrollBarEnabled(z10);
    }

    public final void setShouldFireLandingPageBeacons(boolean z10) {
        this.f22168x0 = z10;
    }

    public void setTelemetryManagerMap(Map<String, S0> map) {
        this.A0 = map;
    }

    public final void setUnloaded(boolean z10) {
        this.f22172z0 = z10;
    }

    public final void setUseCustomClose(boolean z10) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String TAG = P0;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).a(TAG, "setUseCustomClose " + this + ' ' + z10);
        }
        this.f22167x = z10;
    }

    public void setViewTouchTimestamp(long j10) {
        this.f22133g = j10;
    }

    public final void setWatermark(final WatermarkData watermarkData) {
        kotlin.jvm.internal.r.g(watermarkData, "watermarkData");
        if (getAdConfig().getWatermarkEnabled()) {
            final byte[] decode = Base64.decode(watermarkData.getWatermarkBase64EncodedString(), 0);
            kotlin.jvm.internal.r.f(decode, "decode(...)");
            getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: af.n4
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    Ya.a(Ya.this, decode, watermarkData);
                }
            });
            return;
        }
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String TAG = P0;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).c(TAG, "Watermark disabled from config. ignoring...");
        }
    }

    @Override // android.webkit.WebView
    public final void stopLoading() {
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String str = P0;
            ((C0894g5) interfaceC0879f5).a(str, Wa.a(this, str, "TAG", "stopLoading "));
        }
        if (!this.D.get()) {
            super.stopLoading();
        }
    }

    public final void t() {
        byte interstitialImpressionType;
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String str = P0;
            ((C0894g5) interfaceC0879f5).a(str, Wa.a(this, str, "TAG", "setFallbackImpressionType "));
        }
        String adType = getAdType();
        AdConfig adConfig = null;
        if (kotlin.jvm.internal.r.b(adType, "banner")) {
            AdConfig adConfig2 = this.f22153q;
            if (adConfig2 == null) {
                kotlin.jvm.internal.r.x("mAdConfig");
            } else {
                adConfig = adConfig2;
            }
            interstitialImpressionType = adConfig.getViewability().getBannerImpressionType();
        } else if (kotlin.jvm.internal.r.b(adType, "audio")) {
            AdConfig adConfig3 = this.f22153q;
            if (adConfig3 == null) {
                kotlin.jvm.internal.r.x("mAdConfig");
            } else {
                adConfig = adConfig3;
            }
            interstitialImpressionType = adConfig.getViewability().getAudioImpressionType();
        } else {
            AdConfig adConfig4 = this.f22153q;
            if (adConfig4 == null) {
                kotlin.jvm.internal.r.x("mAdConfig");
            } else {
                adConfig = adConfig4;
            }
            interstitialImpressionType = adConfig.getViewability().getInterstitialImpressionType();
        }
        this.f22139j = interstitialImpressionType;
    }

    public final void u() {
        InterfaceC0879f5 interfaceC0879f5;
        InterfaceC0879f5 interfaceC0879f52 = this.f22137i;
        if (interfaceC0879f52 != null) {
            String str = P0;
            ((C0894g5) interfaceC0879f52).a(str, Wa.a(this, str, "TAG", "stopTrackingExposure "));
        }
        I i10 = this.f22164v0;
        if (i10 != null) {
            if (i10.f21556i.compareAndSet(true, false)) {
                Throwable e10 = xj.p.e(AbstractC1166z2.a(new G(i10)));
                if (e10 != null && (interfaceC0879f5 = i10.f21551d) != null) {
                    ((C0894g5) interfaceC0879f5).b("AdExposureTracker", "Error stopping exposure tracking - " + e10.getMessage());
                    return;
                }
                return;
            }
            InterfaceC0879f5 interfaceC0879f53 = i10.f21551d;
            if (interfaceC0879f53 != null) {
                ((C0894g5) interfaceC0879f53).c("AdExposureTracker", "Exposure tracking is already stopped");
            }
        }
    }

    public final void v() {
        new C1138x2(this, !this.f22167x, !this.A, this.f22137i).a(this.M0);
    }

    public final void w() {
        getListener().d(this);
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String TAG = P0;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).a(TAG, "ad dismissed");
        }
        InterfaceC0879f5 interfaceC0879f52 = this.f22137i;
        if (interfaceC0879f52 != null) {
            ((C0894g5) interfaceC0879f52).a();
        }
        C0994n0 c0994n0 = this.f22158s0;
        if (c0994n0 == null) {
            kotlin.jvm.internal.r.x("adQualityManager");
            c0994n0 = null;
        }
        if (c0994n0.f22746d.get()) {
            c0994n0.a("session end is already triggered");
        } else if (!c0994n0.f22743a.getEnabled()) {
            c0994n0.a("config kill switch - false. ad quality will skip");
        } else if (c0994n0.f22749g == null) {
            c0994n0.a("setup not done. ignore trigger");
        } else {
            c0994n0.f22746d.set(true);
            c0994n0.a(false);
        }
    }

    public final void x() {
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String str = P0;
            ((C0894g5) interfaceC0879f5).a(str, Wa.a(this, str, "TAG", "updateActivitiesOrientationProperties "));
        }
        Activity activity = (Activity) this.f22141k.get();
        if (activity != null && (activity instanceof InMobiAdActivity)) {
            K9 orientationProperties = this.f22156r0;
            kotlin.jvm.internal.r.g(orientationProperties, "orientationProperties");
            R4 r42 = ((InMobiAdActivity) activity).f21273a;
            if (r42 == null) {
                kotlin.jvm.internal.r.x("orientationHandler");
                r42 = null;
            }
            r42.a(orientationProperties);
        }
    }

    public final void y() {
        ((ScheduledThreadPoolExecutor) AbstractC0983m4.f22706b.getValue()).execute(new Runnable() { // from class: af.l4
            @Override // java.lang.Runnable
            public final void run() {
                Ya.c(Ya.this);
            }
        });
    }

    @Override // com.inmobi.media.InterfaceC1135x
    public final void e() {
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String str = P0;
            ((C0894g5) interfaceC0879f5).c(str, Wa.a(this, str, "TAG", "disableHardwareAcceleration called. "));
        }
        try {
            setLayerType(1, null);
        } catch (Exception e10) {
            C1127w5 c1127w5 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
        }
    }

    public final void d(boolean z10) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String TAG = P0;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).a(TAG, "processDisableCloseRegionRequest " + this + ' ' + z10);
        }
        this.A = z10;
        v();
    }

    public final void a(String url, String templateInfoStr, boolean z10) {
        Activity activity;
        kotlin.jvm.internal.r.g(url, "url");
        kotlin.jvm.internal.r.g(templateInfoStr, "templateInfoStr");
        try {
            JSONObject jSONObject = new JSONObject(templateInfoStr);
            InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
            if (interfaceC0879f5 != null) {
                String TAG = P0;
                kotlin.jvm.internal.r.f(TAG, "TAG");
                ((C0894g5) interfaceC0879f5).a(TAG, "report - " + getAdType() + " type - sdk - " + Build.VERSION.SDK_INT);
            }
            if (kotlin.jvm.internal.r.b(getAdType(), "int") && Build.VERSION.SDK_INT >= 29 && (activity = (Activity) this.f22141k.get()) != null) {
                ScheduledExecutorService scheduledExecutorService = C0859e0.f22420a;
                C0859e0.a(activity, this, url, z10, jSONObject, this.B0);
                return;
            }
            ScheduledExecutorService scheduledExecutorService2 = C0859e0.f22420a;
            C0859e0.a(this, this, url, z10, jSONObject, this.B0);
        } catch (Exception e10) {
            InterfaceC0879f5 interfaceC0879f52 = this.f22137i;
            if (interfaceC0879f52 != null) {
                String TAG2 = P0;
                kotlin.jvm.internal.r.f(TAG2, "TAG");
                ((C0894g5) interfaceC0879f52).a(TAG2, "issue wile reporting ad", e10);
            }
        }
    }

    @Override // com.inmobi.media.Aa
    public final boolean d() {
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String TAG = P0;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).a(TAG, "canRedirectExternally Called");
        }
        return !getRenderingConfig().getAutoRedirectionEnforcement() || (getViewTouchTimestamp() != -1 && SystemClock.elapsedRealtime() - getViewTouchTimestamp() < getRenderingConfig().getUserTouchResetTime());
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean e(java.lang.String r6) {
        /*
            r5 = this;
            com.inmobi.media.f5 r0 = r5.f22137i
            java.lang.String r1 = "TAG"
            if (r0 == 0) goto L27
            java.lang.String r2 = com.inmobi.media.Ya.P0
            kotlin.jvm.internal.r.f(r2, r1)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "supports "
            r3.<init>(r4)
            r3.append(r5)
            r4 = 32
            r3.append(r4)
            r3.append(r6)
            java.lang.String r3 = r3.toString()
            com.inmobi.media.g5 r0 = (com.inmobi.media.C0894g5) r0
            r0.c(r2, r3)
        L27:
            r0 = 0
            if (r6 == 0) goto Lda
            int r2 = r6.hashCode()
            r3 = 1
            switch(r2) {
                case -1886160473: goto Ld0;
                case -1647691422: goto La1;
                case -168584769: goto L5d;
                case 1137617595: goto L4f;
                case 1509574865: goto L45;
                case 1642189884: goto L3b;
                case 1772979069: goto L34;
                default: goto L32;
            }
        L32:
            goto Lda
        L34:
            java.lang.String r1 = "redirectFraudDetection"
            r6.equals(r1)
            goto Lda
        L3b:
            java.lang.String r1 = "saveContent"
            boolean r6 = r6.equals(r1)
            if (r6 != 0) goto Ld9
            goto Lda
        L45:
            java.lang.String r2 = "html5video"
            boolean r6 = r6.equals(r2)
            if (r6 != 0) goto Laa
            goto Lda
        L4f:
            java.lang.String r1 = "immersive"
            boolean r6 = r6.equals(r1)
            if (r6 != 0) goto L59
            goto Lda
        L59:
            boolean r0 = r5.H0
            goto Lda
        L5d:
            java.lang.String r2 = "edge-to-edge"
            boolean r6 = r6.equals(r2)
            if (r6 != 0) goto L67
            goto Lda
        L67:
            byte r6 = r5.getPlacementType()
            if (r6 == r3) goto L7e
            com.inmobi.media.f5 r6 = r5.f22137i
            if (r6 == 0) goto L7d
            java.lang.String r2 = com.inmobi.media.Ya.P0
            kotlin.jvm.internal.r.f(r2, r1)
            com.inmobi.media.g5 r6 = (com.inmobi.media.C0894g5) r6
            java.lang.String r1 = "EDGE_TO_EDGE is only supported for fullscreen ads. supports(edge-to-edge) = false"
            r6.b(r2, r1)
        L7d:
            return r0
        L7e:
            boolean r6 = r5.H0
            if (r6 == 0) goto L93
            com.inmobi.media.f5 r6 = r5.f22137i
            if (r6 == 0) goto L92
            java.lang.String r2 = com.inmobi.media.Ya.P0
            kotlin.jvm.internal.r.f(r2, r1)
            com.inmobi.media.g5 r6 = (com.inmobi.media.C0894g5) r6
            java.lang.String r1 = "Ad is in Immersive mode. supports(edge-to-edge) = false"
            r6.b(r2, r1)
        L92:
            return r0
        L93:
            android.content.Context r6 = r5.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.r.f(r6, r0)
            boolean r0 = com.inmobi.media.AbstractC1152y2.a(r6)
            goto Lda
        La1:
            java.lang.String r2 = "inlineVideo"
            boolean r6 = r6.equals(r2)
            if (r6 != 0) goto Laa
            goto Lda
        Laa:
            boolean r6 = r5.f22155r
            if (r6 == 0) goto Lb3
            boolean r6 = r5.H
            if (r6 == 0) goto Lb3
            r0 = r3
        Lb3:
            com.inmobi.media.f5 r6 = r5.f22137i
            if (r6 == 0) goto Lda
            java.lang.String r2 = com.inmobi.media.Ya.P0
            kotlin.jvm.internal.r.f(r2, r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "HTML5 video supported:"
            r1.<init>(r3)
            r1.append(r0)
            java.lang.String r1 = r1.toString()
            com.inmobi.media.g5 r6 = (com.inmobi.media.C0894g5) r6
            r6.c(r2, r1)
            goto Lda
        Ld0:
            java.lang.String r1 = "playVideo"
            boolean r6 = r6.equals(r1)
            if (r6 != 0) goto Ld9
            goto Lda
        Ld9:
            r0 = r3
        Lda:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Ya.e(java.lang.String):boolean");
    }

    public static final void a(Ya this$0) {
        InterfaceC0879f5 interfaceC0879f5;
        kotlin.jvm.internal.r.g(this$0, "this$0");
        if (this$0.isAttachedToWindow() || (interfaceC0879f5 = this$0.f22137i) == null) {
            return;
        }
        ((C0894g5) interfaceC0879f5).a();
    }

    public static /* synthetic */ void getAdType$annotations() {
    }

    public static /* synthetic */ void getCloseAssetArea$annotations() {
    }

    public static /* synthetic */ void getImpressionType$annotations() {
    }

    public static /* synthetic */ void getMarkupType$annotations() {
    }

    public static /* synthetic */ void getMarkupTypeAdUnit$annotations() {
    }

    public static /* synthetic */ void getPlacementType$annotations() {
    }

    public static /* synthetic */ void getViewState$annotations() {
    }

    public static /* synthetic */ void getWindowInsetListener$annotations() {
    }

    public final void a(AbstractC0810ab abstractC0810ab, AdConfig adConfig) {
        AdConfig adConfig2;
        int otherNetworkLoadsLimit;
        AdConfig adConfig3;
        AdConfig adConfig4;
        U3 u32;
        kotlin.jvm.internal.r.g(adConfig, "adConfig");
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String str = P0;
            ((C0894g5) interfaceC0879f5).c(str, Wa.a(this, str, "TAG", "initialize "));
        }
        if (kotlin.jvm.internal.r.b(this.D0, "htmlUrl")) {
            getSettings().setMixedContentMode(2);
        }
        this.f22153q = adConfig;
        InterfaceC0879f5 interfaceC0879f52 = this.f22137i;
        if (interfaceC0879f52 != null) {
            String str2 = P0;
            ((C0894g5) interfaceC0879f52).a(str2, Wa.a(this, str2, "TAG", "setImpressionParams "));
        }
        if (this.f22125c == null) {
            s();
        } else {
            try {
                s();
                for (Hc hc2 : this.f22125c) {
                    if (hc2.f21543a == 2) {
                        if (hc2.f21544b.containsKey("type")) {
                            Object obj = hc2.f21544b.get("type");
                            kotlin.jvm.internal.r.e(obj, "null cannot be cast to non-null type kotlin.Int");
                            this.f22139j = (byte) ((Integer) obj).intValue();
                        } else {
                            t();
                        }
                        if (hc2.f21544b.containsKey("time")) {
                            Object obj2 = hc2.f21544b.get("time");
                            kotlin.jvm.internal.r.e(obj2, "null cannot be cast to non-null type kotlin.Int");
                            this.f22138i0 = ((Integer) obj2).intValue();
                        } else {
                            r();
                        }
                        if (hc2.f21544b.containsKey("view")) {
                            Object obj3 = hc2.f21544b.get("view");
                            kotlin.jvm.internal.r.e(obj3, "null cannot be cast to non-null type kotlin.Int");
                            this.f22140j0 = ((Integer) obj3).intValue();
                        } else {
                            q();
                        }
                        if (this.f22139j == 2) {
                            if (hc2.f21544b.containsKey("pixel")) {
                                Object obj4 = hc2.f21544b.get("pixel");
                                kotlin.jvm.internal.r.e(obj4, "null cannot be cast to non-null type kotlin.Int");
                                this.f22132f0 = ((Integer) obj4).intValue();
                            } else {
                                t();
                            }
                            if (hc2.f21544b.containsKey("frame")) {
                                Object obj5 = hc2.f21544b.get("frame");
                                JSONArray jSONArray = obj5 instanceof JSONArray ? (JSONArray) obj5 : null;
                                if (jSONArray != null) {
                                    this.f22128d0 = new int[jSONArray.length()];
                                    int length = jSONArray.length();
                                    for (int i10 = 0; i10 < length; i10++) {
                                        int[] iArr = this.f22128d0;
                                        if (iArr != null) {
                                            Object obj6 = jSONArray.get(i10);
                                            kotlin.jvm.internal.r.e(obj6, "null cannot be cast to non-null type kotlin.Int");
                                            iArr[i10] = ((Integer) obj6).intValue();
                                        }
                                    }
                                }
                            } else {
                                t();
                            }
                        }
                    }
                }
            } catch (JSONException unused) {
                InterfaceC0879f5 interfaceC0879f53 = this.f22137i;
                if (interfaceC0879f53 != null) {
                    String TAG = P0;
                    kotlin.jvm.internal.r.f(TAG, "TAG");
                    ((C0894g5) interfaceC0879f53).b(TAG, "Exception in parsing the impressionType and pixel frame");
                }
                s();
            } catch (Exception unused2) {
                InterfaceC0879f5 interfaceC0879f54 = this.f22137i;
                if (interfaceC0879f54 != null) {
                    String TAG2 = P0;
                    kotlin.jvm.internal.r.f(TAG2, "TAG");
                    ((C0894g5) interfaceC0879f54).b(TAG2, "SDK encountered an unexpected error in parsing impression parameters");
                }
                s();
            }
        }
        this.f22145m = abstractC0810ab;
        ViewParent parent = getParent();
        this.f22143l = new WeakReference(parent instanceof ViewGroup ? (ViewGroup) parent : null);
        setBackgroundColor(getRenderingConfig().getWebviewBackgroundColor());
        new C0806a7(getMraidConfig().getUrl(), getMraidConfig().getMaxRetries(), getMraidConfig().getRetryInterval(), getMraidConfig().getExpiry(), this.f22137i).a();
        setImportantForAccessibility(2);
        setScrollable(false);
        int i11 = Build.VERSION.SDK_INT;
        getSettings().setMediaPlaybackRequiresUserGesture(false);
        getSettings().setJavaScriptEnabled(true);
        getSettings().setDomStorageEnabled(getAdConfig().getRendering().getEnableDomStorage());
        getSettings().setGeolocationEnabled(true);
        if (this.f22129e) {
            InterfaceC0879f5 interfaceC0879f55 = this.f22137i;
            if (interfaceC0879f55 != null) {
                String TAG3 = P0;
                kotlin.jvm.internal.r.f(TAG3, "TAG");
                ((C0894g5) interfaceC0879f55).c(TAG3, "view is in-app browser. Using EmbeddedBrowserViewClient.");
            }
            U3 u33 = new U3("IN_CUSTOM_BROWSER", Ma.f21717a, Na.f21768a, this.f22137i);
            this.f22150o0 = u33;
            u32 = u33;
        } else {
            InterfaceC0879f5 interfaceC0879f56 = this.f22137i;
            if (interfaceC0879f56 != null) {
                String TAG4 = P0;
                kotlin.jvm.internal.r.f(TAG4, "TAG");
                ((C0894g5) interfaceC0879f56).c(TAG4, "view is ad. Using RenderViewClient");
            }
            Za za2 = new Za(this.O, this.f22137i, new Oa(this));
            String adType = getAdType();
            if (kotlin.jvm.internal.r.b(adType, "banner")) {
                AdConfig adConfig5 = this.f22153q;
                if (adConfig5 == null) {
                    kotlin.jvm.internal.r.x("mAdConfig");
                    adConfig4 = null;
                } else {
                    adConfig4 = adConfig5;
                }
                otherNetworkLoadsLimit = adConfig4.getRendering().getBannerNetworkLoadsLimit();
            } else if (kotlin.jvm.internal.r.b(adType, "audio")) {
                AdConfig adConfig6 = this.f22153q;
                if (adConfig6 == null) {
                    kotlin.jvm.internal.r.x("mAdConfig");
                    adConfig3 = null;
                } else {
                    adConfig3 = adConfig6;
                }
                otherNetworkLoadsLimit = adConfig3.getRendering().getAudioNetworkLoadsLimit();
            } else {
                AdConfig adConfig7 = this.f22153q;
                if (adConfig7 == null) {
                    kotlin.jvm.internal.r.x("mAdConfig");
                    adConfig2 = null;
                } else {
                    adConfig2 = adConfig7;
                }
                otherNetworkLoadsLimit = adConfig2.getRendering().getOtherNetworkLoadsLimit();
            }
            za2.f22044b = otherNetworkLoadsLimit;
            u32 = za2;
        }
        setWebViewClient(u32);
        if (this.f22129e && getAdConfig().getEnableCookiesOnInAppBrowser()) {
            CookieManager cookieManager = CookieManager.getInstance();
            cookieManager.setAcceptCookie(true);
            cookieManager.setAcceptThirdPartyCookies(this, true);
        }
        setWebChromeClient(this.K0);
        if (!this.f22129e) {
            X5 x52 = new X5(this.f22123b, this);
            InterfaceC0879f5 logger = this.f22137i;
            if (logger != null) {
                kotlin.jvm.internal.r.g(logger, "logger");
                x52.f22072d = logger;
            }
            addJavascriptInterface(x52, "sdkController");
        }
        this.f22151p = new C0881f7(this, this.f22137i);
        this.f22158s0 = new C0994n0(adConfig.getAdQuality(), this.f22137i);
        if (i11 >= 29) {
            setWebViewRenderProcessClient((ScheduledThreadPoolExecutor) AbstractC0983m4.f22706b.getValue(), new C0855db(this.f22137i, this.O));
        }
    }

    @Override // com.inmobi.media.InterfaceC1135x
    public final boolean c() {
        return this.D.get();
    }

    public final void c(String str) {
        C0885fb c0885fb = this.O;
        if (c0885fb != null) {
            c0885fb.b();
        }
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String str2 = P0;
            ((C0894g5) interfaceC0879f5).a(str2, Wa.a(this, str2, "TAG", "loadDataInWebView "));
        }
        this.G = false;
        if (this.D.get()) {
            return;
        }
        kotlin.jvm.internal.r.d(str);
        loadDataWithBaseURL("", str, "text/html", "UTF-8", null);
    }

    public static final void c(Ya this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        synchronized (this$0.f22147n) {
            if (kotlin.jvm.internal.r.b("Loading", this$0.f22149o)) {
                InterfaceC0879f5 interfaceC0879f5 = this$0.f22137i;
                if (interfaceC0879f5 != null) {
                    String TAG = P0;
                    kotlin.jvm.internal.r.f(TAG, "TAG");
                    ((C0894g5) interfaceC0879f5).a(TAG, "updateWebViewLoaded " + this$0);
                }
                this$0.getListener().f(this$0);
                this$0.setAndUpdateViewState(AuthenticationConstants.Broker.ACCOUNT_DEFAULT_NAME);
                InterfaceC0879f5 interfaceC0879f52 = this$0.f22137i;
                if (interfaceC0879f52 != null) {
                    String TAG2 = P0;
                    kotlin.jvm.internal.r.f(TAG2, "TAG");
                    ((C0894g5) interfaceC0879f52).a(TAG2, "updateWebViewLoaded state changed to " + this$0.f22149o);
                }
            }
            xj.e0 e0Var = xj.e0.f54843a;
        }
    }

    public final void b(final String value) {
        kotlin.jvm.internal.r.g(value, "js");
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String TAG = P0;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).c(TAG, "injectJavaScript " + this + " - " + value);
        }
        kotlin.jvm.internal.r.g(value, "value");
        new Handler(getContainerContext().getMainLooper()).postAtFrontOfQueue(new Runnable() { // from class: af.m4
            @Override // java.lang.Runnable
            public final void run() {
                Ya.a(Ya.this, value);
            }
        });
    }

    public final void b(String str, String url) {
        kotlin.jvm.internal.r.g(url, "url");
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String str2 = P0;
            ((C0894g5) interfaceC0879f5).a(str2, Wa.a(this, str2, "TAG", "processMediaPlaybackRequest "));
        }
        if (this.f22172z0) {
            InterfaceC0879f5 interfaceC0879f52 = this.f22137i;
            if (interfaceC0879f52 != null) {
                String TAG = P0;
                kotlin.jvm.internal.r.f(TAG, "TAG");
                ((C0894g5) interfaceC0879f52).b(TAG, "Media playback is not allowed after unload! Ignoring request ...");
            }
        } else if (1 != this.f22123b) {
            InterfaceC0879f5 interfaceC0879f53 = this.f22137i;
            if (interfaceC0879f53 != null) {
                String TAG2 = P0;
                kotlin.jvm.internal.r.f(TAG2, "TAG");
                ((C0894g5) interfaceC0879f53).b(TAG2, "Media playback is only supported on full screen ads! Ignoring request ...");
            }
        } else {
            Activity activity = (Activity) this.f22141k.get();
            if (activity == null) {
                InterfaceC0879f5 interfaceC0879f54 = this.f22137i;
                if (interfaceC0879f54 != null) {
                    String TAG3 = P0;
                    kotlin.jvm.internal.r.f(TAG3, "TAG");
                    ((C0894g5) interfaceC0879f54).b(TAG3, "Media playback is  not allowed before it is visible! Ignoring request ...");
                }
                a(str, "Media playback is  not allowed before it is visible! Ignoring request ...", "playVideo");
                return;
            }
            C0881f7 c0881f7 = this.f22151p;
            if (c0881f7 != null) {
                c0881f7.a(url, activity);
            }
        }
    }

    public static final void b(Ya this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.getListener().j(this$0);
    }

    public final void b(String str, String contentId, String url) {
        String G;
        kotlin.jvm.internal.r.g(contentId, "contentId");
        kotlin.jvm.internal.r.g(url, "url");
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String str2 = P0;
            ((C0894g5) interfaceC0879f5).c(str2, Wa.a(this, str2, "TAG", "processSaveContentRequest "));
        }
        InterfaceC0879f5 interfaceC0879f52 = this.f22137i;
        if (interfaceC0879f52 != null) {
            String TAG = P0;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f52).a(TAG, "saveContent called: content ID: " + contentId + "; URL: " + url);
        }
        if (!e("saveContent")) {
            InterfaceC0879f5 interfaceC0879f53 = this.f22137i;
            if (interfaceC0879f53 != null) {
                String TAG2 = P0;
                kotlin.jvm.internal.r.f(TAG2, "TAG");
                ((C0894g5) interfaceC0879f53).b(TAG2, "saveContent called despite the fact that it is not supported");
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("url", url);
                jSONObject.put("reason", 7);
            } catch (JSONException unused) {
            }
            String jSONObject2 = jSONObject.toString();
            kotlin.jvm.internal.r.f(jSONObject2, "toString(...)");
            G = kotlin.text.u.G(jSONObject2, "\"", "\\\"", false, 4, null);
            a(str, "sendSaveContentResult(\"saveContent_" + contentId + "\", 'failed', \"" + G + "\");");
            return;
        }
        HashSet hashSet = new HashSet();
        hashSet.add(new C1174za((byte) -1, url));
        String uuid = UUID.randomUUID().toString();
        kotlin.jvm.internal.r.f(uuid, "toString(...)");
        C0948k c0948k = new C0948k(uuid, hashSet, this.L0, contentId, 2);
        c0948k.f22632c = str;
        C1053r1.a(c0948k);
    }

    public final void b(boolean z10) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String str = P0;
            ((C0894g5) interfaceC0879f5).c(str, Wa.a(this, str, "TAG", "fireNextAdShowComplete "));
        }
        String str2 = "window.imraidview.broadcastEvent('adShowSuccess'," + z10 + ");";
        InterfaceC0879f5 interfaceC0879f52 = this.f22137i;
        if (interfaceC0879f52 != null) {
            String TAG = P0;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f52).a(TAG, str2 + " Index: " + getCurrentRenderingPodAdIndex());
        }
        b(str2);
    }

    @Override // com.inmobi.media.InterfaceC1135x
    public final void a(byte b10, Map map) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String TAG = P0;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).a(TAG, "fireEvent " + this + " 2");
        }
    }

    @Override // com.inmobi.media.Aa
    public final void a(String mraidApi) {
        kotlin.jvm.internal.r.g(mraidApi, "mraidApi");
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String str = P0;
            ((C0894g5) interfaceC0879f5).a(str, Wa.a(this, str, "TAG", "sendFraudBeaconAndTelemetryEvent "));
        }
        InterfaceC0879f5 interfaceC0879f52 = this.f22137i;
        if (interfaceC0879f52 != null) {
            String TAG = P0;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f52).a(TAG, "fireDetectAutoRedirectFraud " + this + ' ' + mraidApi);
        }
        b("window.mraidview.fireRedirectFraudBeacon('" + mraidApi + "')");
        String adType = getAdType();
        if (adType == null) {
            adType = "banner";
        }
        InterfaceC0879f5 interfaceC0879f53 = this.f22137i;
        if (interfaceC0879f53 != null) {
            String TAG2 = P0;
            kotlin.jvm.internal.r.f(TAG2, "TAG");
            ((C0894g5) interfaceC0879f53).c(TAG2, "sendTelemetryForAutoRedirectFraud " + this + ' ' + mraidApi + ' ' + adType);
        }
        HashMap hashMap = new HashMap();
        String creativeId = getCreativeId();
        if (creativeId != null) {
            hashMap.put(ImpressionData.IMPRESSION_DATA_KEY_CREATIVE_ID, creativeId);
        }
        hashMap.put("trigger", mraidApi);
        String impressionId = getImpressionId();
        if (impressionId != null) {
            hashMap.put("impressionId", impressionId);
        }
        hashMap.put("adType", adType);
        InterfaceC0879f5 interfaceC0879f54 = this.f22137i;
        if (interfaceC0879f54 != null) {
            String str2 = P0;
            ((C0894g5) interfaceC0879f54).a(str2, Wa.a(this, str2, "TAG", "processTelemetryEvent "));
        }
        getListener().a("BlockAutoRedirection", hashMap);
    }

    public final void a(boolean z10) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String str = P0;
            ((C0894g5) interfaceC0879f5).a(str, Wa.a(this, str, "TAG", "fireNextAdLoadComplete "));
        }
        String str2 = "window.imraidview.broadcastEvent('adLoadSuccess'," + z10 + ");";
        InterfaceC0879f5 interfaceC0879f52 = this.f22137i;
        if (interfaceC0879f52 != null) {
            String TAG = P0;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f52).c(TAG, str2 + " Index: " + getCurrentRenderingPodAdIndex());
        }
        b(str2);
    }

    public final void a(String str, String message, String str2) {
        kotlin.jvm.internal.r.g(message, "message");
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String TAG = P0;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).a(TAG, "fireError " + this + " - " + message + " - " + str2);
        }
        if (str == null || str2 == null) {
            return;
        }
        a(str, "broadcastEvent('error',\"" + message + "\", \"" + str2 + "\")");
    }

    public final void a(String str, String callback) {
        kotlin.jvm.internal.r.g(callback, "callback");
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String str2 = P0;
            ((C0894g5) interfaceC0879f5).a(str2, Wa.a(this, str2, "TAG", "fireJavaScriptCallback "));
        }
        if (str == null) {
            return;
        }
        b(str + '.' + callback);
    }

    public static final void a(Ya this$0, String js) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(js, "$js");
        try {
            if (this$0.D.get()) {
                return;
            }
            String str = "javascript:try{" + js + "}catch(e){}";
            InterfaceC0879f5 interfaceC0879f5 = this$0.f22137i;
            if (interfaceC0879f5 != null) {
                String TAG = P0;
                kotlin.jvm.internal.r.f(TAG, "TAG");
                ((C0894g5) interfaceC0879f5).a(TAG, "Injecting javascript");
            }
            InterfaceC0879f5 interfaceC0879f52 = this$0.f22137i;
            if (interfaceC0879f52 != null) {
                String TAG2 = P0;
                kotlin.jvm.internal.r.f(TAG2, "TAG");
                ((C0894g5) interfaceC0879f52).c(TAG2, "evaluateScript " + this$0);
            }
            this$0.evaluateJavascript(str, null);
        } catch (Exception e10) {
            InterfaceC0879f5 interfaceC0879f53 = this$0.f22137i;
            if (interfaceC0879f53 != null) {
                String str2 = P0;
                ((C0894g5) interfaceC0879f53).b(str2, Ed.a(e10, AbstractC0940j6.a(str2, "TAG", "SDK encountered an unexpected error injecting JavaScript in the Ad container; ")));
            }
        }
    }

    @Override // com.inmobi.media.InterfaceC1135x
    public final void a() {
        Z z10;
        Activity fullScreenActivity;
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String str = P0;
            ((C0894g5) interfaceC0879f5).a(str, Wa.a(this, str, "TAG", "dismissCurrentViewContainer "));
        }
        C0881f7 c0881f7 = this.f22151p;
        if (c0881f7 != null) {
            V6 v62 = c0881f7.f22451c;
            if (v62 != null) {
                v62.b();
            }
            c0881f7.f22451c = null;
        }
        if (kotlin.jvm.internal.r.b(AuthenticationConstants.Broker.ACCOUNT_DEFAULT_NAME, this.f22149o)) {
            setAndUpdateViewState("Hidden");
            ViewParent parent = getParent();
            if (1 == this.f22123b) {
                InterfaceC0879f5 interfaceC0879f52 = this.f22137i;
                if (interfaceC0879f52 != null) {
                    String str2 = P0;
                    ((C0894g5) interfaceC0879f52).a(str2, Wa.a(this, str2, "TAG", "finishFullScreenActivity "));
                }
                SparseArray sparseArray = InMobiAdActivity.f21270k;
                kotlin.jvm.internal.r.g(this, "container");
                InMobiAdActivity.f21270k.remove(hashCode());
                if (getFullScreenActivity() != null) {
                    Z z11 = this.V;
                    if (z11 == null || !z11.a(this)) {
                        Activity fullScreenActivity2 = getFullScreenActivity();
                        kotlin.jvm.internal.r.e(fullScreenActivity2, "null cannot be cast to non-null type com.inmobi.ads.rendering.InMobiAdActivity");
                        ((InMobiAdActivity) fullScreenActivity2).f21277e = true;
                        Activity fullScreenActivity3 = getFullScreenActivity();
                        if (fullScreenActivity3 != null) {
                            fullScreenActivity3.finish();
                        }
                        if (this.K != -1 && (fullScreenActivity = getFullScreenActivity()) != null) {
                            fullScreenActivity.overridePendingTransition(0, this.K);
                        }
                    }
                } else {
                    if (kotlin.jvm.internal.r.b(AuthenticationConstants.Broker.ACCOUNT_DEFAULT_NAME, this.f22149o)) {
                        setAndUpdateViewState("Hidden");
                    }
                    w();
                }
            } else if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeAllViews();
            }
        }
        if (this.f22171z != qd.f22859c || (z10 = this.V) == null) {
            return;
        }
        z10.a(this, getFullScreenActivity());
    }

    @Override // com.inmobi.media.L9
    public final void a(I9 orientation) {
        kotlin.jvm.internal.r.g(orientation, "orientation");
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String str = P0;
            ((C0894g5) interfaceC0879f5).a(str, Wa.a(this, str, "TAG", "onOrientationUpdate "));
        }
    }

    public static final boolean a(Ya ya2, JsResult jsResult) {
        InterfaceC0879f5 interfaceC0879f5 = ya2.f22137i;
        if (interfaceC0879f5 != null) {
            String str = P0;
            ((C0894g5) interfaceC0879f5).a(str, Wa.a(ya2, str, "TAG", "shouldRenderPopup "));
        }
        if (ya2.getRenderingConfig().shouldRenderPopup()) {
            return true;
        }
        jsResult.cancel();
        InterfaceC0879f5 interfaceC0879f52 = ya2.f22137i;
        if (interfaceC0879f52 != null) {
            String str2 = P0;
            ((C0894g5) interfaceC0879f52).a(str2, Wa.a(ya2, str2, "TAG", "firePopupBlockedEvent "));
        }
        ya2.b("window.mraidview.popupBlocked('popupBlocked')");
        return false;
    }

    public static final void a(Ya ya2, String str, String str2, String str3) {
        InterfaceC0879f5 interfaceC0879f5 = ya2.f22137i;
        if (interfaceC0879f5 != null) {
            String TAG = P0;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).a(TAG, "onUserLandingInitialized " + ya2 + " isInAppBrowser: " + ya2.f22129e);
        }
        ya2.b("window.imraid.broadcastEvent('onUserLandingInitialized');");
        if (str2 == null) {
            return;
        }
        ya2.a(str2, "broadcastEvent('" + str + "Successful','" + str3 + "');");
    }

    public final void a(JSONObject jsonObject) {
        kotlin.jvm.internal.r.g(jsonObject, "jsonObject");
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String str = P0;
            ((C0894g5) interfaceC0879f5).a(str, Wa.a(this, str, "TAG", "onCTLifeCycleEvent "));
        }
        b("window.imraid.broadcastEvent('onCTLifeCycleEvent', " + jsonObject + ");");
    }

    public final void a(String trackerName, Map macros) {
        kotlin.jvm.internal.r.g(trackerName, "trackerName");
        kotlin.jvm.internal.r.g(macros, "macros");
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String str = P0;
            ((C0894g5) interfaceC0879f5).a(str, Wa.a(this, str, "TAG", "fireLandingPageTracker "));
        }
        getListener().a(this, trackerName, macros);
    }

    public final void a(boolean z10, short s10) {
        Map k10;
        InterfaceC0879f5 interfaceC0879f5 = this.f22137i;
        if (interfaceC0879f5 != null) {
            String TAG = P0;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).c(TAG, "fireRenderProcessGoneTelemetry");
        }
        C0885fb c0885fb = this.O;
        if (c0885fb != null) {
            k10 = yj.m0.k(xj.u.a(BoxEvent.FIELD_SOURCE, "render_view_" + c0885fb.f22463a.f22275a.b()), xj.u.a("isCrashed", Boolean.valueOf(z10)), xj.u.a(ImpressionData.IMPRESSION_DATA_KEY_CREATIVE_ID, c0885fb.f22463a.f22280f), xj.u.a("errorCode", Short.valueOf(s10)));
            C0931ic c0931ic = C0931ic.f22580a;
            C0931ic.b("WebViewRenderProcessGoneEvent", k10, EnumC0991mc.f22736a);
        }
    }
}
