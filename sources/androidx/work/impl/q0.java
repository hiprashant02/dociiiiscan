package androidx.work.impl;

import android.content.Context;
import androidx.work.R$bool;
import androidx.work.impl.WorkDatabase;
import java.util.List;
/* compiled from: WorkManagerImplExt.kt */
/* loaded from: classes.dex */
public final class q0 {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WorkManagerImplExt.kt */
    /* loaded from: classes.dex */
    public /* synthetic */ class a extends kotlin.jvm.internal.o implements jk.t<Context, androidx.work.b, k2.b, WorkDatabase, h2.n, u, List<? extends w>> {

        /* renamed from: b  reason: collision with root package name */
        public static final a f7193b = new a();

        a() {
            super(6, q0.class, "createSchedulers", "createSchedulers(Landroid/content/Context;Landroidx/work/Configuration;Landroidx/work/impl/utils/taskexecutor/TaskExecutor;Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/constraints/trackers/Trackers;Landroidx/work/impl/Processor;)Ljava/util/List;", 1);
        }

        @Override // jk.t
        /* renamed from: a */
        public final List<w> h(Context p02, androidx.work.b p12, k2.b p22, WorkDatabase p32, h2.n p42, u p52) {
            kotlin.jvm.internal.r.g(p02, "p0");
            kotlin.jvm.internal.r.g(p12, "p1");
            kotlin.jvm.internal.r.g(p22, "p2");
            kotlin.jvm.internal.r.g(p32, "p3");
            kotlin.jvm.internal.r.g(p42, "p4");
            kotlin.jvm.internal.r.g(p52, "p5");
            return q0.b(p02, p12, p22, p32, p42, p52);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<w> b(Context context, androidx.work.b bVar, k2.b bVar2, WorkDatabase workDatabase, h2.n nVar, u uVar) {
        List<w> m10;
        w c10 = z.c(context, workDatabase, bVar);
        kotlin.jvm.internal.r.f(c10, "createBestAvailableBackg…kDatabase, configuration)");
        m10 = yj.r.m(c10, new e2.b(context, bVar, nVar, uVar, new o0(uVar, bVar2), bVar2));
        return m10;
    }

    public static final p0 c(Context context, androidx.work.b configuration) {
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(configuration, "configuration");
        return e(context, configuration, null, null, null, null, null, 124, null);
    }

    public static final p0 d(Context context, androidx.work.b configuration, k2.b workTaskExecutor, WorkDatabase workDatabase, h2.n trackers, u processor, jk.t<? super Context, ? super androidx.work.b, ? super k2.b, ? super WorkDatabase, ? super h2.n, ? super u, ? extends List<? extends w>> schedulersCreator) {
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(configuration, "configuration");
        kotlin.jvm.internal.r.g(workTaskExecutor, "workTaskExecutor");
        kotlin.jvm.internal.r.g(workDatabase, "workDatabase");
        kotlin.jvm.internal.r.g(trackers, "trackers");
        kotlin.jvm.internal.r.g(processor, "processor");
        kotlin.jvm.internal.r.g(schedulersCreator, "schedulersCreator");
        return new p0(context.getApplicationContext(), configuration, workTaskExecutor, workDatabase, schedulersCreator.h(context, configuration, workTaskExecutor, workDatabase, trackers, processor), processor, trackers);
    }

    public static /* synthetic */ p0 e(Context context, androidx.work.b bVar, k2.b bVar2, WorkDatabase workDatabase, h2.n nVar, u uVar, jk.t tVar, int i10, Object obj) {
        k2.b bVar3;
        WorkDatabase workDatabase2;
        h2.n nVar2;
        u uVar2;
        jk.t tVar2;
        if ((i10 & 4) != 0) {
            bVar3 = new k2.c(bVar.m());
        } else {
            bVar3 = bVar2;
        }
        if ((i10 & 8) != 0) {
            WorkDatabase.a aVar = WorkDatabase.f7032p;
            Context applicationContext = context.getApplicationContext();
            kotlin.jvm.internal.r.f(applicationContext, "context.applicationContext");
            k2.a c10 = bVar3.c();
            kotlin.jvm.internal.r.f(c10, "workTaskExecutor.serialTaskExecutor");
            workDatabase2 = aVar.b(applicationContext, c10, bVar.a(), context.getResources().getBoolean(R$bool.workmanager_test_configuration));
        } else {
            workDatabase2 = workDatabase;
        }
        if ((i10 & 16) != 0) {
            Context applicationContext2 = context.getApplicationContext();
            kotlin.jvm.internal.r.f(applicationContext2, "context.applicationContext");
            nVar2 = new h2.n(applicationContext2, bVar3, null, null, null, null, 60, null);
        } else {
            nVar2 = nVar;
        }
        if ((i10 & 32) != 0) {
            uVar2 = new u(context.getApplicationContext(), bVar, bVar3, workDatabase2);
        } else {
            uVar2 = uVar;
        }
        if ((i10 & 64) != 0) {
            tVar2 = a.f7193b;
        } else {
            tVar2 = tVar;
        }
        return d(context, bVar, bVar3, workDatabase2, nVar2, uVar2, tVar2);
    }
}
