package androidx.work.impl;

import androidx.work.ExistingWorkPolicy;
import androidx.work.WorkInfo;
import androidx.work.WorkManager;
import androidx.work.q;
import i2.u;
import java.util.List;
import java.util.Set;
/* compiled from: WorkerUpdater.kt */
/* loaded from: classes.dex */
public final class u0 {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WorkerUpdater.kt */
    /* loaded from: classes.dex */
    public static final class a extends kotlin.jvm.internal.s implements jk.a<xj.e0> {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ androidx.work.w f7228e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ p0 f7229f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ String f7230g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ q f7231h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(androidx.work.w wVar, p0 p0Var, String str, q qVar) {
            super(0);
            this.f7228e = wVar;
            this.f7229f = p0Var;
            this.f7230g = str;
            this.f7231h = qVar;
        }

        @Override // jk.a
        public /* bridge */ /* synthetic */ xj.e0 invoke() {
            invoke2();
            return xj.e0.f54843a;
        }

        /* renamed from: invoke  reason: avoid collision after fix types in other method */
        public final void invoke2() {
            List d10;
            d10 = yj.q.d(this.f7228e);
            new j2.d(new c0(this.f7229f, this.f7230g, ExistingWorkPolicy.KEEP, d10), this.f7231h).run();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WorkerUpdater.kt */
    /* loaded from: classes.dex */
    public static final class b extends kotlin.jvm.internal.s implements jk.l<i2.u, String> {

        /* renamed from: e  reason: collision with root package name */
        public static final b f7232e = new b();

        b() {
            super(1);
        }

        @Override // jk.l
        /* renamed from: a */
        public final String invoke(i2.u spec) {
            kotlin.jvm.internal.r.g(spec, "spec");
            if (spec.m()) {
                return "Periodic";
            }
            return "OneTime";
        }
    }

    public static final androidx.work.q c(final p0 p0Var, final String name, final androidx.work.w workRequest) {
        kotlin.jvm.internal.r.g(p0Var, "<this>");
        kotlin.jvm.internal.r.g(name, "name");
        kotlin.jvm.internal.r.g(workRequest, "workRequest");
        final q qVar = new q();
        final a aVar = new a(workRequest, p0Var, name, qVar);
        p0Var.v().c().execute(new Runnable() { // from class: androidx.work.impl.s0
            @Override // java.lang.Runnable
            public final void run() {
                u0.d(p0.this, name, qVar, aVar, workRequest);
            }
        });
        return qVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(p0 this_enqueueUniquelyNamedPeriodic, String name, q operation, jk.a enqueueNew, androidx.work.w workRequest) {
        Object L;
        kotlin.jvm.internal.r.g(this_enqueueUniquelyNamedPeriodic, "$this_enqueueUniquelyNamedPeriodic");
        kotlin.jvm.internal.r.g(name, "$name");
        kotlin.jvm.internal.r.g(operation, "$operation");
        kotlin.jvm.internal.r.g(enqueueNew, "$enqueueNew");
        kotlin.jvm.internal.r.g(workRequest, "$workRequest");
        i2.v J = this_enqueueUniquelyNamedPeriodic.u().J();
        List<u.b> o10 = J.o(name);
        if (o10.size() <= 1) {
            L = yj.z.L(o10);
            u.b bVar = (u.b) L;
            if (bVar == null) {
                enqueueNew.invoke();
                return;
            }
            i2.u g10 = J.g(bVar.f44814a);
            if (g10 == null) {
                operation.a(new q.b.a(new IllegalStateException("WorkSpec with " + bVar.f44814a + ", that matches a name \"" + name + "\", wasn't found")));
                return;
            } else if (!g10.m()) {
                e(operation, "Can't update OneTimeWorker to Periodic Worker. Update operation must preserve worker's type.");
                return;
            } else if (bVar.f44815b == WorkInfo.State.CANCELLED) {
                J.delete(bVar.f44814a);
                enqueueNew.invoke();
                return;
            } else {
                i2.u e10 = i2.u.e(workRequest.d(), bVar.f44814a, null, null, null, null, null, 0L, 0L, 0L, null, 0, null, 0L, 0L, 0L, 0L, false, null, 0, 0, 0L, 0, 0, 8388606, null);
                try {
                    u processor = this_enqueueUniquelyNamedPeriodic.r();
                    kotlin.jvm.internal.r.f(processor, "processor");
                    WorkDatabase workDatabase = this_enqueueUniquelyNamedPeriodic.u();
                    kotlin.jvm.internal.r.f(workDatabase, "workDatabase");
                    androidx.work.b configuration = this_enqueueUniquelyNamedPeriodic.n();
                    kotlin.jvm.internal.r.f(configuration, "configuration");
                    List<w> schedulers = this_enqueueUniquelyNamedPeriodic.s();
                    kotlin.jvm.internal.r.f(schedulers, "schedulers");
                    f(processor, workDatabase, configuration, schedulers, e10, workRequest.c());
                    operation.a(androidx.work.q.f7328a);
                    return;
                } catch (Throwable th2) {
                    operation.a(new q.b.a(th2));
                    return;
                }
            }
        }
        e(operation, "Can't apply UPDATE policy to the chains of work.");
    }

    private static final void e(q qVar, String str) {
        qVar.a(new q.b.a(new UnsupportedOperationException(str)));
    }

    private static final WorkManager.UpdateResult f(u uVar, final WorkDatabase workDatabase, androidx.work.b bVar, final List<? extends w> list, final i2.u uVar2, final Set<String> set) {
        final String str = uVar2.f44791a;
        final i2.u g10 = workDatabase.J().g(str);
        if (g10 != null) {
            if (g10.f44792b.isFinished()) {
                return WorkManager.UpdateResult.NOT_APPLIED;
            }
            if (!(g10.m() ^ uVar2.m())) {
                final boolean k10 = uVar.k(str);
                if (!k10) {
                    for (w wVar : list) {
                        wVar.a(str);
                    }
                }
                workDatabase.B(new Runnable() { // from class: androidx.work.impl.t0
                    @Override // java.lang.Runnable
                    public final void run() {
                        u0.g(WorkDatabase.this, g10, uVar2, list, str, set, k10);
                    }
                });
                if (!k10) {
                    z.h(bVar, workDatabase, list);
                }
                if (k10) {
                    return WorkManager.UpdateResult.APPLIED_FOR_NEXT_RUN;
                }
                return WorkManager.UpdateResult.APPLIED_IMMEDIATELY;
            }
            b bVar2 = b.f7232e;
            throw new UnsupportedOperationException("Can't update " + bVar2.invoke(g10) + " Worker to " + bVar2.invoke(uVar2) + " Worker. Update operation must preserve worker's type.");
        }
        throw new IllegalArgumentException("Worker with " + str + " doesn't exist");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(WorkDatabase workDatabase, i2.u oldWorkSpec, i2.u newWorkSpec, List schedulers, String workSpecId, Set tags, boolean z10) {
        kotlin.jvm.internal.r.g(workDatabase, "$workDatabase");
        kotlin.jvm.internal.r.g(oldWorkSpec, "$oldWorkSpec");
        kotlin.jvm.internal.r.g(newWorkSpec, "$newWorkSpec");
        kotlin.jvm.internal.r.g(schedulers, "$schedulers");
        kotlin.jvm.internal.r.g(workSpecId, "$workSpecId");
        kotlin.jvm.internal.r.g(tags, "$tags");
        i2.v J = workDatabase.J();
        i2.z K = workDatabase.K();
        i2.u e10 = i2.u.e(newWorkSpec, null, oldWorkSpec.f44792b, null, null, null, null, 0L, 0L, 0L, null, oldWorkSpec.f44801k, null, 0L, oldWorkSpec.f44804n, 0L, 0L, false, null, oldWorkSpec.i(), oldWorkSpec.f() + 1, oldWorkSpec.g(), oldWorkSpec.h(), 0, 4447229, null);
        if (newWorkSpec.h() == 1) {
            e10.n(newWorkSpec.g());
            e10.o(e10.h() + 1);
        }
        J.h(j2.e.c(schedulers, e10));
        K.c(workSpecId);
        K.e(workSpecId, tags);
        if (!z10) {
            J.n(workSpecId, -1L);
            workDatabase.I().delete(workSpecId);
        }
    }
}
