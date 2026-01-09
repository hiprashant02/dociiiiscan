package j2;

import android.os.Build;
import androidx.work.f;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import java.util.Collection;
import java.util.List;
/* compiled from: EnqueueUtils.kt */
/* loaded from: classes.dex */
public final class e {
    public static final void a(WorkDatabase workDatabase, androidx.work.b configuration, androidx.work.impl.c0 continuation) {
        List o10;
        Object C;
        int i10;
        kotlin.jvm.internal.r.g(workDatabase, "workDatabase");
        kotlin.jvm.internal.r.g(configuration, "configuration");
        kotlin.jvm.internal.r.g(continuation, "continuation");
        o10 = yj.r.o(continuation);
        int i11 = 0;
        while (!o10.isEmpty()) {
            C = yj.w.C(o10);
            androidx.work.impl.c0 c0Var = (androidx.work.impl.c0) C;
            List<? extends androidx.work.w> f10 = c0Var.f();
            kotlin.jvm.internal.r.f(f10, "current.work");
            List<? extends androidx.work.w> list = f10;
            if ((list instanceof Collection) && list.isEmpty()) {
                i10 = 0;
            } else {
                i10 = 0;
                for (androidx.work.w wVar : list) {
                    if (wVar.d().f44800j.e() && (i10 = i10 + 1) < 0) {
                        yj.r.r();
                    }
                }
            }
            i11 += i10;
            List<androidx.work.impl.c0> e10 = c0Var.e();
            if (e10 != null) {
                o10.addAll(e10);
            }
        }
        if (i11 == 0) {
            return;
        }
        int A = workDatabase.J().A();
        int b10 = configuration.b();
        if (A + i11 <= b10) {
            return;
        }
        throw new IllegalArgumentException("Too many workers with contentUriTriggers are enqueued:\ncontentUriTrigger workers limit: " + b10 + ";\nalready enqueued count: " + A + ";\ncurrent enqueue operation count: " + i11 + ".\nTo address this issue you can: \n1. enqueue less workers or batch some of workers with content uri triggers together;\n2. increase limit via Configuration.Builder.setContentUriTriggerWorkersLimit;\nPlease beware that workers with content uri triggers immediately occupy slots in JobScheduler so no updates to content uris are missed.");
    }

    public static final i2.u b(i2.u workSpec) {
        kotlin.jvm.internal.r.g(workSpec, "workSpec");
        androidx.work.d dVar = workSpec.f44800j;
        String str = workSpec.f44793c;
        if (kotlin.jvm.internal.r.b(str, ConstraintTrackingWorker.class.getName())) {
            return workSpec;
        }
        if (!dVar.f() && !dVar.i()) {
            return workSpec;
        }
        androidx.work.f a10 = new f.a().c(workSpec.f44795e).h("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME", str).a();
        kotlin.jvm.internal.r.f(a10, "Builder().putAll(workSpe…ame)\n            .build()");
        String name = ConstraintTrackingWorker.class.getName();
        kotlin.jvm.internal.r.f(name, "name");
        return i2.u.e(workSpec, null, null, name, null, a10, null, 0L, 0L, 0L, null, 0, null, 0L, 0L, 0L, 0L, false, null, 0, 0, 0L, 0, 0, 8388587, null);
    }

    public static final i2.u c(List<? extends androidx.work.impl.w> schedulers, i2.u workSpec) {
        boolean z10;
        kotlin.jvm.internal.r.g(schedulers, "schedulers");
        kotlin.jvm.internal.r.g(workSpec, "workSpec");
        if (Build.VERSION.SDK_INT < 26) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return b(workSpec);
        }
        return workSpec;
    }
}
