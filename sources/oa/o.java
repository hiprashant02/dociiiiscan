package oa;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.google.android.datatransport.runtime.backends.BackendResponse;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
/* compiled from: Uploader.java */
/* loaded from: classes2.dex */
public class o {

    /* renamed from: a */
    private final Context f49505a;

    /* renamed from: b */
    private final ja.d f49506b;

    /* renamed from: c */
    private final pa.d f49507c;

    /* renamed from: d */
    private final u f49508d;

    /* renamed from: e */
    private final Executor f49509e;

    /* renamed from: f */
    private final qa.a f49510f;

    /* renamed from: g */
    private final ra.a f49511g;

    /* renamed from: h */
    private final ra.a f49512h;

    /* renamed from: i */
    private final pa.c f49513i;

    public o(Context context, ja.d dVar, pa.d dVar2, u uVar, Executor executor, qa.a aVar, ra.a aVar2, ra.a aVar3, pa.c cVar) {
        this.f49505a = context;
        this.f49506b = dVar;
        this.f49507c = dVar2;
        this.f49508d = uVar;
        this.f49509e = executor;
        this.f49510f = aVar;
        this.f49511g = aVar2;
        this.f49512h = aVar3;
        this.f49513i = cVar;
    }

    public /* synthetic */ Boolean l(ia.o oVar) {
        return Boolean.valueOf(this.f49507c.E0(oVar));
    }

    public /* synthetic */ Iterable m(ia.o oVar) {
        return this.f49507c.X(oVar);
    }

    public /* synthetic */ Object n(Iterable iterable, ia.o oVar, long j10) {
        this.f49507c.d0(iterable);
        this.f49507c.k0(oVar, this.f49511g.a() + j10);
        return null;
    }

    public /* synthetic */ Object o(Iterable iterable) {
        this.f49507c.D(iterable);
        return null;
    }

    public /* synthetic */ Object p() {
        this.f49513i.b();
        return null;
    }

    public /* synthetic */ Object q(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            this.f49513i.f(((Integer) entry.getValue()).intValue(), LogEventDropped.Reason.INVALID_PAYLOD, (String) entry.getKey());
        }
        return null;
    }

    public /* synthetic */ Object r(ia.o oVar, long j10) {
        this.f49507c.k0(oVar, this.f49511g.a() + j10);
        return null;
    }

    public /* synthetic */ Object s(ia.o oVar, int i10) {
        this.f49508d.a(oVar, i10 + 1);
        return null;
    }

    public /* synthetic */ void t(ia.o oVar, int i10, Runnable runnable) {
        try {
            try {
                qa.a aVar = this.f49510f;
                pa.d dVar = this.f49507c;
                Objects.requireNonNull(dVar);
                aVar.c(new f(dVar));
                if (!k()) {
                    this.f49510f.c(new g(this, oVar, i10));
                } else {
                    u(oVar, i10);
                }
            } catch (SynchronizationException unused) {
                this.f49508d.a(oVar, i10 + 1);
            }
        } finally {
            runnable.run();
        }
    }

    public ia.i j(ja.k kVar) {
        qa.a aVar = this.f49510f;
        pa.c cVar = this.f49513i;
        Objects.requireNonNull(cVar);
        return kVar.a(ia.i.a().i(this.f49511g.a()).k(this.f49512h.a()).j("GDT_CLIENT_METRICS").h(new ia.h(ga.b.b("proto"), ((ka.a) aVar.c(new e(cVar))).f())).d());
    }

    boolean k() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f49505a.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            return true;
        }
        return false;
    }

    public BackendResponse u(ia.o oVar, int i10) {
        BackendResponse b10;
        ja.k kVar = this.f49506b.get(oVar.b());
        long j10 = 0;
        BackendResponse e10 = BackendResponse.e(0L);
        while (true) {
            long j11 = j10;
            while (((Boolean) this.f49510f.c(new h(this, oVar))).booleanValue()) {
                Iterable<pa.k> iterable = (Iterable) this.f49510f.c(new i(this, oVar));
                if (!iterable.iterator().hasNext()) {
                    return e10;
                }
                if (kVar == null) {
                    la.a.b("Uploader", "Unknown backend for %s, deleting event batch for it...", oVar);
                    b10 = BackendResponse.a();
                } else {
                    ArrayList arrayList = new ArrayList();
                    for (pa.k kVar2 : iterable) {
                        arrayList.add(kVar2.b());
                    }
                    if (oVar.e()) {
                        arrayList.add(j(kVar));
                    }
                    b10 = kVar.b(ja.e.a().b(arrayList).c(oVar.c()).a());
                }
                e10 = b10;
                if (e10.c() == BackendResponse.Status.TRANSIENT_ERROR) {
                    this.f49510f.c(new j(this, iterable, oVar, j11));
                    this.f49508d.b(oVar, i10 + 1, true);
                    return e10;
                }
                this.f49510f.c(new k(this, iterable));
                if (e10.c() == BackendResponse.Status.OK) {
                    j10 = Math.max(j11, e10.b());
                    if (oVar.e()) {
                        this.f49510f.c(new l(this));
                    }
                } else if (e10.c() == BackendResponse.Status.INVALID_PAYLOAD) {
                    HashMap hashMap = new HashMap();
                    for (pa.k kVar3 : iterable) {
                        String j12 = kVar3.b().j();
                        if (!hashMap.containsKey(j12)) {
                            hashMap.put(j12, 1);
                        } else {
                            hashMap.put(j12, Integer.valueOf(((Integer) hashMap.get(j12)).intValue() + 1));
                        }
                    }
                    this.f49510f.c(new m(this, hashMap));
                }
            }
            this.f49510f.c(new n(this, oVar, j11));
            return e10;
        }
    }

    public void v(ia.o oVar, int i10, Runnable runnable) {
        this.f49509e.execute(new d(this, oVar, i10, runnable));
    }
}
