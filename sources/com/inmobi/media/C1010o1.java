package com.inmobi.media;

import android.os.SystemClock;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
/* renamed from: com.inmobi.media.o1  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1010o1 implements InvocationHandler {

    /* renamed from: a  reason: collision with root package name */
    public final CountDownLatch f22779a;

    /* renamed from: b  reason: collision with root package name */
    public final String f22780b;

    /* renamed from: c  reason: collision with root package name */
    public final long f22781c;

    /* renamed from: d  reason: collision with root package name */
    public final String f22782d;

    public C1010o1(CountDownLatch countDownLatch, String remoteUrl, long j10, String assetAdType) {
        kotlin.jvm.internal.r.g(countDownLatch, "countDownLatch");
        kotlin.jvm.internal.r.g(remoteUrl, "remoteUrl");
        kotlin.jvm.internal.r.g(assetAdType, "assetAdType");
        this.f22779a = countDownLatch;
        this.f22780b = remoteUrl;
        this.f22781c = j10;
        this.f22782d = assetAdType;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object proxy, Method method, Object[] args) {
        boolean x10;
        boolean x11;
        HashMap i10;
        kotlin.jvm.internal.r.g(proxy, "proxy");
        kotlin.jvm.internal.r.g(args, "args");
        C1053r1 c1053r1 = C1053r1.f22864a;
        kotlin.jvm.internal.r.f("r1", "access$getTAG$p(...)");
        Objects.toString(method);
        if (method != null) {
            x10 = kotlin.text.u.x("onSuccess", method.getName(), true);
            if (x10) {
                i10 = yj.m0.i(xj.u.a("latency", Long.valueOf(SystemClock.elapsedRealtime() - this.f22781c)), xj.u.a("size", 0), xj.u.a("assetType", "image"), xj.u.a("networkType", E3.q()), xj.u.a("adType", this.f22782d));
                C0931ic c0931ic = C0931ic.f22580a;
                C0931ic.b("AssetDownloaded", i10, EnumC0991mc.f22736a);
                C1053r1.f22864a.d(this.f22780b);
                this.f22779a.countDown();
                return null;
            }
            x11 = kotlin.text.u.x("onError", method.getName(), true);
            if (x11) {
                C1053r1.f22864a.c(this.f22780b);
                this.f22779a.countDown();
                return null;
            }
            return null;
        }
        return null;
    }
}
