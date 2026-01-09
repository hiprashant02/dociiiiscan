package com.google.ads.mediation.inmobi;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.inmobi.ads.InMobiNative;
import com.inmobi.ads.listeners.VideoEventListener;
import java.util.Map;
import org.json.JSONObject;
/* compiled from: InMobiNativeWrapper.java */
/* loaded from: classes2.dex */
public class o {

    /* renamed from: a  reason: collision with root package name */
    private final InMobiNative f16374a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o(InMobiNative inMobiNative) {
        this.f16374a = inMobiNative;
    }

    public String a() {
        return this.f16374a.getAdCtaText();
    }

    public String b() {
        return this.f16374a.getAdDescription();
    }

    public String c() {
        return this.f16374a.getAdIconUrl();
    }

    public String d() {
        return this.f16374a.getAdLandingPageUrl();
    }

    public String e() {
        return this.f16374a.getAdTitle();
    }

    public JSONObject f() {
        return this.f16374a.getCustomAdContent();
    }

    public View g(Context context, View view, ViewGroup viewGroup, Integer num) {
        return this.f16374a.getPrimaryViewOfWidth(context, view, viewGroup, num.intValue());
    }

    public Boolean h() {
        return this.f16374a.isVideo();
    }

    public void i() {
        this.f16374a.load();
    }

    public void j(byte[] bArr) {
        this.f16374a.load(bArr);
    }

    public void k() {
        this.f16374a.pause();
    }

    public void l() {
        this.f16374a.reportAdClickAndOpenLandingPage();
    }

    public void m() {
        this.f16374a.resume();
    }

    public void n(Map<String, String> map) {
        this.f16374a.setExtras(map);
    }

    public void o(String str) {
        this.f16374a.setKeywords(str);
    }

    public void p(VideoEventListener videoEventListener) {
        this.f16374a.setVideoEventListener(videoEventListener);
    }
}
