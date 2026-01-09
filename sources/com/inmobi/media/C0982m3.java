package com.inmobi.media;

import android.net.Network;
import android.os.SystemClock;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.CrashConfig;
import com.inmobi.media.C0982m3;
import java.util.LinkedHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
/* renamed from: com.inmobi.media.m3  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0982m3 implements J2 {

    /* renamed from: a  reason: collision with root package name */
    public static AdConfig.CustomNetworkValidation f22699a;

    /* renamed from: b  reason: collision with root package name */
    public static volatile Network f22700b;

    /* renamed from: c  reason: collision with root package name */
    public static volatile boolean f22701c;

    /* renamed from: d  reason: collision with root package name */
    public static long f22702d;

    /* renamed from: e  reason: collision with root package name */
    public static long f22703e;

    /* renamed from: f  reason: collision with root package name */
    public static final AtomicBoolean f22704f;

    static {
        C0982m3 c0982m3 = new C0982m3();
        LinkedHashMap linkedHashMap = K2.f21604a;
        Config a10 = I2.a("ads", Kb.b(), c0982m3);
        kotlin.jvm.internal.r.e(a10, "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig");
        f22699a = ((AdConfig) a10).getCustomNwValidation();
        f22701c = true;
        f22704f = new AtomicBoolean(false);
    }

    public static void a(final Network network) {
        long nonValidatedExpiry;
        long j10 = f22703e;
        if (j10 != 0) {
            ScheduledExecutorService scheduledExecutorService = Xc.f22080a;
            long elapsedRealtime = SystemClock.elapsedRealtime() - j10;
            AdConfig.CustomNetworkValidation customNetworkValidation = f22699a;
            if (elapsedRealtime < (customNetworkValidation != null ? customNetworkValidation.getRefreshDebounceTime() : 1000L)) {
                return;
            }
        }
        f22703e = SystemClock.elapsedRealtime();
        if (kotlin.jvm.internal.r.b(f22700b, network)) {
            long j11 = f22702d;
            ScheduledExecutorService scheduledExecutorService2 = Xc.f22080a;
            long elapsedRealtime2 = SystemClock.elapsedRealtime() - j11;
            if (f22701c) {
                AdConfig.CustomNetworkValidation customNetworkValidation2 = f22699a;
                nonValidatedExpiry = customNetworkValidation2 != null ? customNetworkValidation2.getValidatedExpiry() : 120000L;
            } else {
                AdConfig.CustomNetworkValidation customNetworkValidation3 = f22699a;
                nonValidatedExpiry = customNetworkValidation3 != null ? customNetworkValidation3.getNonValidatedExpiry() : CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL;
            }
            if (elapsedRealtime2 <= nonValidatedExpiry) {
                return;
            }
        }
        if (f22704f.compareAndSet(false, true)) {
            ((ScheduledThreadPoolExecutor) AbstractC0983m4.f22707c.getValue()).execute(new Runnable() { // from class: af.c6
                @Override // java.lang.Runnable
                public final void run() {
                    C0982m3.b(network);
                }
            });
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:1|(2:2|3)|(6:7|8|9|10|11|12)|19|9|10|11|12|(2:(1:17)|(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0030, code lost:
        r1 = com.inmobi.media.C1127w5.f23075a;
        r1 = new com.inmobi.media.C0846d2(r3);
        kotlin.jvm.internal.r.g(r1, "event");
        com.inmobi.media.C1127w5.f23078d.a(r1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void b(android.net.Network r3) {
        /*
            java.lang.String r0 = "$network"
            kotlin.jvm.internal.r.g(r3, r0)
            r0 = 0
            com.inmobi.commons.core.configs.AdConfig$CustomNetworkValidation r1 = com.inmobi.media.C0982m3.f22699a     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            if (r1 == 0) goto L23
            java.lang.String r1 = r1.getUrlDomain()     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            if (r1 == 0) goto L23
            java.net.InetAddress r1 = java.net.InetAddress.getByName(r1)     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            java.lang.String r2 = ""
            boolean r1 = kotlin.jvm.internal.r.b(r1, r2)     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            r1 = r1 ^ 1
            goto L24
        L21:
            r3 = move-exception
            goto L47
        L23:
            r1 = r0
        L24:
            com.inmobi.media.C0982m3.f22701c = r1     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L2f
            com.inmobi.media.C0982m3.f22700b = r3     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L2f
            long r1 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L2f
            com.inmobi.media.C0982m3.f22702d = r1     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L2f
            goto L41
        L2f:
            r3 = move-exception
            com.inmobi.media.w5 r1 = com.inmobi.media.C1127w5.f23075a     // Catch: java.lang.Throwable -> L21
            com.inmobi.media.d2 r1 = new com.inmobi.media.d2     // Catch: java.lang.Throwable -> L21
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L21
            java.lang.String r3 = "event"
            kotlin.jvm.internal.r.g(r1, r3)     // Catch: java.lang.Throwable -> L21
            com.inmobi.media.g6 r3 = com.inmobi.media.C1127w5.f23078d     // Catch: java.lang.Throwable -> L21
            r3.a(r1)     // Catch: java.lang.Throwable -> L21
        L41:
            java.util.concurrent.atomic.AtomicBoolean r3 = com.inmobi.media.C0982m3.f22704f
            r3.set(r0)
            return
        L47:
            java.util.concurrent.atomic.AtomicBoolean r1 = com.inmobi.media.C0982m3.f22704f
            r1.set(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C0982m3.b(android.net.Network):void");
    }

    @Override // com.inmobi.media.J2
    public final void a(Config config) {
        kotlin.jvm.internal.r.g(config, "config");
        if (config instanceof AdConfig) {
            f22699a = ((AdConfig) config).getCustomNwValidation();
        }
    }
}
