package e2;

import android.content.Context;
import android.text.TextUtils;
import androidx.work.WorkInfo;
import androidx.work.impl.a0;
import androidx.work.impl.b0;
import androidx.work.impl.f;
import androidx.work.impl.n0;
import androidx.work.impl.u;
import androidx.work.impl.w;
import androidx.work.n;
import androidx.work.t;
import com.inmobi.commons.core.configs.CrashConfig;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import f2.b;
import f2.e;
import i2.m;
import i2.x;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import sk.o1;
/* compiled from: GreedyScheduler.java */
/* loaded from: classes.dex */
public class b implements w, f2.d, f {

    /* renamed from: o  reason: collision with root package name */
    private static final String f41787o = n.i("GreedyScheduler");

    /* renamed from: a  reason: collision with root package name */
    private final Context f41788a;

    /* renamed from: c  reason: collision with root package name */
    private e2.a f41790c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f41791d;

    /* renamed from: g  reason: collision with root package name */
    private final u f41794g;

    /* renamed from: h  reason: collision with root package name */
    private final n0 f41795h;

    /* renamed from: i  reason: collision with root package name */
    private final androidx.work.b f41796i;

    /* renamed from: k  reason: collision with root package name */
    Boolean f41798k;

    /* renamed from: l  reason: collision with root package name */
    private final e f41799l;

    /* renamed from: m  reason: collision with root package name */
    private final k2.b f41800m;

    /* renamed from: n  reason: collision with root package name */
    private final d f41801n;

    /* renamed from: b  reason: collision with root package name */
    private final Map<m, o1> f41789b = new HashMap();

    /* renamed from: e  reason: collision with root package name */
    private final Object f41792e = new Object();

    /* renamed from: f  reason: collision with root package name */
    private final b0 f41793f = new b0();

    /* renamed from: j  reason: collision with root package name */
    private final Map<m, C0512b> f41797j = new HashMap();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: GreedyScheduler.java */
    /* renamed from: e2.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0512b {

        /* renamed from: a  reason: collision with root package name */
        final int f41802a;

        /* renamed from: b  reason: collision with root package name */
        final long f41803b;

        private C0512b(int i10, long j10) {
            this.f41802a = i10;
            this.f41803b = j10;
        }
    }

    public b(Context context, androidx.work.b bVar, h2.n nVar, u uVar, n0 n0Var, k2.b bVar2) {
        this.f41788a = context;
        t k10 = bVar.k();
        this.f41790c = new e2.a(this, k10, bVar.a());
        this.f41801n = new d(k10, n0Var);
        this.f41800m = bVar2;
        this.f41799l = new e(nVar);
        this.f41796i = bVar;
        this.f41794g = uVar;
        this.f41795h = n0Var;
    }

    private void f() {
        this.f41798k = Boolean.valueOf(j2.t.b(this.f41788a, this.f41796i));
    }

    private void g() {
        if (!this.f41791d) {
            this.f41794g.e(this);
            this.f41791d = true;
        }
    }

    private void h(m mVar) {
        o1 remove;
        synchronized (this.f41792e) {
            remove = this.f41789b.remove(mVar);
        }
        if (remove != null) {
            n e10 = n.e();
            String str = f41787o;
            e10.a(str, "Stopping tracking for " + mVar);
            remove.b(null);
        }
    }

    private long i(i2.u uVar) {
        long max;
        synchronized (this.f41792e) {
            m a10 = x.a(uVar);
            C0512b c0512b = this.f41797j.get(a10);
            if (c0512b == null) {
                c0512b = new C0512b(uVar.f44801k, this.f41796i.a().currentTimeMillis());
                this.f41797j.put(a10, c0512b);
            }
            max = c0512b.f41803b + (Math.max((uVar.f44801k - c0512b.f41802a) - 5, 0) * CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
        }
        return max;
    }

    @Override // androidx.work.impl.w
    public void a(String str) {
        if (this.f41798k == null) {
            f();
        }
        if (!this.f41798k.booleanValue()) {
            n.e().f(f41787o, "Ignoring schedule request in non-main process");
            return;
        }
        g();
        n e10 = n.e();
        String str2 = f41787o;
        e10.a(str2, "Cancelling work ID " + str);
        e2.a aVar = this.f41790c;
        if (aVar != null) {
            aVar.b(str);
        }
        for (a0 a0Var : this.f41793f.c(str)) {
            this.f41801n.b(a0Var);
            this.f41795h.e(a0Var);
        }
    }

    @Override // androidx.work.impl.w
    public boolean b() {
        return false;
    }

    @Override // androidx.work.impl.w
    public void c(i2.u... uVarArr) {
        if (this.f41798k == null) {
            f();
        }
        if (!this.f41798k.booleanValue()) {
            n.e().f(f41787o, "Ignoring schedule request in a secondary process");
            return;
        }
        g();
        HashSet<i2.u> hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (i2.u uVar : uVarArr) {
            if (!this.f41793f.a(x.a(uVar))) {
                long max = Math.max(uVar.c(), i(uVar));
                long currentTimeMillis = this.f41796i.a().currentTimeMillis();
                if (uVar.f44792b == WorkInfo.State.ENQUEUED) {
                    if (currentTimeMillis < max) {
                        e2.a aVar = this.f41790c;
                        if (aVar != null) {
                            aVar.a(uVar, max);
                        }
                    } else if (uVar.k()) {
                        if (uVar.f44800j.h()) {
                            n.e().a(f41787o, "Ignoring " + uVar + ". Requires device idle.");
                        } else if (uVar.f44800j.e()) {
                            n.e().a(f41787o, "Ignoring " + uVar + ". Requires ContentUri triggers.");
                        } else {
                            hashSet.add(uVar);
                            hashSet2.add(uVar.f44791a);
                        }
                    } else if (!this.f41793f.a(x.a(uVar))) {
                        n.e().a(f41787o, "Starting work for " + uVar.f44791a);
                        a0 e10 = this.f41793f.e(uVar);
                        this.f41801n.c(e10);
                        this.f41795h.c(e10);
                    }
                }
            }
        }
        synchronized (this.f41792e) {
            if (!hashSet.isEmpty()) {
                String join = TextUtils.join(SchemaConstants.SEPARATOR_COMMA, hashSet2);
                n.e().a(f41787o, "Starting tracking for " + join);
                for (i2.u uVar2 : hashSet) {
                    m a10 = x.a(uVar2);
                    if (!this.f41789b.containsKey(a10)) {
                        this.f41789b.put(a10, f2.f.b(this.f41799l, uVar2, this.f41800m.b(), this));
                    }
                }
            }
        }
    }

    @Override // androidx.work.impl.f
    public void d(m mVar, boolean z10) {
        a0 b10 = this.f41793f.b(mVar);
        if (b10 != null) {
            this.f41801n.b(b10);
        }
        h(mVar);
        if (!z10) {
            synchronized (this.f41792e) {
                this.f41797j.remove(mVar);
            }
        }
    }

    @Override // f2.d
    public void e(i2.u uVar, f2.b bVar) {
        m a10 = x.a(uVar);
        if (bVar instanceof b.a) {
            if (!this.f41793f.a(a10)) {
                n e10 = n.e();
                String str = f41787o;
                e10.a(str, "Constraints met: Scheduling work ID " + a10);
                a0 d10 = this.f41793f.d(a10);
                this.f41801n.c(d10);
                this.f41795h.c(d10);
                return;
            }
            return;
        }
        n e11 = n.e();
        String str2 = f41787o;
        e11.a(str2, "Constraints not met: Cancelling work ID " + a10);
        a0 b10 = this.f41793f.b(a10);
        if (b10 != null) {
            this.f41801n.b(b10);
            this.f41795h.b(b10, ((b.C0526b) bVar).a());
        }
    }
}
