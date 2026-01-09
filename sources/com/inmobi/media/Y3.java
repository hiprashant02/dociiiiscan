package com.inmobi.media;

import android.content.Context;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.webkit.CookieManager;
import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import java.util.HashMap;
import java.util.LinkedHashMap;
/* loaded from: classes4.dex */
public final class Y3 extends V1 implements Aa {

    /* renamed from: b  reason: collision with root package name */
    public long f22096b;

    /* renamed from: c  reason: collision with root package name */
    public final String f22097c;

    /* renamed from: d  reason: collision with root package name */
    public final String f22098d;

    /* renamed from: e  reason: collision with root package name */
    public final String f22099e;

    /* renamed from: f  reason: collision with root package name */
    public final InterfaceC0879f5 f22100f;

    /* renamed from: g  reason: collision with root package name */
    public final U3 f22101g;

    /* renamed from: h  reason: collision with root package name */
    public final String f22102h;

    /* renamed from: i  reason: collision with root package name */
    public final AdConfig.RenderingConfig f22103i;

    /* renamed from: j  reason: collision with root package name */
    public final xj.j f22104j;

    /* renamed from: k  reason: collision with root package name */
    public C1086t6 f22105k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y3(Context context, long j10, String placementType, String impressionId, String creativeId, InterfaceC0879f5 interfaceC0879f5) {
        super(context);
        xj.j a10;
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(placementType, "placementType");
        kotlin.jvm.internal.r.g(impressionId, "impressionId");
        kotlin.jvm.internal.r.g(creativeId, "creativeId");
        this.f22096b = j10;
        this.f22097c = placementType;
        this.f22098d = impressionId;
        this.f22099e = creativeId;
        this.f22100f = interfaceC0879f5;
        this.f22102h = Y3.class.getSimpleName();
        LinkedHashMap linkedHashMap = K2.f21604a;
        this.f22103i = ((AdConfig) V4.a("ads", "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig", null)).getRendering();
        a10 = xj.l.a(V3.f22006a);
        this.f22104j = a10;
        setImportantForAccessibility(2);
        getSettings().setJavaScriptEnabled(true);
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        getSettings().setMediaPlaybackRequiresUserGesture(false);
        U3 u32 = new U3("IN_CUSTOM_EXPAND", new W3(this), new X3(this), interfaceC0879f5);
        setWebViewClient(u32);
        this.f22101g = u32;
        if (getAdConfig().getEnableCookiesOnInAppBrowser()) {
            CookieManager cookieManager = CookieManager.getInstance();
            cookieManager.setAcceptCookie(true);
            cookieManager.setAcceptThirdPartyCookies(this, true);
        }
    }

    private final AdConfig getAdConfig() {
        return (AdConfig) this.f22104j.getValue();
    }

    @Override // com.inmobi.media.Aa
    public final void a(String triggerApi) {
        kotlin.jvm.internal.r.g(triggerApi, "triggerApi");
        HashMap hashMap = new HashMap();
        hashMap.put(ImpressionData.IMPRESSION_DATA_KEY_CREATIVE_ID, this.f22099e);
        hashMap.put("trigger", triggerApi);
        hashMap.put("impressionId", this.f22098d);
        hashMap.put("adType", this.f22097c);
        C0931ic c0931ic = C0931ic.f22580a;
        C0931ic.b("BlockAutoRedirection", hashMap, EnumC0991mc.f22736a);
    }

    @Override // com.inmobi.media.Aa
    public final boolean d() {
        boolean z10;
        String TAG = this.f22102h;
        kotlin.jvm.internal.r.f(TAG, "TAG");
        if (getViewTouchTimestamp() != -1 && SystemClock.elapsedRealtime() - getViewTouchTimestamp() < this.f22103i.getUserTouchResetTime()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!this.f22103i.getAutoRedirectionEnforcement() || z10) {
            return true;
        }
        return false;
    }

    @Override // com.inmobi.media.V1
    public final C1015o6 f() {
        C1030p6 c1030p6 = new C1030p6(true, "DEFAULT", getAdConfig().isCCTEnabled(), false);
        Context context = getContext();
        InterfaceC0879f5 interfaceC0879f5 = this.f22100f;
        kotlin.jvm.internal.r.d(context);
        return new C1015o6(context, c1030p6, null, null, this, null, interfaceC0879f5);
    }

    public final C1086t6 getLandingPageTelemetryControlInfo() {
        return this.f22105k;
    }

    @Override // com.inmobi.media.Aa
    public long getViewTouchTimestamp() {
        return this.f22096b;
    }

    @Override // android.webkit.WebView
    public final void loadData(String data, String str, String str2) {
        kotlin.jvm.internal.r.g(data, "data");
        super.loadData(data, str, str2);
        U3 u32 = this.f22101g;
        if (u32 != null) {
            u32.f22046d = true;
        }
    }

    @Override // android.webkit.WebView
    public final void loadUrl(String url) {
        kotlin.jvm.internal.r.g(url, "url");
        super.loadUrl(url);
        U3 u32 = this.f22101g;
        if (u32 != null) {
            u32.f22046d = true;
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        setViewTouchTimestamp(SystemClock.elapsedRealtime());
        return super.onTouchEvent(motionEvent);
    }

    public final void setLandingPageTelemetryControlInfo(C1086t6 c1086t6) {
        this.f22105k = c1086t6;
        U3 u32 = this.f22101g;
        if (u32 != null) {
            u32.f21992i = c1086t6;
            u32.f21993j = new C1045q6(c1086t6, u32);
        }
    }

    public void setViewTouchTimestamp(long j10) {
        this.f22096b = j10;
    }
}
