package j2;

import androidx.work.impl.WorkDatabase;
/* compiled from: IdGenerator.kt */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: a */
    private final WorkDatabase f46898a;

    public l(WorkDatabase workDatabase) {
        kotlin.jvm.internal.r.g(workDatabase, "workDatabase");
        this.f46898a = workDatabase;
    }

    public static final Integer d(l this$0) {
        int d10;
        kotlin.jvm.internal.r.g(this$0, "this$0");
        d10 = m.d(this$0.f46898a, "next_alarm_manager_id");
        return Integer.valueOf(d10);
    }

    public static final Integer f(l this$0, int i10, int i11) {
        int d10;
        kotlin.jvm.internal.r.g(this$0, "this$0");
        d10 = m.d(this$0.f46898a, "next_job_scheduler_id");
        boolean z10 = false;
        if (i10 <= d10 && d10 <= i11) {
            z10 = true;
        }
        if (!z10) {
            m.e(this$0.f46898a, "next_job_scheduler_id", i10 + 1);
        } else {
            i10 = d10;
        }
        return Integer.valueOf(i10);
    }

    public final int c() {
        Object A = this.f46898a.A(new j(this));
        kotlin.jvm.internal.r.f(A, "workDatabase.runInTransa…ANAGER_ID_KEY)\n        })");
        return ((Number) A).intValue();
    }

    public final int e(int i10, int i11) {
        Object A = this.f46898a.A(new k(this, i10, i11));
        kotlin.jvm.internal.r.f(A, "workDatabase.runInTransa…            id\n        })");
        return ((Number) A).intValue();
    }
}
