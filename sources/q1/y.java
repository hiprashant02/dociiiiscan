package q1;

import androidx.lifecycle.LiveData;
import androidx.room.RoomDatabase;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import q1.n;
/* compiled from: RoomTrackingLiveData.kt */
/* loaded from: classes.dex */
public final class y<T> extends LiveData<T> {

    /* renamed from: l */
    private final RoomDatabase f50870l;

    /* renamed from: m */
    private final l f50871m;

    /* renamed from: n */
    private final boolean f50872n;

    /* renamed from: o */
    private final Callable<T> f50873o;

    /* renamed from: p */
    private final n.c f50874p;

    /* renamed from: q */
    private final AtomicBoolean f50875q;

    /* renamed from: r */
    private final AtomicBoolean f50876r;

    /* renamed from: s */
    private final AtomicBoolean f50877s;

    /* renamed from: t */
    private final Runnable f50878t;

    /* renamed from: u */
    private final Runnable f50879u;

    /* compiled from: RoomTrackingLiveData.kt */
    /* loaded from: classes.dex */
    public static final class a extends n.c {

        /* renamed from: b */
        final /* synthetic */ y<T> f50880b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String[] strArr, y<T> yVar) {
            super(strArr);
            this.f50880b = yVar;
        }

        @Override // q1.n.c
        public void c(Set<String> tables) {
            kotlin.jvm.internal.r.g(tables, "tables");
            k.c.h().b(this.f50880b.r());
        }
    }

    public y(RoomDatabase database, l container, boolean z10, Callable<T> computeFunction, String[] tableNames) {
        kotlin.jvm.internal.r.g(database, "database");
        kotlin.jvm.internal.r.g(container, "container");
        kotlin.jvm.internal.r.g(computeFunction, "computeFunction");
        kotlin.jvm.internal.r.g(tableNames, "tableNames");
        this.f50870l = database;
        this.f50871m = container;
        this.f50872n = z10;
        this.f50873o = computeFunction;
        this.f50874p = new a(tableNames, this);
        this.f50875q = new AtomicBoolean(true);
        this.f50876r = new AtomicBoolean(false);
        this.f50877s = new AtomicBoolean(false);
        this.f50878t = new w(this);
        this.f50879u = new x(this);
    }

    public static final void t(y this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        boolean h10 = this$0.h();
        if (this$0.f50875q.compareAndSet(false, true) && h10) {
            this$0.s().execute(this$0.f50878t);
        }
    }

    public static final void u(y this$0) {
        boolean z10;
        kotlin.jvm.internal.r.g(this$0, "this$0");
        if (this$0.f50877s.compareAndSet(false, true)) {
            this$0.f50870l.l().c(this$0.f50874p);
        }
        do {
            if (this$0.f50876r.compareAndSet(false, true)) {
                T t10 = null;
                z10 = false;
                while (this$0.f50875q.compareAndSet(true, false)) {
                    try {
                        try {
                            t10 = this$0.f50873o.call();
                            z10 = true;
                        } catch (Exception e10) {
                            throw new RuntimeException("Exception while computing database live data.", e10);
                        }
                    } finally {
                        this$0.f50876r.set(false);
                    }
                }
                if (z10) {
                    this$0.m(t10);
                }
            } else {
                z10 = false;
            }
            if (!z10) {
                return;
            }
        } while (this$0.f50875q.get());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.lifecycle.LiveData
    public void k() {
        super.k();
        l lVar = this.f50871m;
        kotlin.jvm.internal.r.e(this, "null cannot be cast to non-null type androidx.lifecycle.LiveData<kotlin.Any>");
        lVar.b(this);
        s().execute(this.f50878t);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.lifecycle.LiveData
    public void l() {
        super.l();
        l lVar = this.f50871m;
        kotlin.jvm.internal.r.e(this, "null cannot be cast to non-null type androidx.lifecycle.LiveData<kotlin.Any>");
        lVar.c(this);
    }

    public final Runnable r() {
        return this.f50879u;
    }

    public final Executor s() {
        if (this.f50872n) {
            return this.f50870l.q();
        }
        return this.f50870l.n();
    }
}
