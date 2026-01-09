package com.iab.omid.library.bytedance2.walking;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.iab.omid.library.bytedance2.processor.a;
import com.iab.omid.library.bytedance2.utils.f;
import com.iab.omid.library.bytedance2.utils.h;
import com.iab.omid.library.bytedance2.walking.a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public class TreeWalker implements a.InterfaceC0384a {

    /* renamed from: i  reason: collision with root package name */
    private static TreeWalker f20769i = new TreeWalker();

    /* renamed from: j  reason: collision with root package name */
    private static Handler f20770j = new Handler(Looper.getMainLooper());

    /* renamed from: k  reason: collision with root package name */
    private static Handler f20771k = null;

    /* renamed from: l  reason: collision with root package name */
    private static final Runnable f20772l = new b();

    /* renamed from: m  reason: collision with root package name */
    private static final Runnable f20773m = new c();

    /* renamed from: b  reason: collision with root package name */
    private int f20775b;

    /* renamed from: h  reason: collision with root package name */
    private long f20781h;

    /* renamed from: a  reason: collision with root package name */
    private List<TreeWalkerTimeLogger> f20774a = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private boolean f20776c = false;

    /* renamed from: d  reason: collision with root package name */
    private final List<com.iab.omid.library.bytedance2.weakreference.a> f20777d = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    private com.iab.omid.library.bytedance2.walking.a f20779f = new com.iab.omid.library.bytedance2.walking.a();

    /* renamed from: e  reason: collision with root package name */
    private com.iab.omid.library.bytedance2.processor.b f20778e = new com.iab.omid.library.bytedance2.processor.b();

    /* renamed from: g  reason: collision with root package name */
    private com.iab.omid.library.bytedance2.walking.b f20780g = new com.iab.omid.library.bytedance2.walking.b(new com.iab.omid.library.bytedance2.walking.async.c());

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
            TreeWalker.this.f20780g.b();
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
            if (TreeWalker.f20771k != null) {
                TreeWalker.f20771k.post(TreeWalker.f20772l);
                TreeWalker.f20771k.postDelayed(TreeWalker.f20773m, 200L);
            }
        }
    }

    TreeWalker() {
    }

    private void d() {
        a(f.b() - this.f20781h);
    }

    private void e() {
        this.f20775b = 0;
        this.f20777d.clear();
        this.f20776c = false;
        Iterator<com.iab.omid.library.bytedance2.adsession.a> it2 = com.iab.omid.library.bytedance2.internal.c.c().a().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            } else if (it2.next().e()) {
                this.f20776c = true;
                break;
            }
        }
        this.f20781h = f.b();
    }

    public static TreeWalker getInstance() {
        return f20769i;
    }

    private void i() {
        if (f20771k == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            f20771k = handler;
            handler.post(f20772l);
            f20771k.postDelayed(f20773m, 200L);
        }
    }

    private void k() {
        Handler handler = f20771k;
        if (handler != null) {
            handler.removeCallbacks(f20773m);
            f20771k = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        e();
        f();
        d();
    }

    public void addTimeLogger(TreeWalkerTimeLogger treeWalkerTimeLogger) {
        if (!this.f20774a.contains(treeWalkerTimeLogger)) {
            this.f20774a.add(treeWalkerTimeLogger);
        }
    }

    void f() {
        this.f20779f.e();
        long b10 = f.b();
        com.iab.omid.library.bytedance2.processor.a a10 = this.f20778e.a();
        if (this.f20779f.b().size() > 0) {
            Iterator<String> it2 = this.f20779f.b().iterator();
            while (it2.hasNext()) {
                String next = it2.next();
                JSONObject a11 = a10.a(null);
                a(next, this.f20779f.a(next), a11);
                com.iab.omid.library.bytedance2.utils.c.b(a11);
                HashSet<String> hashSet = new HashSet<>();
                hashSet.add(next);
                this.f20780g.a(a11, hashSet, b10);
            }
        }
        if (this.f20779f.c().size() > 0) {
            JSONObject a12 = a10.a(null);
            a(null, a10, a12, com.iab.omid.library.bytedance2.walking.c.PARENT_VIEW, false);
            com.iab.omid.library.bytedance2.utils.c.b(a12);
            this.f20780g.b(a12, this.f20779f.c(), b10);
            if (this.f20776c) {
                for (com.iab.omid.library.bytedance2.adsession.a aVar : com.iab.omid.library.bytedance2.internal.c.c().a()) {
                    aVar.a(this.f20777d);
                }
            }
        } else {
            this.f20780g.b();
        }
        this.f20779f.a();
    }

    public void g() {
        k();
    }

    public void h() {
        i();
    }

    public void j() {
        g();
        this.f20774a.clear();
        f20770j.post(new a());
    }

    public void removeTimeLogger(TreeWalkerTimeLogger treeWalkerTimeLogger) {
        if (this.f20774a.contains(treeWalkerTimeLogger)) {
            this.f20774a.remove(treeWalkerTimeLogger);
        }
    }

    private void a(long j10) {
        if (this.f20774a.size() > 0) {
            for (TreeWalkerTimeLogger treeWalkerTimeLogger : this.f20774a) {
                treeWalkerTimeLogger.onTreeProcessed(this.f20775b, TimeUnit.NANOSECONDS.toMillis(j10));
                if (treeWalkerTimeLogger instanceof TreeWalkerNanoTimeLogger) {
                    ((TreeWalkerNanoTimeLogger) treeWalkerTimeLogger).onTreeProcessedNano(this.f20775b, j10);
                }
            }
        }
    }

    private boolean b(View view, JSONObject jSONObject) {
        String d10 = this.f20779f.d(view);
        if (d10 != null) {
            com.iab.omid.library.bytedance2.utils.c.a(jSONObject, d10);
            com.iab.omid.library.bytedance2.utils.c.a(jSONObject, Boolean.valueOf(this.f20779f.f(view)));
            this.f20779f.d();
            return true;
        }
        return false;
    }

    private void a(View view, com.iab.omid.library.bytedance2.processor.a aVar, JSONObject jSONObject, com.iab.omid.library.bytedance2.walking.c cVar, boolean z10) {
        aVar.a(view, jSONObject, this, cVar == com.iab.omid.library.bytedance2.walking.c.PARENT_VIEW, z10);
    }

    @Override // com.iab.omid.library.bytedance2.processor.a.InterfaceC0384a
    public void a(View view, com.iab.omid.library.bytedance2.processor.a aVar, JSONObject jSONObject, boolean z10) {
        com.iab.omid.library.bytedance2.walking.c e10;
        if (h.d(view) && (e10 = this.f20779f.e(view)) != com.iab.omid.library.bytedance2.walking.c.UNDERLYING_VIEW) {
            JSONObject a10 = aVar.a(view);
            com.iab.omid.library.bytedance2.utils.c.a(jSONObject, a10);
            if (!b(view, a10)) {
                boolean z11 = z10 || a(view, a10);
                if (this.f20776c && e10 == com.iab.omid.library.bytedance2.walking.c.OBSTRUCTION_VIEW && !z11) {
                    this.f20777d.add(new com.iab.omid.library.bytedance2.weakreference.a(view));
                }
                a(view, aVar, a10, e10, z11);
            }
            this.f20775b++;
        }
    }

    private void a(String str, View view, JSONObject jSONObject) {
        com.iab.omid.library.bytedance2.processor.a b10 = this.f20778e.b();
        String b11 = this.f20779f.b(str);
        if (b11 != null) {
            JSONObject a10 = b10.a(view);
            com.iab.omid.library.bytedance2.utils.c.a(a10, str);
            com.iab.omid.library.bytedance2.utils.c.b(a10, b11);
            com.iab.omid.library.bytedance2.utils.c.a(jSONObject, a10);
        }
    }

    private boolean a(View view, JSONObject jSONObject) {
        a.C0386a c10 = this.f20779f.c(view);
        if (c10 != null) {
            com.iab.omid.library.bytedance2.utils.c.a(jSONObject, c10);
            return true;
        }
        return false;
    }
}
