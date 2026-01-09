package na;

import java.util.concurrent.Executor;
import oa.u;
/* compiled from: DefaultScheduler_Factory.java */
/* loaded from: classes2.dex */
public final class d implements com.google.android.datatransport.runtime.dagger.internal.b<c> {

    /* renamed from: a  reason: collision with root package name */
    private final vj.a<Executor> f49229a;

    /* renamed from: b  reason: collision with root package name */
    private final vj.a<ja.d> f49230b;

    /* renamed from: c  reason: collision with root package name */
    private final vj.a<u> f49231c;

    /* renamed from: d  reason: collision with root package name */
    private final vj.a<pa.d> f49232d;

    /* renamed from: e  reason: collision with root package name */
    private final vj.a<qa.a> f49233e;

    public d(vj.a<Executor> aVar, vj.a<ja.d> aVar2, vj.a<u> aVar3, vj.a<pa.d> aVar4, vj.a<qa.a> aVar5) {
        this.f49229a = aVar;
        this.f49230b = aVar2;
        this.f49231c = aVar3;
        this.f49232d = aVar4;
        this.f49233e = aVar5;
    }

    public static d a(vj.a<Executor> aVar, vj.a<ja.d> aVar2, vj.a<u> aVar3, vj.a<pa.d> aVar4, vj.a<qa.a> aVar5) {
        return new d(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static c c(Executor executor, ja.d dVar, u uVar, pa.d dVar2, qa.a aVar) {
        return new c(executor, dVar, uVar, dVar2, aVar);
    }

    @Override // vj.a
    /* renamed from: b */
    public c get() {
        return c(this.f49229a.get(), this.f49230b.get(), this.f49231c.get(), this.f49232d.get(), this.f49233e.get());
    }
}
