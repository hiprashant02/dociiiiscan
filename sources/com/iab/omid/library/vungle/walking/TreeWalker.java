package com.iab.omid.library.vungle.walking;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.iab.omid.library.vungle.internal.j;
import com.iab.omid.library.vungle.processor.a;
import com.iab.omid.library.vungle.utils.f;
import com.iab.omid.library.vungle.utils.h;
import com.iab.omid.library.vungle.walking.a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public class TreeWalker implements a.InterfaceC0396a {

    /* renamed from: i  reason: collision with root package name */
    private static TreeWalker f21173i = new TreeWalker();

    /* renamed from: j  reason: collision with root package name */
    private static Handler f21174j = new Handler(Looper.getMainLooper());

    /* renamed from: k  reason: collision with root package name */
    private static Handler f21175k = null;

    /* renamed from: l  reason: collision with root package name */
    private static final Runnable f21176l = new b();

    /* renamed from: m  reason: collision with root package name */
    private static final Runnable f21177m = new c();

    /* renamed from: b  reason: collision with root package name */
    private int f21179b;

    /* renamed from: h  reason: collision with root package name */
    private long f21185h;

    /* renamed from: a  reason: collision with root package name */
    private List<TreeWalkerTimeLogger> f21178a = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private boolean f21180c = false;

    /* renamed from: d  reason: collision with root package name */
    private final List<com.iab.omid.library.vungle.weakreference.a> f21181d = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    private com.iab.omid.library.vungle.walking.a f21183f = new com.iab.omid.library.vungle.walking.a();

    /* renamed from: e  reason: collision with root package name */
    private com.iab.omid.library.vungle.processor.b f21182e = new com.iab.omid.library.vungle.processor.b();

    /* renamed from: g  reason: collision with root package name */
    private com.iab.omid.library.vungle.walking.b f21184g = new com.iab.omid.library.vungle.walking.b(new com.iab.omid.library.vungle.walking.async.c());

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
            TreeWalker.this.f21184g.b();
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
            if (TreeWalker.f21175k != null) {
                TreeWalker.f21175k.post(TreeWalker.f21176l);
                TreeWalker.f21175k.postDelayed(TreeWalker.f21177m, 200L);
            }
        }
    }

    TreeWalker() {
    }

    private void d() {
        a(f.b() - this.f21185h);
    }

    private void e() {
        this.f21179b = 0;
        this.f21181d.clear();
        this.f21180c = false;
        Iterator<com.iab.omid.library.vungle.adsession.a> it2 = com.iab.omid.library.vungle.internal.c.c().a().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            } else if (it2.next().g()) {
                this.f21180c = true;
                break;
            }
        }
        this.f21185h = f.b();
    }

    public static TreeWalker getInstance() {
        return f21173i;
    }

    private void i() {
        if (f21175k == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            f21175k = handler;
            handler.post(f21176l);
            f21175k.postDelayed(f21177m, 200L);
        }
    }

    private void k() {
        Handler handler = f21175k;
        if (handler != null) {
            handler.removeCallbacks(f21177m);
            f21175k = null;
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
        if (!this.f21178a.contains(treeWalkerTimeLogger)) {
            this.f21178a.add(treeWalkerTimeLogger);
        }
    }

    void f() {
        this.f21183f.e();
        long b10 = f.b();
        com.iab.omid.library.vungle.processor.a a10 = this.f21182e.a();
        if (this.f21183f.b().size() > 0) {
            Iterator<String> it2 = this.f21183f.b().iterator();
            while (it2.hasNext()) {
                String next = it2.next();
                JSONObject a11 = a10.a(null);
                a(next, this.f21183f.a(next), a11);
                com.iab.omid.library.vungle.utils.c.b(a11);
                HashSet<String> hashSet = new HashSet<>();
                hashSet.add(next);
                this.f21184g.a(a11, hashSet, b10);
            }
        }
        if (this.f21183f.c().size() > 0) {
            JSONObject a12 = a10.a(null);
            a(null, a10, a12, com.iab.omid.library.vungle.walking.c.PARENT_VIEW, false);
            com.iab.omid.library.vungle.utils.c.b(a12);
            this.f21184g.b(a12, this.f21183f.c(), b10);
            if (this.f21180c) {
                for (com.iab.omid.library.vungle.adsession.a aVar : com.iab.omid.library.vungle.internal.c.c().a()) {
                    aVar.a(this.f21181d);
                }
            }
        } else {
            this.f21184g.b();
        }
        this.f21183f.a();
    }

    public void g() {
        k();
    }

    public void h() {
        i();
    }

    public void j() {
        g();
        this.f21178a.clear();
        f21174j.post(new a());
    }

    public void removeTimeLogger(TreeWalkerTimeLogger treeWalkerTimeLogger) {
        if (this.f21178a.contains(treeWalkerTimeLogger)) {
            this.f21178a.remove(treeWalkerTimeLogger);
        }
    }

    private void a(long j10) {
        if (this.f21178a.size() > 0) {
            for (TreeWalkerTimeLogger treeWalkerTimeLogger : this.f21178a) {
                treeWalkerTimeLogger.onTreeProcessed(this.f21179b, TimeUnit.NANOSECONDS.toMillis(j10));
                if (treeWalkerTimeLogger instanceof TreeWalkerNanoTimeLogger) {
                    ((TreeWalkerNanoTimeLogger) treeWalkerTimeLogger).onTreeProcessedNano(this.f21179b, j10);
                }
            }
        }
    }

    private boolean b(View view, JSONObject jSONObject) {
        String c10 = this.f21183f.c(view);
        if (c10 != null) {
            com.iab.omid.library.vungle.utils.c.a(jSONObject, c10);
            com.iab.omid.library.vungle.utils.c.a(jSONObject, Boolean.valueOf(this.f21183f.e(view)));
            com.iab.omid.library.vungle.utils.c.b(jSONObject, Boolean.valueOf(this.f21183f.c(c10)));
            this.f21183f.d();
            return true;
        }
        return false;
    }

    private void a(View view, com.iab.omid.library.vungle.processor.a aVar, JSONObject jSONObject, com.iab.omid.library.vungle.walking.c cVar, boolean z10) {
        aVar.a(view, jSONObject, this, cVar == com.iab.omid.library.vungle.walking.c.PARENT_VIEW, z10);
    }

    @Override // com.iab.omid.library.vungle.processor.a.InterfaceC0396a
    public void a(View view, com.iab.omid.library.vungle.processor.a aVar, JSONObject jSONObject, boolean z10) {
        com.iab.omid.library.vungle.walking.c d10;
        if (h.f(view) && (d10 = this.f21183f.d(view)) != com.iab.omid.library.vungle.walking.c.UNDERLYING_VIEW) {
            JSONObject a10 = aVar.a(view);
            com.iab.omid.library.vungle.utils.c.a(jSONObject, a10);
            if (!b(view, a10)) {
                boolean z11 = z10 || a(view, a10);
                if (this.f21180c && d10 == com.iab.omid.library.vungle.walking.c.OBSTRUCTION_VIEW && !z11) {
                    this.f21181d.add(new com.iab.omid.library.vungle.weakreference.a(view));
                }
                a(view, aVar, a10, d10, z11);
            }
            this.f21179b++;
        }
    }

    private void a(String str, View view, JSONObject jSONObject) {
        com.iab.omid.library.vungle.processor.a b10 = this.f21182e.b();
        String b11 = this.f21183f.b(str);
        if (b11 != null) {
            JSONObject a10 = b10.a(view);
            com.iab.omid.library.vungle.utils.c.a(a10, str);
            com.iab.omid.library.vungle.utils.c.b(a10, b11);
            com.iab.omid.library.vungle.utils.c.a(jSONObject, a10);
        }
    }

    private boolean a(View view, JSONObject jSONObject) {
        a.C0398a b10 = this.f21183f.b(view);
        if (b10 != null) {
            com.iab.omid.library.vungle.utils.c.a(jSONObject, b10);
            return true;
        }
        return false;
    }
}
