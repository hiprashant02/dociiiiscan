package com.inmobi.media;

import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.box.androidsdk.content.models.BoxEvent;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.media.C0921i2;
import com.inmobi.media.C1096u2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
/* renamed from: com.inmobi.media.u2  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1096u2 implements J2 {

    /* renamed from: a  reason: collision with root package name */
    public static final C1096u2 f22993a = new C1096u2();

    /* renamed from: b  reason: collision with root package name */
    public static ThreadPoolExecutor f22994b;

    /* renamed from: c  reason: collision with root package name */
    public static HandlerC0981m2 f22995c;

    /* renamed from: d  reason: collision with root package name */
    public static HandlerThread f22996d;

    /* renamed from: e  reason: collision with root package name */
    public static List f22997e;

    /* renamed from: f  reason: collision with root package name */
    public static final AtomicBoolean f22998f;

    /* renamed from: g  reason: collision with root package name */
    public static AdConfig.ImaiConfig f22999g;

    /* renamed from: h  reason: collision with root package name */
    public static final AtomicBoolean f23000h;

    /* renamed from: i  reason: collision with root package name */
    public static final Object f23001i;

    /* renamed from: j  reason: collision with root package name */
    public static final LinkedHashMap f23002j;

    /* renamed from: k  reason: collision with root package name */
    public static final C1054r2 f23003k;

    /* renamed from: l  reason: collision with root package name */
    public static final xj.j f23004l;

    /* renamed from: m  reason: collision with root package name */
    public static final C1082t2 f23005m;

    static {
        xj.j a10;
        String TAG = C1096u2.class.getSimpleName();
        f22997e = new ArrayList();
        f22998f = new AtomicBoolean(false);
        f23000h = new AtomicBoolean(true);
        f23001i = new Object();
        f23002j = new LinkedHashMap();
        f23003k = C1054r2.f22879a;
        a10 = xj.l.a(C1068s2.f22911a);
        f23004l = a10;
        kotlin.jvm.internal.r.f(TAG, "TAG");
        Kb.a(new Runnable() { // from class: af.c7
            @Override // java.lang.Runnable
            public final void run() {
                C1096u2.a();
            }
        });
        f23005m = new C1082t2();
    }

    public static final HashMap a(C1096u2 c1096u2, C0921i2 c0921i2) {
        c1096u2.getClass();
        HashMap hashMap = new HashMap();
        try {
            AdConfig.ImaiConfig imaiConfig = f22999g;
            int maxRetries = ((imaiConfig != null ? imaiConfig.getMaxRetries() : 0) - c0921i2.f22560f) + 1;
            if (maxRetries > 0) {
                hashMap.put("X-im-retry-count", String.valueOf(maxRetries));
            }
        } catch (Exception unused) {
            kotlin.jvm.internal.r.f("u2", "TAG");
        }
        return hashMap;
    }

    public static final /* synthetic */ String f() {
        return "u2";
    }

    public static void i() {
        try {
            AtomicBoolean atomicBoolean = f22998f;
            atomicBoolean.set(false);
            synchronized (f23001i) {
                if (!atomicBoolean.get()) {
                    HandlerThread handlerThread = f22996d;
                    if (handlerThread != null) {
                        handlerThread.getLooper().quit();
                        handlerThread.interrupt();
                    }
                    f22996d = null;
                    f22995c = null;
                }
                xj.e0 e0Var = xj.e0.f54843a;
            }
        } catch (Exception unused) {
            kotlin.jvm.internal.r.f("u2", "TAG");
        }
    }

    public final boolean g() {
        return ((Boolean) f23004l.getValue()).booleanValue();
    }

    public final void h() {
        boolean z10;
        HandlerThread handlerThread;
        try {
            if (C1033p9.a(false) != null) {
                return;
            }
            synchronized (f23001i) {
                AtomicBoolean atomicBoolean = f22998f;
                if (atomicBoolean.compareAndSet(false, true)) {
                    kotlin.jvm.internal.r.f("u2", "TAG");
                    if (f22996d == null) {
                        HandlerThread handlerThread2 = new HandlerThread("pingHandlerThread");
                        f22996d = handlerThread2;
                        AbstractC1043q4.a(handlerThread2, "pingHandlerThread");
                    }
                    if (f22995c == null && (handlerThread = f22996d) != null) {
                        Looper looper = handlerThread.getLooper();
                        kotlin.jvm.internal.r.f(looper, "getLooper(...)");
                        f22995c = new HandlerC0981m2(looper);
                    }
                    C0936j2 b10 = Db.b();
                    if (b10 != null) {
                        if (R1.a((R1) b10) == 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (!z10) {
                            Message obtain = Message.obtain();
                            obtain.what = 1;
                            HandlerC0981m2 handlerC0981m2 = f22995c;
                            if (handlerC0981m2 != null) {
                                handlerC0981m2.sendMessage(obtain);
                            }
                        }
                    }
                    kotlin.jvm.internal.r.f("u2", "TAG");
                    atomicBoolean.set(false);
                    i();
                }
                xj.e0 e0Var = xj.e0.f54843a;
            }
        } catch (Exception unused) {
            kotlin.jvm.internal.r.f("u2", "TAG");
        }
    }

    public static final void b(C1096u2 c1096u2, C0921i2 c0921i2) {
        c1096u2.getClass();
        LinkedHashMap linkedHashMap = f23002j;
        X1 x12 = (X1) linkedHashMap.get(Integer.valueOf(c0921i2.f22555a));
        if (x12 != null) {
            x12.a(c0921i2);
        }
        linkedHashMap.remove(Integer.valueOf(c0921i2.f22555a));
    }

    public static final void c(C1096u2 c1096u2, C0921i2 click) {
        c1096u2.getClass();
        int i10 = click.f22560f;
        if (i10 > 0) {
            click.f22560f = i10 - 1;
            click.f22561g = System.currentTimeMillis();
            C0936j2 b10 = Db.b();
            b10.getClass();
            kotlin.jvm.internal.r.g(click, "click");
            b10.b(click, "id = ?", new String[]{String.valueOf(click.f22555a)});
        }
    }

    public static final /* synthetic */ void a(C1096u2 c1096u2) {
        c1096u2.getClass();
        i();
    }

    public static /* synthetic */ void b(C1096u2 c1096u2, String str, boolean z10, X1 x12, InterfaceC0879f5 interfaceC0879f5, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            x12 = null;
        }
        c1096u2.b(str, z10, x12, interfaceC0879f5);
    }

    public static final void a() {
        C1096u2 c1096u2 = f22993a;
        try {
            TimeUnit timeUnit = TimeUnit.SECONDS;
            LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
            kotlin.jvm.internal.r.f("u2", "TAG");
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(5, 5, 5L, timeUnit, linkedBlockingQueue, new ThreadFactoryC1029p5("u2"));
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            f22994b = threadPoolExecutor;
            HandlerThread handlerThread = new HandlerThread("pingHandlerThread");
            f22996d = handlerThread;
            AbstractC1043q4.a(handlerThread, "pingHandlerThread");
            HandlerThread handlerThread2 = f22996d;
            kotlin.jvm.internal.r.d(handlerThread2);
            Looper looper = handlerThread2.getLooper();
            kotlin.jvm.internal.r.f(looper, "getLooper(...)");
            f22995c = new HandlerC0981m2(looper);
            LinkedHashMap linkedHashMap = K2.f21604a;
            Config a10 = I2.a("ads", Kb.b(), c1096u2);
            kotlin.jvm.internal.r.e(a10, "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig");
            f22999g = ((AdConfig) a10).getImaiConfig();
            Kb.f().a(new int[]{10, 11, 2, 1}, f23003k);
        } catch (Exception unused) {
            kotlin.jvm.internal.r.f("u2", "TAG");
        }
    }

    public final void b(final String url, final boolean z10, final X1 x12, final InterfaceC0879f5 interfaceC0879f5) {
        kotlin.jvm.internal.r.g(url, "url");
        W9 w92 = AbstractC1110v2.f23045a;
        AbstractC1110v2.a(new Runnable() { // from class: af.a7
            @Override // java.lang.Runnable
            public final void run() {
                C1096u2.b(url, z10, interfaceC0879f5, x12);
            }
        }, V9.f22024b);
    }

    public static final void b(String url, boolean z10, InterfaceC0879f5 interfaceC0879f5, X1 x12) {
        kotlin.jvm.internal.r.g(url, "$url");
        try {
            if (f22993a.g()) {
                AdConfig.ImaiConfig imaiConfig = f22999g;
                C0921i2 c0921i2 = new C0921i2(url, null, z10, false, (imaiConfig != null ? imaiConfig.getMaxRetries() : 0) + 1, 197);
                if (interfaceC0879f5 != null) {
                    kotlin.jvm.internal.r.f("u2", "TAG");
                    ((C0894g5) interfaceC0879f5).a("u2", "Received click (" + url + ") for pinging over HTTP");
                }
                a(c0921i2, x12, interfaceC0879f5);
            }
        } catch (Exception e10) {
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).b("u2", Ed.a(e10, AbstractC0940j6.a("u2", "TAG", "SDK encountered unexpected error in pinging click; ")));
            }
        }
    }

    public static final void c(String url, boolean z10, InterfaceC0879f5 interfaceC0879f5) {
        kotlin.jvm.internal.r.g(url, "$url");
        try {
            if (f22993a.g()) {
                AdConfig.ImaiConfig imaiConfig = f22999g;
                C0921i2 c0921i2 = new C0921i2(url, null, z10, true, (imaiConfig != null ? imaiConfig.getMaxRetries() : 0) + 1, 197);
                if (interfaceC0879f5 != null) {
                    kotlin.jvm.internal.r.f("u2", "TAG");
                    ((C0894g5) interfaceC0879f5).c("u2", "Received click (" + url + ") for pinging in WebView");
                }
                a(c0921i2, (X1) null, interfaceC0879f5);
            }
        } catch (Exception e10) {
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).b("u2", Ed.a(e10, AbstractC0940j6.a("u2", "TAG", "SDK encountered unexpected error in pinging click over WebView; ")));
            }
        }
    }

    public final void b(final String url, final boolean z10, final InterfaceC0879f5 interfaceC0879f5) {
        kotlin.jvm.internal.r.g(url, "url");
        W9 w92 = AbstractC1110v2.f23045a;
        AbstractC1110v2.a(new Runnable() { // from class: af.b7
            @Override // java.lang.Runnable
            public final void run() {
                C1096u2.c(url, z10, interfaceC0879f5);
            }
        }, V9.f22025c);
    }

    @Override // com.inmobi.media.J2
    public void a(Config config) {
        kotlin.jvm.internal.r.g(config, "config");
        AdConfig adConfig = config instanceof AdConfig ? (AdConfig) config : null;
        f22999g = adConfig != null ? adConfig.getImaiConfig() : null;
    }

    public final void a(String url, boolean z10, InterfaceC0879f5 interfaceC0879f5) {
        kotlin.jvm.internal.r.g(url, "url");
        a(url, z10, (X1) null, interfaceC0879f5);
    }

    public static /* synthetic */ void a(C1096u2 c1096u2, String str, boolean z10, X1 x12, InterfaceC0879f5 interfaceC0879f5, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            x12 = null;
        }
        c1096u2.a(str, z10, x12, interfaceC0879f5);
    }

    public final void a(final String url, final boolean z10, final X1 x12, final InterfaceC0879f5 interfaceC0879f5) {
        kotlin.jvm.internal.r.g(url, "url");
        W9 w92 = AbstractC1110v2.f23045a;
        AbstractC1110v2.a(new Runnable() { // from class: af.d7
            @Override // java.lang.Runnable
            public final void run() {
                C1096u2.a(url, z10, interfaceC0879f5, x12);
            }
        }, V9.f22025c);
    }

    public static final void a(String url, boolean z10, InterfaceC0879f5 interfaceC0879f5, X1 x12) {
        kotlin.jvm.internal.r.g(url, "$url");
        try {
            if (f22993a.g()) {
                AdConfig.ImaiConfig imaiConfig = f22999g;
                C0921i2 c0921i2 = new C0921i2(url, null, z10, false, (imaiConfig != null ? imaiConfig.getMaxRetries() : 0) + 1, 197);
                if (interfaceC0879f5 != null) {
                    kotlin.jvm.internal.r.f("u2", "TAG");
                    ((C0894g5) interfaceC0879f5).a("u2", "Received click (" + url + ") for pinging over HTTP");
                }
                a(c0921i2, x12, interfaceC0879f5);
            }
        } catch (Exception e10) {
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).b("u2", Ed.a(e10, AbstractC0940j6.a("u2", "TAG", "SDK encountered unexpected error in pinging click; ")));
            }
        }
    }

    public static /* synthetic */ void a(C1096u2 c1096u2, String str, Map map, boolean z10, X1 x12, V9 v92, InterfaceC0879f5 interfaceC0879f5, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            x12 = null;
        }
        c1096u2.a(str, map, z10, x12, v92, interfaceC0879f5);
    }

    public final void a(final String url, final Map<String, String> map, final boolean z10, final X1 x12, V9 priority, final InterfaceC0879f5 interfaceC0879f5) {
        kotlin.jvm.internal.r.g(url, "url");
        kotlin.jvm.internal.r.g(priority, "priority");
        W9 w92 = AbstractC1110v2.f23045a;
        AbstractC1110v2.a(new Runnable() { // from class: af.e7
            @Override // java.lang.Runnable
            public final void run() {
                C1096u2.a(url, map, z10, interfaceC0879f5, x12);
            }
        }, priority);
    }

    public static final void a(String url, Map map, boolean z10, InterfaceC0879f5 interfaceC0879f5, X1 x12) {
        kotlin.jvm.internal.r.g(url, "$url");
        try {
            if (f22993a.g()) {
                AdConfig.ImaiConfig imaiConfig = f22999g;
                C0921i2 c0921i2 = new C0921i2(url, map, z10, false, (imaiConfig != null ? imaiConfig.getMaxRetries() : 0) + 1, 193);
                if (interfaceC0879f5 != null) {
                    kotlin.jvm.internal.r.f("u2", "TAG");
                    ((C0894g5) interfaceC0879f5).a("u2", "Received click (" + url + ") for pinging over HTTP");
                }
                a(c0921i2, x12, interfaceC0879f5);
            }
        } catch (Exception e10) {
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).b("u2", Ed.a(e10, AbstractC0940j6.a("u2", "TAG", "SDK encountered unexpected error in pinging click; ")));
            }
            C1127w5 c1127w5 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
        }
    }

    public static void a(final C0921i2 click, X1 x12, final InterfaceC0879f5 interfaceC0879f5) {
        HandlerC0981m2 handlerC0981m2 = f22995c;
        if (handlerC0981m2 != null) {
            handlerC0981m2.f22698a = interfaceC0879f5;
        }
        if (interfaceC0879f5 != null) {
            kotlin.jvm.internal.r.f("u2", "TAG");
            ((C0894g5) interfaceC0879f5).c("u2", "record Click");
        }
        AdConfig.ImaiConfig imaiConfig = f22999g;
        if (imaiConfig != null) {
            C0936j2 b10 = Db.b();
            int maxDbEvents = imaiConfig.getMaxDbEvents();
            synchronized (b10) {
                kotlin.jvm.internal.r.g(click, "click");
                if (R1.a((R1) b10) >= maxDbEvents) {
                    kotlin.jvm.internal.r.f("j2", "TAG");
                    C0921i2 click2 = (C0921i2) b10.b("ts= (SELECT MIN(ts) FROM click LIMIT 1)", null);
                    if (click2 != null) {
                        kotlin.jvm.internal.r.f("j2", "TAG");
                        f22993a.a(click, "DB_OVERLOAD");
                        kotlin.jvm.internal.r.g(click2, "click");
                        b10.a("id = ?", new String[]{String.valueOf(click2.f22555a)});
                    }
                }
                b10.a(click);
            }
            if (x12 != null) {
                f23002j.put(Integer.valueOf(click.f22555a), x12);
            }
        }
        if (C1033p9.a(false) != null) {
            if (interfaceC0879f5 != null) {
                kotlin.jvm.internal.r.f("u2", "TAG");
                ((C0894g5) interfaceC0879f5).b("u2", "No network available. Saving click for later processing ...");
            }
            f22998f.set(false);
            i();
            return;
        }
        if (interfaceC0879f5 != null) {
            StringBuilder a10 = AbstractC0940j6.a("u2", "TAG", "submit click - ");
            a10.append(click.f22555a);
            ((C0894g5) interfaceC0879f5).a("u2", a10.toString());
        }
        ThreadPoolExecutor threadPoolExecutor = f22994b;
        if (threadPoolExecutor != null) {
            threadPoolExecutor.submit(new Runnable() { // from class: af.z6
                @Override // java.lang.Runnable
                public final void run() {
                    C1096u2.a(C0921i2.this, interfaceC0879f5);
                }
            });
        }
    }

    public static final void a(C0921i2 click, InterfaceC0879f5 interfaceC0879f5) {
        kotlin.jvm.internal.r.g(click, "$click");
        SystemClock.elapsedRealtime();
        if (click.f22559e) {
            if (interfaceC0879f5 != null) {
                kotlin.jvm.internal.r.f("u2", "TAG");
                ((C0894g5) interfaceC0879f5).c("u2", "ping in web view");
            }
            new C1011o2(f23005m, interfaceC0879f5).a(click);
            return;
        }
        if (interfaceC0879f5 != null) {
            kotlin.jvm.internal.r.f("u2", "TAG");
            ((C0894g5) interfaceC0879f5).c("u2", "ping in http executor");
        }
        new C1026p2(f23005m, interfaceC0879f5).a(click);
    }

    public final void a(C0921i2 click, String error) {
        kotlin.jvm.internal.r.g(click, "click");
        kotlin.jvm.internal.r.g(error, "error");
        LinkedHashMap linkedHashMap = f23002j;
        X1 x12 = (X1) linkedHashMap.get(Integer.valueOf(click.f22555a));
        if (x12 != null) {
            x12.a(click, error);
        }
        linkedHashMap.remove(Integer.valueOf(click.f22555a));
    }
}
