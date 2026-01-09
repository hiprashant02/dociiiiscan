package com.iab.omid.library.inmobi.walking;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.iab.omid.library.inmobi.internal.j;
import com.iab.omid.library.inmobi.processor.a;
import com.iab.omid.library.inmobi.utils.f;
import com.iab.omid.library.inmobi.utils.h;
import com.iab.omid.library.inmobi.walking.a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public class TreeWalker implements a.InterfaceC0388a {

    /* renamed from: i  reason: collision with root package name */
    private static TreeWalker f20903i = new TreeWalker();

    /* renamed from: j  reason: collision with root package name */
    private static Handler f20904j = new Handler(Looper.getMainLooper());

    /* renamed from: k  reason: collision with root package name */
    private static Handler f20905k = null;

    /* renamed from: l  reason: collision with root package name */
    private static final Runnable f20906l = new b();

    /* renamed from: m  reason: collision with root package name */
    private static final Runnable f20907m = new c();

    /* renamed from: b  reason: collision with root package name */
    private int f20909b;

    /* renamed from: h  reason: collision with root package name */
    private long f20915h;

    /* renamed from: a  reason: collision with root package name */
    private List<TreeWalkerTimeLogger> f20908a = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private boolean f20910c = false;

    /* renamed from: d  reason: collision with root package name */
    private final List<com.iab.omid.library.inmobi.weakreference.a> f20911d = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    private com.iab.omid.library.inmobi.walking.a f20913f = new com.iab.omid.library.inmobi.walking.a();

    /* renamed from: e  reason: collision with root package name */
    private com.iab.omid.library.inmobi.processor.b f20912e = new com.iab.omid.library.inmobi.processor.b();

    /* renamed from: g  reason: collision with root package name */
    private com.iab.omid.library.inmobi.walking.b f20914g = new com.iab.omid.library.inmobi.walking.b(new com.iab.omid.library.inmobi.walking.async.c());

    /* loaded from: classes2.dex */
    public interface TreeWalkerNanoTimeLogger extends TreeWalkerTimeLogger {
        void onTreeProcessedNano(int i10, long j10);
    }

    /* loaded from: classes2.dex */
    public interface TreeWalkerTimeLogger {
        void onTreeProcessed(int i10, long j10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TreeWalker.this.f20914g.b();
        }
    }

    /* loaded from: classes2.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TreeWalker.getInstance().l();
        }
    }

    /* loaded from: classes2.dex */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TreeWalker.f20905k != null) {
                TreeWalker.f20905k.post(TreeWalker.f20906l);
                TreeWalker.f20905k.postDelayed(TreeWalker.f20907m, 200L);
            }
        }
    }

    TreeWalker() {
    }

    private void d() {
        a(f.b() - this.f20915h);
    }

    private void e() {
        this.f20909b = 0;
        this.f20911d.clear();
        this.f20910c = false;
        Iterator<com.iab.omid.library.inmobi.adsession.a> it2 = com.iab.omid.library.inmobi.internal.c.c().a().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            } else if (it2.next().e()) {
                this.f20910c = true;
                break;
            }
        }
        this.f20915h = f.b();
    }

    public static TreeWalker getInstance() {
        return f20903i;
    }

    private void i() {
        if (f20905k == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            f20905k = handler;
            handler.post(f20906l);
            f20905k.postDelayed(f20907m, 200L);
        }
    }

    private void k() {
        Handler handler = f20905k;
        if (handler != null) {
            handler.removeCallbacks(f20907m);
            f20905k = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        e();
        f();
        d();
        j.b().a();
    }

    public void addTimeLogger(TreeWalkerTimeLogger treeWalkerTimeLogger) {
        if (!this.f20908a.contains(treeWalkerTimeLogger)) {
            this.f20908a.add(treeWalkerTimeLogger);
        }
    }

    void f() {
        this.f20913f.e();
        long b10 = f.b();
        com.iab.omid.library.inmobi.processor.a a10 = this.f20912e.a();
        if (this.f20913f.b().size() > 0) {
            Iterator<String> it2 = this.f20913f.b().iterator();
            while (it2.hasNext()) {
                String next = it2.next();
                JSONObject a11 = a10.a(null);
                a(next, this.f20913f.a(next), a11);
                com.iab.omid.library.inmobi.utils.c.b(a11);
                HashSet<String> hashSet = new HashSet<>();
                hashSet.add(next);
                this.f20914g.a(a11, hashSet, b10);
            }
        }
        if (this.f20913f.c().size() > 0) {
            JSONObject a12 = a10.a(null);
            a(null, a10, a12, com.iab.omid.library.inmobi.walking.c.PARENT_VIEW, false);
            com.iab.omid.library.inmobi.utils.c.b(a12);
            this.f20914g.b(a12, this.f20913f.c(), b10);
            if (this.f20910c) {
                for (com.iab.omid.library.inmobi.adsession.a aVar : com.iab.omid.library.inmobi.internal.c.c().a()) {
                    aVar.a(this.f20911d);
                }
            }
        } else {
            this.f20914g.b();
        }
        this.f20913f.a();
    }

    public void g() {
        k();
    }

    public void h() {
        i();
    }

    public void j() {
        g();
        this.f20908a.clear();
        f20904j.post(new a());
    }

    public void removeTimeLogger(TreeWalkerTimeLogger treeWalkerTimeLogger) {
        if (this.f20908a.contains(treeWalkerTimeLogger)) {
            this.f20908a.remove(treeWalkerTimeLogger);
        }
    }

    private void a(long j10) {
        if (this.f20908a.size() > 0) {
            for (TreeWalkerTimeLogger treeWalkerTimeLogger : this.f20908a) {
                treeWalkerTimeLogger.onTreeProcessed(this.f20909b, TimeUnit.NANOSECONDS.toMillis(j10));
                if (treeWalkerTimeLogger instanceof TreeWalkerNanoTimeLogger) {
                    ((TreeWalkerNanoTimeLogger) treeWalkerTimeLogger).onTreeProcessedNano(this.f20909b, j10);
                }
            }
        }
    }

    private boolean b(View view, JSONObject jSONObject) {
        String c10 = this.f20913f.c(view);
        if (c10 != null) {
            com.iab.omid.library.inmobi.utils.c.a(jSONObject, c10);
            com.iab.omid.library.inmobi.utils.c.a(jSONObject, Boolean.valueOf(this.f20913f.e(view)));
            com.iab.omid.library.inmobi.utils.c.b(jSONObject, Boolean.valueOf(this.f20913f.c(c10)));
            this.f20913f.d();
            return true;
        }
        return false;
    }

    private void a(View view, com.iab.omid.library.inmobi.processor.a aVar, JSONObject jSONObject, com.iab.omid.library.inmobi.walking.c cVar, boolean z10) {
        aVar.a(view, jSONObject, this, cVar == com.iab.omid.library.inmobi.walking.c.PARENT_VIEW, z10);
    }

    @Override // com.iab.omid.library.inmobi.processor.a.InterfaceC0388a
    public void a(View view, com.iab.omid.library.inmobi.processor.a aVar, JSONObject jSONObject, boolean z10) {
        com.iab.omid.library.inmobi.walking.c d10;
        if (h.f(view) && (d10 = this.f20913f.d(view)) != com.iab.omid.library.inmobi.walking.c.UNDERLYING_VIEW) {
            JSONObject a10 = aVar.a(view);
            com.iab.omid.library.inmobi.utils.c.a(jSONObject, a10);
            if (!b(view, a10)) {
                boolean z11 = z10 || a(view, a10);
                if (this.f20910c && d10 == com.iab.omid.library.inmobi.walking.c.OBSTRUCTION_VIEW && !z11) {
                    this.f20911d.add(new com.iab.omid.library.inmobi.weakreference.a(view));
                }
                a(view, aVar, a10, d10, z11);
            }
            this.f20909b++;
        }
    }

    private void a(String str, View view, JSONObject jSONObject) {
        com.iab.omid.library.inmobi.processor.a b10 = this.f20912e.b();
        String b11 = this.f20913f.b(str);
        if (b11 != null) {
            JSONObject a10 = b10.a(view);
            com.iab.omid.library.inmobi.utils.c.a(a10, str);
            com.iab.omid.library.inmobi.utils.c.b(a10, b11);
            com.iab.omid.library.inmobi.utils.c.a(jSONObject, a10);
        }
    }

    private boolean a(View view, JSONObject jSONObject) {
        a.C0390a b10 = this.f20913f.b(view);
        if (b10 != null) {
            com.iab.omid.library.inmobi.utils.c.a(jSONObject, b10);
            return true;
        }
        return false;
    }
}
