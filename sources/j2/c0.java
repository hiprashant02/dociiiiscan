package j2;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import java.util.UUID;
/* compiled from: WorkForegroundUpdater.java */
/* loaded from: classes.dex */
public class c0 implements androidx.work.h {

    /* renamed from: d  reason: collision with root package name */
    private static final String f46868d = androidx.work.n.i("WMFgUpdater");

    /* renamed from: a  reason: collision with root package name */
    private final k2.b f46869a;

    /* renamed from: b  reason: collision with root package name */
    final androidx.work.impl.foreground.a f46870b;

    /* renamed from: c  reason: collision with root package name */
    final i2.v f46871c;

    /* compiled from: WorkForegroundUpdater.java */
    /* loaded from: classes.dex */
    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ androidx.work.impl.utils.futures.b f46872a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ UUID f46873b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ androidx.work.g f46874c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Context f46875d;

        a(androidx.work.impl.utils.futures.b bVar, UUID uuid, androidx.work.g gVar, Context context) {
            this.f46872a = bVar;
            this.f46873b = uuid;
            this.f46874c = gVar;
            this.f46875d = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (!this.f46872a.isCancelled()) {
                    String uuid = this.f46873b.toString();
                    i2.u g10 = c0.this.f46871c.g(uuid);
                    if (g10 != null && !g10.f44792b.isFinished()) {
                        c0.this.f46870b.a(uuid, this.f46874c);
                        this.f46875d.startService(androidx.work.impl.foreground.b.c(this.f46875d, i2.x.a(g10), this.f46874c));
                    } else {
                        throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                    }
                }
                this.f46872a.o(null);
            } catch (Throwable th2) {
                this.f46872a.p(th2);
            }
        }
    }

    public c0(WorkDatabase workDatabase, androidx.work.impl.foreground.a aVar, k2.b bVar) {
        this.f46870b = aVar;
        this.f46869a = bVar;
        this.f46871c = workDatabase.J();
    }

    @Override // androidx.work.h
    public com.google.common.util.concurrent.f<Void> a(Context context, UUID uuid, androidx.work.g gVar) {
        androidx.work.impl.utils.futures.b s10 = androidx.work.impl.utils.futures.b.s();
        this.f46869a.d(new a(s10, uuid, gVar, context));
        return s10;
    }
}
