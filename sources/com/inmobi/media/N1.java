package com.inmobi.media;

import android.os.Handler;
import android.os.Message;
import com.inmobi.ads.InMobiBanner;
/* loaded from: classes4.dex */
public final class N1 extends Handler {

    /* renamed from: a  reason: collision with root package name */
    public final InMobiBanner f21741a;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public N1(com.inmobi.ads.InMobiBanner r4) {
        /*
            r3 = this;
            java.lang.String r0 = "mInmobiBanner"
            kotlin.jvm.internal.r.g(r4, r0)
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            java.lang.String r2 = "getMainLooper(...)"
            kotlin.jvm.internal.r.f(r1, r2)
            kotlin.jvm.internal.r.g(r4, r0)
            java.lang.String r0 = "looper"
            kotlin.jvm.internal.r.g(r1, r0)
            r3.<init>(r1)
            r3.f21741a = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.N1.<init>(com.inmobi.ads.InMobiBanner):void");
    }

    @Override // android.os.Handler
    public final void handleMessage(Message msg) {
        kotlin.jvm.internal.r.g(msg, "msg");
        if (msg.what == 1) {
            this.f21741a.refreshBanner$media_release();
        } else {
            kotlin.jvm.internal.r.f("N1", "TAG");
        }
    }
}
