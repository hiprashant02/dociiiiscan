package j2;

import android.content.Context;
import androidx.work.WorkInfo;
import androidx.work.impl.WorkDatabase;
import java.util.UUID;
/* compiled from: WorkProgressUpdater.java */
/* loaded from: classes.dex */
public class d0 implements androidx.work.s {

    /* renamed from: c  reason: collision with root package name */
    static final String f46880c = androidx.work.n.i("WorkProgressUpdater");

    /* renamed from: a  reason: collision with root package name */
    final WorkDatabase f46881a;

    /* renamed from: b  reason: collision with root package name */
    final k2.b f46882b;

    /* compiled from: WorkProgressUpdater.java */
    /* loaded from: classes.dex */
    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ UUID f46883a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ androidx.work.f f46884b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ androidx.work.impl.utils.futures.b f46885c;

        a(UUID uuid, androidx.work.f fVar, androidx.work.impl.utils.futures.b bVar) {
            this.f46883a = uuid;
            this.f46884b = fVar;
            this.f46885c = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            i2.u g10;
            String uuid = this.f46883a.toString();
            androidx.work.n e10 = androidx.work.n.e();
            String str = d0.f46880c;
            e10.a(str, "Updating progress for " + this.f46883a + " (" + this.f46884b + ")");
            d0.this.f46881a.e();
            try {
                g10 = d0.this.f46881a.J().g(uuid);
            } finally {
                try {
                    return;
                } finally {
                }
            }
            if (g10 != null) {
                if (g10.f44792b == WorkInfo.State.RUNNING) {
                    d0.this.f46881a.I().a(new i2.q(uuid, this.f46884b));
                } else {
                    androidx.work.n e11 = androidx.work.n.e();
                    e11.k(str, "Ignoring setProgressAsync(...). WorkSpec (" + uuid + ") is not in a RUNNING state.");
                }
                this.f46885c.o(null);
                d0.this.f46881a.C();
                return;
            }
            throw new IllegalStateException("Calls to setProgressAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
        }
    }

    public d0(WorkDatabase workDatabase, k2.b bVar) {
        this.f46881a = workDatabase;
        this.f46882b = bVar;
    }

    @Override // androidx.work.s
    public com.google.common.util.concurrent.f<Void> a(Context context, UUID uuid, androidx.work.f fVar) {
        androidx.work.impl.utils.futures.b s10 = androidx.work.impl.utils.futures.b.s();
        this.f46882b.d(new a(uuid, fVar, s10));
        return s10;
    }
}
