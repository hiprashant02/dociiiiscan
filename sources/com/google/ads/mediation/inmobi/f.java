package com.google.ads.mediation.inmobi;

import android.view.ViewGroup;
import com.inmobi.ads.InMobiBanner;
import com.inmobi.ads.WatermarkData;
import com.inmobi.ads.listeners.BannerAdEventListener;
import java.util.Map;
/* compiled from: InMobiBannerWrapper.java */
/* loaded from: classes2.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    private final InMobiBanner f16359a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(InMobiBanner inMobiBanner) {
        this.f16359a = inMobiBanner;
    }

    public InMobiBanner a() {
        return this.f16359a;
    }

    public void b() {
        this.f16359a.load();
    }

    public void c(byte[] bArr) {
        this.f16359a.load(bArr);
    }

    public void d(InMobiBanner.AnimationType animationType) {
        this.f16359a.setAnimationType(animationType);
    }

    public void e(Boolean bool) {
        this.f16359a.setEnableAutoRefresh(bool.booleanValue());
    }

    public void f(Map<String, String> map) {
        this.f16359a.setExtras(map);
    }

    public void g(String str) {
        this.f16359a.setKeywords(str);
    }

    public void h(ViewGroup.LayoutParams layoutParams) {
        this.f16359a.setLayoutParams(layoutParams);
    }

    public void i(BannerAdEventListener bannerAdEventListener) {
        this.f16359a.setListener(bannerAdEventListener);
    }

    public void j(WatermarkData watermarkData) {
        this.f16359a.setWatermarkData(watermarkData);
    }
}
