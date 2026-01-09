package com.inmobi.media;

import com.inmobi.media.C0857dd;
import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
/* renamed from: com.inmobi.media.dd  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0857dd {

    /* renamed from: d  reason: collision with root package name */
    public static final int f22412d;

    /* renamed from: e  reason: collision with root package name */
    public static final int f22413e;

    /* renamed from: f  reason: collision with root package name */
    public static final ThreadFactoryC0842cd f22414f;

    /* renamed from: g  reason: collision with root package name */
    public static final LinkedBlockingQueue f22415g;

    /* renamed from: h  reason: collision with root package name */
    public static ThreadPoolExecutor f22416h;

    /* renamed from: a  reason: collision with root package name */
    public final CountDownLatch f22417a;

    /* renamed from: b  reason: collision with root package name */
    public final C0973l9 f22418b;

    /* renamed from: c  reason: collision with root package name */
    public final WeakReference f22419c;

    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        f22412d = Math.max(2, Math.min(availableProcessors - 1, 4));
        f22413e = (availableProcessors * 2) + 1;
        f22414f = new ThreadFactoryC0842cd();
        f22415g = new LinkedBlockingQueue(128);
    }

    public C0857dd(C0827bd vastMediaFile, int i10, CountDownLatch countDownLatch) {
        kotlin.jvm.internal.r.g(vastMediaFile, "vastMediaFile");
        C0973l9 c0973l9 = new C0973l9(vastMediaFile.f22285a, null);
        this.f22418b = c0973l9;
        c0973l9.f22680t = false;
        c0973l9.f22681u = false;
        c0973l9.f22684x = false;
        c0973l9.f22676p = i10;
        c0973l9.f22679s = true;
        this.f22419c = new WeakReference(vastMediaFile);
        this.f22417a = countDownLatch;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(f22412d, f22413e, 30L, TimeUnit.SECONDS, f22415g, f22414f);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f22416h = threadPoolExecutor;
    }

    public final void a() {
        ThreadPoolExecutor threadPoolExecutor = f22416h;
        if (threadPoolExecutor != null) {
            threadPoolExecutor.execute(new Runnable() { // from class: af.j5
                @Override // java.lang.Runnable
                public final void run() {
                    C0857dd.a(C0857dd.this);
                }
            });
        }
    }

    public static final void a(C0857dd this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        try {
            C0988m9 b10 = this$0.f22418b.b();
            if (b10.b()) {
                CountDownLatch countDownLatch = this$0.f22417a;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                }
            } else {
                this$0.a(b10);
            }
        } catch (Exception unused) {
            kotlin.jvm.internal.r.f("dd", "TAG");
            EnumC0833c4 errorCode = EnumC0833c4.f22309e;
            kotlin.jvm.internal.r.g(errorCode, "errorCode");
            this$0.getClass();
            CountDownLatch countDownLatch2 = this$0.f22417a;
            if (countDownLatch2 != null) {
                countDownLatch2.countDown();
            }
        }
    }

    public final void a(C0988m9 c0988m9) {
        CountDownLatch countDownLatch;
        try {
            try {
                C0827bd c0827bd = (C0827bd) this.f22419c.get();
                if (c0827bd != null) {
                    c0827bd.f22287c = (c0988m9.f22721d * 1.0d) / 1048576;
                }
                countDownLatch = this.f22417a;
                if (countDownLatch == null) {
                    return;
                }
            } catch (Exception e10) {
                C1127w5 c1127w5 = C1127w5.f23075a;
                C0846d2 event = new C0846d2(e10);
                kotlin.jvm.internal.r.g(event, "event");
                C1127w5.f23078d.a(event);
                countDownLatch = this.f22417a;
                if (countDownLatch == null) {
                    return;
                }
            }
            countDownLatch.countDown();
        } catch (Throwable th2) {
            CountDownLatch countDownLatch2 = this.f22417a;
            if (countDownLatch2 != null) {
                countDownLatch2.countDown();
            }
            throw th2;
        }
    }
}
