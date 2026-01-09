package com.inmobi.media;

import android.content.Context;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import com.box.androidsdk.content.models.BoxEvent;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.media.C0948k;
import com.inmobi.media.C1053r1;
import com.squareup.picasso.Callback;
import com.squareup.picasso.RequestCreator;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
/* renamed from: com.inmobi.media.r1  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1053r1 implements J2 {

    /* renamed from: a  reason: collision with root package name */
    public static final C1053r1 f22864a;

    /* renamed from: b  reason: collision with root package name */
    public static final Object f22865b;

    /* renamed from: c  reason: collision with root package name */
    public static AdConfig.AssetCacheConfig f22866c;

    /* renamed from: d  reason: collision with root package name */
    public static AdConfig.VastVideoConfig f22867d;

    /* renamed from: e  reason: collision with root package name */
    public static final ExecutorService f22868e;

    /* renamed from: f  reason: collision with root package name */
    public static final ThreadPoolExecutor f22869f;

    /* renamed from: g  reason: collision with root package name */
    public static HandlerC0995n1 f22870g;

    /* renamed from: h  reason: collision with root package name */
    public static HandlerThread f22871h;

    /* renamed from: i  reason: collision with root package name */
    public static final AtomicBoolean f22872i;

    /* renamed from: j  reason: collision with root package name */
    public static final AtomicBoolean f22873j;

    /* renamed from: k  reason: collision with root package name */
    public static final ConcurrentHashMap f22874k;

    /* renamed from: l  reason: collision with root package name */
    public static final ArrayList f22875l;

    /* renamed from: m  reason: collision with root package name */
    public static final AtomicBoolean f22876m;

    /* renamed from: n  reason: collision with root package name */
    public static final C1025p1 f22877n;

    /* renamed from: o  reason: collision with root package name */
    public static final C1040q1 f22878o;

    static {
        C1053r1 c1053r1 = new C1053r1();
        f22864a = c1053r1;
        String simpleName = C1053r1.class.getSimpleName();
        f22865b = new Object();
        f22872i = new AtomicBoolean(false);
        f22873j = new AtomicBoolean(false);
        f22875l = new ArrayList();
        f22876m = new AtomicBoolean(true);
        f22877n = C1025p1.f22813a;
        LinkedHashMap linkedHashMap = K2.f21604a;
        Config a10 = I2.a("ads", Kb.b(), c1053r1);
        kotlin.jvm.internal.r.e(a10, "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig");
        AdConfig adConfig = (AdConfig) a10;
        f22866c = adConfig.getAssetCacheConfig();
        f22867d = adConfig.getVastVideo();
        ExecutorService newCachedThreadPool = Executors.newCachedThreadPool(new ThreadFactoryC1029p5(simpleName.concat("-AP")));
        kotlin.jvm.internal.r.f(newCachedThreadPool, "newCachedThreadPool(...)");
        f22868e = newCachedThreadPool;
        int i10 = AbstractC0983m4.f22705a;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 5L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadFactoryC1029p5(simpleName.concat("-AD")));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f22869f = threadPoolExecutor;
        HandlerThread handlerThread = new HandlerThread("assetFetcher");
        f22871h = handlerThread;
        AbstractC1043q4.a(handlerThread, "assetFetcher");
        HandlerThread handlerThread2 = f22871h;
        kotlin.jvm.internal.r.d(handlerThread2);
        Looper looper = handlerThread2.getLooper();
        kotlin.jvm.internal.r.f(looper, "getLooper(...)");
        f22870g = new HandlerC0995n1(looper, c1053r1);
        f22874k = new ConcurrentHashMap(2, 0.9f, 2);
        f22878o = new C1040q1();
    }

    @Override // com.inmobi.media.J2
    public final void a(Config config) {
        kotlin.jvm.internal.r.g(config, "config");
        if (config instanceof AdConfig) {
            AdConfig adConfig = (AdConfig) config;
            f22866c = adConfig.getAssetCacheConfig();
            f22867d = adConfig.getVastVideo();
            return;
        }
        f22866c = null;
        f22867d = null;
    }

    public final void b(C0933j c0933j) {
        String locationOnDisk = c0933j.f22592c;
        AdConfig.AssetCacheConfig assetCacheConfig = f22866c;
        if (locationOnDisk == null || locationOnDisk.length() == 0 || assetCacheConfig == null) {
            return;
        }
        File file = new File(locationOnDisk);
        long min = Math.min((c0933j.f22596g - c0933j.f22594e) + System.currentTimeMillis(), (assetCacheConfig.getTimeToLive() * 1000) + System.currentTimeMillis());
        int nextInt = new Random().nextInt() & Integer.MAX_VALUE;
        long currentTimeMillis = System.currentTimeMillis();
        long currentTimeMillis2 = System.currentTimeMillis();
        String url = c0933j.f22591b;
        int maxRetries = assetCacheConfig.getMaxRetries();
        long j10 = c0933j.f22597h;
        kotlin.jvm.internal.r.g(url, "url");
        kotlin.jvm.internal.r.g(locationOnDisk, "locationOnDisk");
        if (url == null) {
            url = "";
        }
        C0933j c0933j2 = new C0933j(nextInt, url, locationOnDisk, maxRetries, currentTimeMillis, currentTimeMillis2, min, j10);
        c0933j2.f22594e = System.currentTimeMillis();
        Db.a().a(c0933j2);
        long j11 = c0933j.f22594e;
        c0933j2.f22599j = AbstractC0963l.a(c0933j, file, j11, j11);
        c0933j2.f22598i = true;
        a(c0933j2, (byte) -1);
    }

    public final synchronized void c(String str) {
        int size = f22875l.size();
        for (int i10 = 0; i10 < size; i10++) {
            C0948k c0948k = (C0948k) f22875l.get(i10);
            Iterator it2 = c0948k.f22637h.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (kotlin.jvm.internal.r.b(((C1174za) it2.next()).f23180b, str)) {
                        c0948k.f22631b++;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
    }

    public final synchronized void d(String str) {
        int size = f22875l.size();
        for (int i10 = 0; i10 < size; i10++) {
            C0948k c0948k = (C0948k) f22875l.get(i10);
            Set set = c0948k.f22637h;
            HashSet hashSet = c0948k.f22634e;
            Iterator it2 = set.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                } else if (kotlin.jvm.internal.r.b(((C1174za) it2.next()).f23180b, str)) {
                    if (!hashSet.contains(str)) {
                        c0948k.f22634e.add(str);
                        c0948k.f22630a++;
                    }
                }
            }
        }
    }

    public final synchronized void e() {
        ArrayList arrayList = new ArrayList();
        int size = f22875l.size();
        for (int i10 = 0; i10 < size; i10++) {
            C0948k c0948k = (C0948k) f22875l.get(i10);
            if (c0948k.f22630a == c0948k.f22637h.size()) {
                try {
                    InterfaceC1067s1 interfaceC1067s1 = (InterfaceC1067s1) c0948k.f22633d.get();
                    if (interfaceC1067s1 != null) {
                        interfaceC1067s1.a(c0948k);
                    }
                    arrayList.add(c0948k);
                } catch (Exception e10) {
                    kotlin.jvm.internal.r.f("r1", "TAG");
                    C1127w5 c1127w5 = C1127w5.f23075a;
                    C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
                }
            }
        }
        b(arrayList);
    }

    public final synchronized void a(C0933j c0933j) {
        int size = f22875l.size();
        for (int i10 = 0; i10 < size; i10++) {
            C0948k c0948k = (C0948k) f22875l.get(i10);
            Iterator it2 = c0948k.f22637h.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                } else if (kotlin.jvm.internal.r.b(((C1174za) it2.next()).f23180b, c0933j.f22591b)) {
                    if (!c0948k.f22636g.contains(c0933j)) {
                        c0948k.f22636g.add(c0933j);
                    }
                }
            }
        }
    }

    public final void c() {
        if (f22876m.get()) {
            f22873j.set(false);
            if (C1033p9.a(false) != null) {
                C0911h7 f10 = Kb.f();
                C1025p1 c1025p1 = f22877n;
                f10.a(c1025p1);
                Kb.f().a(new int[]{10, 2, 1}, c1025p1);
                return;
            }
            synchronized (f22865b) {
                if (f22872i.compareAndSet(false, true)) {
                    if (f22871h == null) {
                        HandlerThread handlerThread = new HandlerThread("assetFetcher");
                        f22871h = handlerThread;
                        AbstractC1043q4.a(handlerThread, "assetFetcher");
                    }
                    if (f22870g == null) {
                        HandlerThread handlerThread2 = f22871h;
                        kotlin.jvm.internal.r.d(handlerThread2);
                        Looper looper = handlerThread2.getLooper();
                        kotlin.jvm.internal.r.f(looper, "getLooper(...)");
                        f22870g = new HandlerC0995n1(looper, this);
                    }
                    if (Db.a().b().isEmpty()) {
                        kotlin.jvm.internal.r.f("r1", "TAG");
                        d();
                    } else {
                        kotlin.jvm.internal.r.f("r1", "TAG");
                        C0911h7 f11 = Kb.f();
                        C1025p1 c1025p12 = f22877n;
                        f11.a(c1025p12);
                        Kb.f().a(new int[]{10, 2, 1}, c1025p12);
                        HandlerC0995n1 handlerC0995n1 = f22870g;
                        kotlin.jvm.internal.r.d(handlerC0995n1);
                        handlerC0995n1.sendEmptyMessage(1);
                    }
                }
                xj.e0 e0Var = xj.e0.f54843a;
            }
        }
    }

    public static void d() {
        if (f22876m.get()) {
            synchronized (f22865b) {
                f22872i.set(false);
                f22874k.clear();
                HandlerThread handlerThread = f22871h;
                if (handlerThread != null) {
                    handlerThread.getLooper().quit();
                    handlerThread.interrupt();
                    f22871h = null;
                    f22870g = null;
                }
                xj.e0 e0Var = xj.e0.f54843a;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x0159, code lost:
        r18 = r14;
        r1.flush();
        r3.disconnect();
        r12 = android.os.SystemClock.elapsedRealtime();
        r7 = new com.inmobi.media.C0988m9();
        r7.f22722e = r3.getHeaderFields();
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0170, code lost:
        r14 = r1;
        r15 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0178, code lost:
        r20.f22599j = com.inmobi.media.AbstractC0963l.a(r20, r11, r18, r12);
        r20.f22600k = r12 - r18;
        r1 = r8.f22695a;
        r2 = r11.getAbsolutePath();
        kotlin.jvm.internal.r.f(r2, "getAbsolutePath(...)");
        r1.a(r7, r2, r20);
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0193, code lost:
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0198, code lost:
        r1 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0199, code lost:
        r2 = r15;
        r1 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x019c, code lost:
        r2 = r14;
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x019f, code lost:
        r2 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01a2, code lost:
        r2 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x01a5, code lost:
        r2 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01a8, code lost:
        r2 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01ab, code lost:
        r2 = r14;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v22, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28, types: [java.io.BufferedOutputStream] */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v43 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.io.Closeable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean a(com.inmobi.media.C0933j r20, com.inmobi.media.InterfaceC0965l1 r21) {
        /*
            Method dump skipped, instructions count: 581
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C1053r1.a(com.inmobi.media.j, com.inmobi.media.l1):boolean");
    }

    public final synchronized void b(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            f22875l.remove(arrayList.get(i10));
        }
    }

    public static void b() {
        ArrayList a10 = Db.a().a();
        long j10 = 0;
        if (!a10.isEmpty()) {
            Iterator it2 = a10.iterator();
            while (it2.hasNext()) {
                String str = ((C0933j) it2.next()).f22592c;
                if (str != null) {
                    j10 += new File(str).length();
                }
            }
        }
        AdConfig.AssetCacheConfig assetCacheConfig = f22866c;
        xj.e0 e0Var = null;
        if (assetCacheConfig != null) {
            kotlin.jvm.internal.r.f("r1", "TAG");
            assetCacheConfig.getMaxCacheSize();
            kotlin.jvm.internal.r.f("r1", "TAG");
            if (j10 > assetCacheConfig.getMaxCacheSize()) {
                C0950k1 a11 = Db.a();
                a11.getClass();
                ArrayList a12 = R1.a(a11, null, null, null, null, "ts ASC ", 1, 15);
                C0933j asset = a12.isEmpty() ? null : (C0933j) a12.get(0);
                if (asset != null) {
                    if (f22876m.get()) {
                        C0950k1 a13 = Db.a();
                        a13.getClass();
                        kotlin.jvm.internal.r.g(asset, "asset");
                        a13.a("id = ?", new String[]{String.valueOf(asset.f22590a)});
                        String str2 = asset.f22592c;
                        if (str2 != null) {
                            File file = new File(str2);
                            if (file.exists()) {
                                file.delete();
                            }
                        }
                    }
                    b();
                }
            }
            e0Var = xj.e0.f54843a;
        }
        if (e0Var == null) {
            kotlin.jvm.internal.r.f("r1", "TAG");
        }
    }

    public static final void b(C0948k assetBatch) {
        kotlin.jvm.internal.r.g(assetBatch, "$assetBatch");
        synchronized (f22864a) {
            ArrayList arrayList = f22875l;
            if (!arrayList.contains(assetBatch)) {
                arrayList.add(assetBatch);
            }
        }
        kotlin.jvm.internal.r.f("r1", "TAG");
        assetBatch.f22637h.size();
        for (C1174za c1174za : assetBatch.f22637h) {
            String str = c1174za.f23180b;
            C1053r1 c1053r1 = f22864a;
            kotlin.jvm.internal.r.f("r1", "TAG");
            C0933j a10 = Db.a().a(str);
            if (a10 != null && a10.a()) {
                kotlin.jvm.internal.r.f("r1", "TAG");
                c1053r1.b(a10);
            } else {
                a(str);
            }
        }
    }

    public static final void b(C0948k assetBatch, String adType) {
        kotlin.jvm.internal.r.g(assetBatch, "$assetBatch");
        kotlin.jvm.internal.r.g(adType, "$adType");
        synchronized (f22864a) {
            ArrayList arrayList = f22875l;
            if (!arrayList.contains(assetBatch)) {
                arrayList.add(assetBatch);
            }
        }
        kotlin.jvm.internal.r.f("r1", "TAG");
        assetBatch.f22637h.size();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (C1174za c1174za : assetBatch.f22637h) {
            String str = c1174za.f23180b;
            int length = str.length() - 1;
            int i10 = 0;
            boolean z10 = false;
            while (i10 <= length) {
                boolean z11 = kotlin.jvm.internal.r.i(str.charAt(!z10 ? i10 : length), 32) <= 0;
                if (z10) {
                    if (!z11) {
                        break;
                    }
                    length--;
                } else if (z11) {
                    i10++;
                } else {
                    z10 = true;
                }
            }
            if (str.subSequence(i10, length + 1).toString().length() > 0 && c1174za.f23179a == 2) {
                arrayList2.add(c1174za.f23180b);
            } else {
                arrayList3.add(c1174za.f23180b);
            }
        }
        CountDownLatch countDownLatch = new CountDownLatch(arrayList2.size());
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            String str2 = (String) it2.next();
            try {
                kotlin.jvm.internal.r.f("r1", "TAG");
                long elapsedRealtime = SystemClock.elapsedRealtime();
                Context d10 = Kb.d();
                if (d10 != null) {
                    R9 r92 = R9.f21935a;
                    RequestCreator load = r92.a(d10).load(str2);
                    Object a10 = r92.a(new C1010o1(countDownLatch, str2, elapsedRealtime, adType));
                    load.fetch(a10 instanceof Callback ? (Callback) a10 : null);
                }
            } catch (Exception unused) {
                countDownLatch.countDown();
            }
        }
        try {
            countDownLatch.await();
            kotlin.jvm.internal.r.f("r1", "TAG");
        } catch (InterruptedException unused2) {
        }
        C1053r1 c1053r1 = f22864a;
        c1053r1.e();
        c1053r1.a((byte) 0);
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            String str3 = (String) it3.next();
            C1053r1 c1053r12 = f22864a;
            kotlin.jvm.internal.r.f("r1", "TAG");
            C0933j a11 = Db.a().a(str3);
            if (a11 != null && a11.a()) {
                kotlin.jvm.internal.r.f("r1", "TAG");
                c1053r12.b(a11);
            } else {
                a(str3);
            }
        }
    }

    public final synchronized void a(C0933j c0933j, byte b10) {
        a(c0933j);
        f22874k.remove(c0933j.f22591b);
        if (b10 == -1) {
            d(c0933j.f22591b);
            e();
            return;
        }
        c(c0933j.f22591b);
        a(b10);
    }

    public static final void b(String remoteUrl) {
        kotlin.jvm.internal.r.g(remoteUrl, "$remoteUrl");
        C0933j a10 = Db.a().a(remoteUrl);
        if (a10 != null) {
            if (a10.a()) {
                f22864a.b(a10);
            } else if (a(a10, f22878o)) {
                kotlin.jvm.internal.r.f("r1", "TAG");
            } else {
                kotlin.jvm.internal.r.f("r1", "TAG");
            }
        }
    }

    public final synchronized void a(byte b10) {
        ArrayList arrayList = new ArrayList();
        int size = f22875l.size();
        for (int i10 = 0; i10 < size; i10++) {
            C0948k c0948k = (C0948k) f22875l.get(i10);
            if (c0948k.f22631b > 0) {
                try {
                    InterfaceC1067s1 interfaceC1067s1 = (InterfaceC1067s1) c0948k.f22633d.get();
                    if (interfaceC1067s1 != null) {
                        interfaceC1067s1.a(c0948k, b10);
                    }
                    arrayList.add(c0948k);
                } catch (Exception e10) {
                    kotlin.jvm.internal.r.f("r1", "TAG");
                    C1127w5 c1127w5 = C1127w5.f23075a;
                    C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
                }
            }
        }
        b(arrayList);
    }

    public static void a() {
        if (f22876m.get()) {
            synchronized (f22865b) {
                ArrayList a10 = Db.a().a();
                if (a10.isEmpty()) {
                    return;
                }
                Iterator it2 = a10.iterator();
                while (it2.hasNext()) {
                    C0933j asset = (C0933j) it2.next();
                    asset.getClass();
                    if (System.currentTimeMillis() > asset.f22596g && f22876m.get()) {
                        C0950k1 a11 = Db.a();
                        a11.getClass();
                        kotlin.jvm.internal.r.g(asset, "asset");
                        a11.a("id = ?", new String[]{String.valueOf(asset.f22590a)});
                        String str = asset.f22592c;
                        if (str != null) {
                            File file = new File(str);
                            if (file.exists()) {
                                file.delete();
                            }
                        }
                    }
                }
                b();
                a(a10);
                xj.e0 e0Var = xj.e0.f54843a;
            }
        }
    }

    public static void a(ArrayList arrayList) {
        File[] listFiles;
        File b10 = Kb.f21625a.b(Kb.d());
        if (!b10.exists() || (listFiles = b10.listFiles()) == null) {
            return;
        }
        for (File file : listFiles) {
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (kotlin.jvm.internal.r.b(file.getAbsolutePath(), ((C0933j) it2.next()).f22592c)) {
                        break;
                    }
                } else {
                    kotlin.jvm.internal.r.f("r1", "TAG");
                    file.getAbsolutePath();
                    file.delete();
                    break;
                }
            }
        }
    }

    public static void a(final C0948k assetBatch) {
        kotlin.jvm.internal.r.g(assetBatch, "assetBatch");
        if (f22876m.get()) {
            f22868e.execute(new Runnable() { // from class: af.n6
                @Override // java.lang.Runnable
                public final void run() {
                    C1053r1.b(C0948k.this);
                }
            });
        }
    }

    public static void a(final C0948k assetBatch, final String adType) {
        kotlin.jvm.internal.r.g(assetBatch, "assetBatch");
        kotlin.jvm.internal.r.g(adType, "adType");
        if (f22876m.get()) {
            f22868e.execute(new Runnable() { // from class: af.o6
                @Override // java.lang.Runnable
                public final void run() {
                    C1053r1.b(C0948k.this, adType);
                }
            });
        }
    }

    public static void a(final String url) {
        C0933j asset;
        AdConfig.AssetCacheConfig assetCacheConfig = f22866c;
        if (assetCacheConfig != null) {
            int nextInt = Integer.MAX_VALUE & new Random().nextInt();
            long currentTimeMillis = System.currentTimeMillis();
            long currentTimeMillis2 = System.currentTimeMillis();
            int maxRetries = assetCacheConfig.getMaxRetries();
            long timeToLive = assetCacheConfig.getTimeToLive();
            kotlin.jvm.internal.r.g(url, "url");
            asset = new C0933j(nextInt, url == null ? "" : url, null, maxRetries, currentTimeMillis, currentTimeMillis2, System.currentTimeMillis() + timeToLive, 0L);
        } else {
            asset = null;
        }
        if (Db.a().a(url) == null && asset != null) {
            C0950k1 a10 = Db.a();
            synchronized (a10) {
                kotlin.jvm.internal.r.g(asset, "asset");
                a10.a(asset, "url = ?", new String[]{asset.f22591b});
            }
        }
        f22869f.execute(new Runnable() { // from class: af.m6
            @Override // java.lang.Runnable
            public final void run() {
                C1053r1.b(url);
            }
        });
    }
}
