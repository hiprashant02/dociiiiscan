package oa;

import java.util.concurrent.Executor;
/* compiled from: WorkInitializer_Factory.java */
/* loaded from: classes2.dex */
public final class t implements com.google.android.datatransport.runtime.dagger.internal.b<s> {

    /* renamed from: a  reason: collision with root package name */
    private final vj.a<Executor> f49529a;

    /* renamed from: b  reason: collision with root package name */
    private final vj.a<pa.d> f49530b;

    /* renamed from: c  reason: collision with root package name */
    private final vj.a<u> f49531c;

    /* renamed from: d  reason: collision with root package name */
    private final vj.a<qa.a> f49532d;

    public t(vj.a<Executor> aVar, vj.a<pa.d> aVar2, vj.a<u> aVar3, vj.a<qa.a> aVar4) {
        this.f49529a = aVar;
        this.f49530b = aVar2;
        this.f49531c = aVar3;
        this.f49532d = aVar4;
    }

    public static t a(vj.a<Executor> aVar, vj.a<pa.d> aVar2, vj.a<u> aVar3, vj.a<qa.a> aVar4) {
        return new t(aVar, aVar2, aVar3, aVar4);
    }

    public static s c(Executor executor, pa.d dVar, u uVar, qa.a aVar) {
        return new s(executor, dVar, uVar, aVar);
    }

    @Override // vj.a
    /* renamed from: b */
    public s get() {
        return c(this.f49529a.get(), this.f49530b.get(), this.f49531c.get(), this.f49532d.get());
    }
}
