package androidx.work.impl.workers;

import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.p0;
import androidx.work.m;
import androidx.work.n;
import i2.j;
import i2.o;
import i2.u;
import i2.v;
import i2.z;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.r;
import l2.e;
/* compiled from: DiagnosticsWorker.kt */
/* loaded from: classes.dex */
public final class DiagnosticsWorker extends Worker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticsWorker(Context context, WorkerParameters parameters) {
        super(context, parameters);
        r.g(context, "context");
        r.g(parameters, "parameters");
    }

    @Override // androidx.work.Worker
    public m.a doWork() {
        String str;
        String str2;
        String d10;
        String str3;
        String str4;
        String d11;
        String str5;
        String str6;
        String d12;
        p0 p10 = p0.p(getApplicationContext());
        r.f(p10, "getInstance(applicationContext)");
        WorkDatabase u10 = p10.u();
        r.f(u10, "workManager.workDatabase");
        v J = u10.J();
        o H = u10.H();
        z K = u10.K();
        j G = u10.G();
        List<u> b10 = J.b(p10.n().a().currentTimeMillis() - TimeUnit.DAYS.toMillis(1L));
        List<u> v10 = J.v();
        List<u> l10 = J.l(200);
        if (!b10.isEmpty()) {
            n e10 = n.e();
            str5 = e.f48229a;
            e10.f(str5, "Recently completed work:\n\n");
            n e11 = n.e();
            str6 = e.f48229a;
            d12 = e.d(H, K, G, b10);
            e11.f(str6, d12);
        }
        if (!v10.isEmpty()) {
            n e12 = n.e();
            str3 = e.f48229a;
            e12.f(str3, "Running work:\n\n");
            n e13 = n.e();
            str4 = e.f48229a;
            d11 = e.d(H, K, G, v10);
            e13.f(str4, d11);
        }
        if (!l10.isEmpty()) {
            n e14 = n.e();
            str = e.f48229a;
            e14.f(str, "Enqueued work:\n\n");
            n e15 = n.e();
            str2 = e.f48229a;
            d10 = e.d(H, K, G, l10);
            e15.f(str2, d10);
        }
        m.a c10 = m.a.c();
        r.f(c10, "success()");
        return c10;
    }
}
