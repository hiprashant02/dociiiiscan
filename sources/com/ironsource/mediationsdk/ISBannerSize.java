package com.ironsource.mediationsdk;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.vungle.ads.internal.protos.Sdk$SDKError;
/* loaded from: classes4.dex */
public class ISBannerSize {

    /* renamed from: a  reason: collision with root package name */
    private final int f25348a;

    /* renamed from: b  reason: collision with root package name */
    private final int f25349b;

    /* renamed from: c  reason: collision with root package name */
    private final String f25350c;
    public ISContainerParams containerParams;

    /* renamed from: d  reason: collision with root package name */
    private boolean f25351d;
    public static final ISBannerSize BANNER = l.a(l.f25738a, (int) Sdk$SDKError.Reason.WEBVIEW_ERROR_VALUE, 50);
    public static final ISBannerSize LARGE = l.a(l.f25739b, (int) Sdk$SDKError.Reason.WEBVIEW_ERROR_VALUE, 90);
    public static final ISBannerSize RECTANGLE = l.a(l.f25740c, 300, (int) IronSourceConstants.INTERSTITIAL_DAILY_CAPPED);

    /* renamed from: e  reason: collision with root package name */
    protected static final ISBannerSize f25347e = l.a();
    public static final ISBannerSize SMART = l.a(l.f25742e, 0, 0);

    public ISBannerSize(int i10, int i11) {
        this(l.f25743f, i10, i11);
    }

    public static int getMaximalAdaptiveHeight(int i10) {
        return l.b(i10);
    }

    public String getDescription() {
        return this.f25350c;
    }

    public int getHeight() {
        return this.f25349b;
    }

    public int getWidth() {
        return this.f25348a;
    }

    public boolean isAdaptive() {
        return this.f25351d;
    }

    public boolean isSmart() {
        return this.f25350c.equals(l.f25742e);
    }

    public void setAdaptive(boolean z10) {
        this.f25351d = z10;
    }

    public void setContainerParams(ISContainerParams iSContainerParams) {
        if (l.a(iSContainerParams, this.f25348a, this.f25349b)) {
            this.containerParams = iSContainerParams;
        }
    }

    public ISBannerSize(String str, int i10, int i11) {
        this.f25350c = str;
        this.f25348a = i10;
        this.f25349b = i11;
        this.containerParams = new ISContainerParams(i10, i11);
    }
}
