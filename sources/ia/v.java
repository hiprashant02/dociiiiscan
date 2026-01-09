package ia;
/* compiled from: TransportRuntime_Factory.java */
/* loaded from: classes2.dex */
public final class v implements com.google.android.datatransport.runtime.dagger.internal.b<t> {

    /* renamed from: a  reason: collision with root package name */
    private final vj.a<ra.a> f45135a;

    /* renamed from: b  reason: collision with root package name */
    private final vj.a<ra.a> f45136b;

    /* renamed from: c  reason: collision with root package name */
    private final vj.a<na.e> f45137c;

    /* renamed from: d  reason: collision with root package name */
    private final vj.a<oa.o> f45138d;

    /* renamed from: e  reason: collision with root package name */
    private final vj.a<oa.s> f45139e;

    public v(vj.a<ra.a> aVar, vj.a<ra.a> aVar2, vj.a<na.e> aVar3, vj.a<oa.o> aVar4, vj.a<oa.s> aVar5) {
        this.f45135a = aVar;
        this.f45136b = aVar2;
        this.f45137c = aVar3;
        this.f45138d = aVar4;
        this.f45139e = aVar5;
    }

    public static v a(vj.a<ra.a> aVar, vj.a<ra.a> aVar2, vj.a<na.e> aVar3, vj.a<oa.o> aVar4, vj.a<oa.s> aVar5) {
        return new v(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static t c(ra.a aVar, ra.a aVar2, na.e eVar, oa.o oVar, oa.s sVar) {
        return new t(aVar, aVar2, eVar, oVar, sVar);
    }

    @Override // vj.a
    /* renamed from: b */
    public t get() {
        return c(this.f45135a.get(), this.f45136b.get(), this.f45137c.get(), this.f45138d.get(), this.f45139e.get());
    }
}
