package com.bykv.vk.openvk.preload.geckox;

import android.content.Context;
import android.text.TextUtils;
import com.bykv.vk.openvk.preload.geckox.net.INetWork;
import com.bykv.vk.openvk.preload.geckox.statistic.IStatisticMonitor;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
/* compiled from: GeckoConfig.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: q  reason: collision with root package name */
    private static IThreadPoolCallback f10409q;

    /* renamed from: r  reason: collision with root package name */
    private static ThreadPoolExecutor f10410r;

    /* renamed from: a  reason: collision with root package name */
    private final Context f10411a;

    /* renamed from: b  reason: collision with root package name */
    private final com.bykv.vk.openvk.preload.geckox.a.a.c f10412b;

    /* renamed from: c  reason: collision with root package name */
    private final IStatisticMonitor f10413c;

    /* renamed from: d  reason: collision with root package name */
    private final INetWork f10414d;

    /* renamed from: e  reason: collision with root package name */
    private final List<String> f10415e;

    /* renamed from: f  reason: collision with root package name */
    private final List<String> f10416f;

    /* renamed from: g  reason: collision with root package name */
    private final com.bykv.vk.openvk.preload.geckox.a.a.a f10417g;

    /* renamed from: h  reason: collision with root package name */
    private final Long f10418h;

    /* renamed from: i  reason: collision with root package name */
    private final String f10419i;

    /* renamed from: j  reason: collision with root package name */
    private final String f10420j;

    /* renamed from: k  reason: collision with root package name */
    private final String f10421k;

    /* renamed from: l  reason: collision with root package name */
    private final String f10422l;

    /* renamed from: m  reason: collision with root package name */
    private final String f10423m;

    /* renamed from: n  reason: collision with root package name */
    private final File f10424n;

    /* renamed from: o  reason: collision with root package name */
    private final boolean f10425o;

    /* renamed from: p  reason: collision with root package name */
    private JSONObject f10426p;

    /* compiled from: GeckoConfig.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private INetWork f10427a;

        /* renamed from: b  reason: collision with root package name */
        private List<String> f10428b;

        /* renamed from: c  reason: collision with root package name */
        private List<String> f10429c;

        /* renamed from: d  reason: collision with root package name */
        private Context f10430d;

        /* renamed from: e  reason: collision with root package name */
        private IStatisticMonitor f10431e;

        /* renamed from: f  reason: collision with root package name */
        private boolean f10432f = true;

        /* renamed from: g  reason: collision with root package name */
        private com.bykv.vk.openvk.preload.geckox.a.a.a f10433g;

        /* renamed from: h  reason: collision with root package name */
        private Long f10434h;

        /* renamed from: i  reason: collision with root package name */
        private String f10435i;

        /* renamed from: j  reason: collision with root package name */
        private String f10436j;

        /* renamed from: k  reason: collision with root package name */
        private String f10437k;

        /* renamed from: l  reason: collision with root package name */
        private File f10438l;

        public a(Context context) {
            this.f10430d = context.getApplicationContext();
        }

        public final a a(String... strArr) {
            this.f10429c = Arrays.asList(strArr);
            return this;
        }

        public final a b(String... strArr) {
            this.f10428b = Arrays.asList(strArr);
            return this;
        }

        public final a c(String str) {
            this.f10437k = str;
            return this;
        }

        public final a a(INetWork iNetWork) {
            this.f10427a = iNetWork;
            return this;
        }

        public final a b() {
            this.f10434h = 38L;
            return this;
        }

        public final a a(IStatisticMonitor iStatisticMonitor) {
            this.f10431e = iStatisticMonitor;
            return this;
        }

        public final a b(String str) {
            this.f10436j = str;
            return this;
        }

        public final a a() {
            this.f10432f = false;
            return this;
        }

        public final a a(com.bykv.vk.openvk.preload.geckox.a.a.a aVar) {
            this.f10433g = aVar;
            return this;
        }

        public final a a(String str) {
            this.f10435i = str;
            return this;
        }

        public final a a(File file) {
            this.f10438l = file;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ b(a aVar, byte b10) {
        this(aVar);
    }

    public static Executor g() {
        return p();
    }

    public static Executor h() {
        return p();
    }

    public static ExecutorService p() {
        ExecutorService executorService;
        IThreadPoolCallback iThreadPoolCallback = f10409q;
        if (iThreadPoolCallback != null) {
            executorService = iThreadPoolCallback.getThreadPool();
        } else {
            executorService = null;
        }
        if (executorService != null) {
            return executorService;
        }
        if (f10410r == null) {
            synchronized (b.class) {
                if (f10410r == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(2, 2, 20L, TimeUnit.SECONDS, new LinkedBlockingQueue());
                    f10410r = threadPoolExecutor;
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                }
            }
        }
        return f10410r;
    }

    public final Context a() {
        return this.f10411a;
    }

    public final com.bykv.vk.openvk.preload.geckox.a.a.a b() {
        return this.f10417g;
    }

    public final boolean c() {
        return this.f10425o;
    }

    public final List<String> d() {
        return this.f10416f;
    }

    public final List<String> e() {
        return this.f10415e;
    }

    public final JSONObject f() {
        return this.f10426p;
    }

    public final INetWork i() {
        return this.f10414d;
    }

    public final String j() {
        return this.f10421k;
    }

    public final long k() {
        return this.f10418h.longValue();
    }

    public final File l() {
        return this.f10424n;
    }

    public final String m() {
        return this.f10419i;
    }

    public final IStatisticMonitor n() {
        return this.f10413c;
    }

    public final String o() {
        return this.f10420j;
    }

    private b(a aVar) {
        Context context = aVar.f10430d;
        this.f10411a = context;
        if (context != null) {
            List<String> list = aVar.f10428b;
            this.f10415e = list;
            this.f10416f = aVar.f10429c;
            this.f10412b = null;
            this.f10417g = aVar.f10433g;
            Long l10 = aVar.f10434h;
            this.f10418h = l10;
            if (!TextUtils.isEmpty(aVar.f10435i)) {
                this.f10419i = aVar.f10435i;
            } else {
                this.f10419i = com.bykv.vk.openvk.preload.geckox.utils.a.a(context);
            }
            String str = aVar.f10436j;
            this.f10420j = str;
            this.f10422l = null;
            this.f10423m = null;
            if (aVar.f10438l != null) {
                this.f10424n = aVar.f10438l;
            } else {
                this.f10424n = new File(context.getFilesDir(), "gecko_offline_res_x");
            }
            String str2 = aVar.f10437k;
            this.f10421k = str2;
            if (!TextUtils.isEmpty(str2)) {
                if (list == null || list.isEmpty()) {
                    throw new IllegalArgumentException("access key empty");
                }
                if (l10 != null) {
                    if (!TextUtils.isEmpty(str)) {
                        this.f10414d = aVar.f10427a;
                        this.f10413c = aVar.f10431e;
                        this.f10425o = aVar.f10432f;
                        return;
                    }
                    throw new IllegalArgumentException("deviceId key empty");
                }
                throw new IllegalArgumentException("appId == null");
            }
            throw new IllegalArgumentException("host == null");
        }
        throw new IllegalArgumentException("context == null");
    }

    public final void a(JSONObject jSONObject) {
        this.f10426p = jSONObject;
    }

    public static void a(IThreadPoolCallback iThreadPoolCallback) {
        f10409q = iThreadPoolCallback;
    }
}
