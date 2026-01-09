package com.iab.omid.library.ironsrc.walking;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.iab.omid.library.ironsrc.internal.j;
import com.iab.omid.library.ironsrc.processor.a;
import com.iab.omid.library.ironsrc.utils.f;
import com.iab.omid.library.ironsrc.utils.h;
import com.iab.omid.library.ironsrc.walking.a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public class TreeWalker implements a.InterfaceC0392a {

    /* renamed from: i  reason: collision with root package name */
    private static TreeWalker f21038i = new TreeWalker();

    /* renamed from: j  reason: collision with root package name */
    private static Handler f21039j = new Handler(Looper.getMainLooper());

    /* renamed from: k  reason: collision with root package name */
    private static Handler f21040k = null;

    /* renamed from: l  reason: collision with root package name */
    private static final Runnable f21041l = new b();

    /* renamed from: m  reason: collision with root package name */
    private static final Runnable f21042m = new c();

    /* renamed from: b  reason: collision with root package name */
    private int f21044b;

    /* renamed from: h  reason: collision with root package name */
    private long f21050h;

    /* renamed from: a  reason: collision with root package name */
    private List<TreeWalkerTimeLogger> f21043a = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private boolean f21045c = false;

    /* renamed from: d  reason: collision with root package name */
    private final List<com.iab.omid.library.ironsrc.weakreference.a> f21046d = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    private com.iab.omid.library.ironsrc.walking.a f21048f = new com.iab.omid.library.ironsrc.walking.a();

    /* renamed from: e  reason: collision with root package name */
    private com.iab.omid.library.ironsrc.processor.b f21047e = new com.iab.omid.library.ironsrc.processor.b();

    /* renamed from: g  reason: collision with root package name */
    private com.iab.omid.library.ironsrc.walking.b f21049g = new com.iab.omid.library.ironsrc.walking.b(new com.iab.omid.library.ironsrc.walking.async.c());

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
            TreeWalker.this.f21049g.b();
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
            if (TreeWalker.f21040k != null) {
                TreeWalker.f21040k.post(TreeWalker.f21041l);
                TreeWalker.f21040k.postDelayed(TreeWalker.f21042m, 200L);
            }
        }
    }

    TreeWalker() {
    }

    private void d() {
        a(f.b() - this.f21050h);
    }

    private void e() {
        this.f21044b = 0;
        this.f21046d.clear();
        this.f21045c = false;
        Iterator<com.iab.omid.library.ironsrc.adsession.a> it2 = com.iab.omid.library.ironsrc.internal.c.c().a().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            } else if (it2.next().e()) {
                this.f21045c = true;
                break;
            }
        }
        this.f21050h = f.b();
    }

    public static TreeWalker getInstance() {
        return f21038i;
    }

    private void i() {
        if (f21040k == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            f21040k = handler;
            handler.post(f21041l);
            f21040k.postDelayed(f21042m, 200L);
        }
    }

    private void k() {
        Handler handler = f21040k;
        if (handler != null) {
            handler.removeCallbacks(f21042m);
            f21040k = null;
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
        if (!this.f21043a.contains(treeWalkerTimeLogger)) {
            this.f21043a.add(treeWalkerTimeLogger);
        }
    }

    void f() {
        this.f21048f.e();
        long b10 = f.b();
        com.iab.omid.library.ironsrc.processor.a a10 = this.f21047e.a();
        if (this.f21048f.b().size() > 0) {
            Iterator<String> it2 = this.f21048f.b().iterator();
            while (it2.hasNext()) {
                String next = it2.next();
                JSONObject a11 = a10.a(null);
                a(next, this.f21048f.a(next), a11);
                com.iab.omid.library.ironsrc.utils.c.b(a11);
                HashSet<String> hashSet = new HashSet<>();
                hashSet.add(next);
                this.f21049g.a(a11, hashSet, b10);
            }
        }
        if (this.f21048f.c().size() > 0) {
            JSONObject a12 = a10.a(null);
            a(null, a10, a12, com.iab.omid.library.ironsrc.walking.c.PARENT_VIEW, false);
            com.iab.omid.library.ironsrc.utils.c.b(a12);
            this.f21049g.b(a12, this.f21048f.c(), b10);
            if (this.f21045c) {
                for (com.iab.omid.library.ironsrc.adsession.a aVar : com.iab.omid.library.ironsrc.internal.c.c().a()) {
                    aVar.a(this.f21046d);
                }
            }
        } else {
            this.f21049g.b();
        }
        this.f21048f.a();
    }

    public void g() {
        k();
    }

    public void h() {
        i();
    }

    public void j() {
        g();
        this.f21043a.clear();
        f21039j.post(new a());
    }

    public void removeTimeLogger(TreeWalkerTimeLogger treeWalkerTimeLogger) {
        if (this.f21043a.contains(treeWalkerTimeLogger)) {
            this.f21043a.remove(treeWalkerTimeLogger);
        }
    }

    private void a(long j10) {
        if (this.f21043a.size() > 0) {
            for (TreeWalkerTimeLogger treeWalkerTimeLogger : this.f21043a) {
                treeWalkerTimeLogger.onTreeProcessed(this.f21044b, TimeUnit.NANOSECONDS.toMillis(j10));
                if (treeWalkerTimeLogger instanceof TreeWalkerNanoTimeLogger) {
                    ((TreeWalkerNanoTimeLogger) treeWalkerTimeLogger).onTreeProcessedNano(this.f21044b, j10);
                }
            }
        }
    }

    private boolean b(View view, JSONObject jSONObject) {
        String c10 = this.f21048f.c(view);
        if (c10 != null) {
            com.iab.omid.library.ironsrc.utils.c.a(jSONObject, c10);
            com.iab.omid.library.ironsrc.utils.c.a(jSONObject, Boolean.valueOf(this.f21048f.e(view)));
            com.iab.omid.library.ironsrc.utils.c.b(jSONObject, Boolean.valueOf(this.f21048f.c(c10)));
            this.f21048f.d();
            return true;
        }
        return false;
    }

    private void a(View view, com.iab.omid.library.ironsrc.processor.a aVar, JSONObject jSONObject, com.iab.omid.library.ironsrc.walking.c cVar, boolean z10) {
        aVar.a(view, jSONObject, this, cVar == com.iab.omid.library.ironsrc.walking.c.PARENT_VIEW, z10);
    }

    @Override // com.iab.omid.library.ironsrc.processor.a.InterfaceC0392a
    public void a(View view, com.iab.omid.library.ironsrc.processor.a aVar, JSONObject jSONObject, boolean z10) {
        com.iab.omid.library.ironsrc.walking.c d10;
        if (h.f(view) && (d10 = this.f21048f.d(view)) != com.iab.omid.library.ironsrc.walking.c.UNDERLYING_VIEW) {
            JSONObject a10 = aVar.a(view);
            com.iab.omid.library.ironsrc.utils.c.a(jSONObject, a10);
            if (!b(view, a10)) {
                boolean z11 = z10 || a(view, a10);
                if (this.f21045c && d10 == com.iab.omid.library.ironsrc.walking.c.OBSTRUCTION_VIEW && !z11) {
                    this.f21046d.add(new com.iab.omid.library.ironsrc.weakreference.a(view));
                }
                a(view, aVar, a10, d10, z11);
            }
            this.f21044b++;
        }
    }

    private void a(String str, View view, JSONObject jSONObject) {
        com.iab.omid.library.ironsrc.processor.a b10 = this.f21047e.b();
        String b11 = this.f21048f.b(str);
        if (b11 != null) {
            JSONObject a10 = b10.a(view);
            com.iab.omid.library.ironsrc.utils.c.a(a10, str);
            com.iab.omid.library.ironsrc.utils.c.b(a10, b11);
            com.iab.omid.library.ironsrc.utils.c.a(jSONObject, a10);
        }
    }

    private boolean a(View view, JSONObject jSONObject) {
        a.C0394a b10 = this.f21048f.b(view);
        if (b10 != null) {
            com.iab.omid.library.ironsrc.utils.c.a(jSONObject, b10);
            return true;
        }
        return false;
    }
}
