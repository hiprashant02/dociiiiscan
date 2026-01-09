package com.google.ads.mediation.inmobi;

import com.inmobi.ads.InMobiInterstitial;
import com.inmobi.ads.WatermarkData;
import java.util.Map;
/* compiled from: InMobiInterstitialWrapper.java */
/* loaded from: classes2.dex */
public class l {

    /* renamed from: a  reason: collision with root package name */
    private final InMobiInterstitial f16367a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public l(InMobiInterstitial inMobiInterstitial) {
        this.f16367a = inMobiInterstitial;
    }

    public Boolean a() {
        return Boolean.valueOf(this.f16367a.isReady());
    }

    public void b() {
        this.f16367a.load();
    }

    public void c(byte[] bArr) {
        this.f16367a.load(bArr);
    }

    public void d(Map<String, String> map) {
        this.f16367a.setExtras(map);
    }

    public void e(String str) {
        this.f16367a.setKeywords(str);
    }

    public void f(WatermarkData watermarkData) {
        this.f16367a.setWatermarkData(watermarkData);
    }

    public void g() {
        this.f16367a.show();
    }
}
