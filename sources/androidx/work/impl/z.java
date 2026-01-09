package androidx.work.impl;

import android.content.Context;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
/* compiled from: Schedulers.java */
/* loaded from: classes.dex */
public class z {

    /* renamed from: a  reason: collision with root package name */
    private static final String f7315a = androidx.work.n.i("Schedulers");

    /* JADX INFO: Access modifiers changed from: package-private */
    public static w c(Context context, WorkDatabase workDatabase, androidx.work.b bVar) {
        androidx.work.impl.background.systemjob.g gVar = new androidx.work.impl.background.systemjob.g(context, workDatabase, bVar);
        j2.r.c(context, SystemJobService.class, true);
        androidx.work.n.e().a(f7315a, "Created SystemJobScheduler and enabled SystemJobService");
        return gVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(List list, i2.m mVar, androidx.work.b bVar, WorkDatabase workDatabase) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ((w) it2.next()).a(mVar.b());
        }
        h(bVar, workDatabase, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void e(Executor executor, final List list, final androidx.work.b bVar, final WorkDatabase workDatabase, final i2.m mVar, boolean z10) {
        executor.execute(new Runnable() { // from class: androidx.work.impl.y
            @Override // java.lang.Runnable
            public final void run() {
                z.d(list, mVar, bVar, workDatabase);
            }
        });
    }

    private static void f(i2.v vVar, androidx.work.a aVar, List<i2.u> list) {
        if (list.size() > 0) {
            long currentTimeMillis = aVar.currentTimeMillis();
            for (i2.u uVar : list) {
                vVar.n(uVar.f44791a, currentTimeMillis);
            }
        }
    }

    public static void g(final List<w> list, u uVar, final Executor executor, final WorkDatabase workDatabase, final androidx.work.b bVar) {
        uVar.e(new f() { // from class: androidx.work.impl.x
            @Override // androidx.work.impl.f
            public final void d(i2.m mVar, boolean z10) {
                z.e(executor, list, bVar, workDatabase, mVar, z10);
            }
        });
    }

    public static void h(androidx.work.b bVar, WorkDatabase workDatabase, List<w> list) {
        if (list != null && list.size() != 0) {
            i2.v J = workDatabase.J();
            workDatabase.e();
            try {
                List<i2.u> x10 = J.x();
                f(J, bVar.a(), x10);
                List<i2.u> p10 = J.p(bVar.h());
                f(J, bVar.a(), p10);
                if (x10 != null) {
                    p10.addAll(x10);
                }
                List<i2.u> l10 = J.l(200);
                workDatabase.C();
                workDatabase.i();
                if (p10.size() > 0) {
                    i2.u[] uVarArr = (i2.u[]) p10.toArray(new i2.u[p10.size()]);
                    for (w wVar : list) {
                        if (wVar.b()) {
                            wVar.c(uVarArr);
                        }
                    }
                }
                if (l10.size() > 0) {
                    i2.u[] uVarArr2 = (i2.u[]) l10.toArray(new i2.u[l10.size()]);
                    for (w wVar2 : list) {
                        if (!wVar2.b()) {
                            wVar2.c(uVarArr2);
                        }
                    }
                }
            } catch (Throwable th2) {
                workDatabase.i();
                throw th2;
            }
        }
    }
}
