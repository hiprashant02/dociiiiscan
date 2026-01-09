package pa;
/* compiled from: SQLiteEventStore_Factory.java */
/* loaded from: classes2.dex */
public final class n0 implements com.google.android.datatransport.runtime.dagger.internal.b<m0> {

    /* renamed from: a  reason: collision with root package name */
    private final vj.a<ra.a> f50143a;

    /* renamed from: b  reason: collision with root package name */
    private final vj.a<ra.a> f50144b;

    /* renamed from: c  reason: collision with root package name */
    private final vj.a<e> f50145c;

    /* renamed from: d  reason: collision with root package name */
    private final vj.a<t0> f50146d;

    /* renamed from: e  reason: collision with root package name */
    private final vj.a<String> f50147e;

    public n0(vj.a<ra.a> aVar, vj.a<ra.a> aVar2, vj.a<e> aVar3, vj.a<t0> aVar4, vj.a<String> aVar5) {
        this.f50143a = aVar;
        this.f50144b = aVar2;
        this.f50145c = aVar3;
        this.f50146d = aVar4;
        this.f50147e = aVar5;
    }

    public static n0 a(vj.a<ra.a> aVar, vj.a<ra.a> aVar2, vj.a<e> aVar3, vj.a<t0> aVar4, vj.a<String> aVar5) {
        return new n0(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static m0 c(ra.a aVar, ra.a aVar2, Object obj, Object obj2, vj.a<String> aVar3) {
        return new m0(aVar, aVar2, (e) obj, (t0) obj2, aVar3);
    }

    @Override // vj.a
    /* renamed from: b */
    public m0 get() {
        return c(this.f50143a.get(), this.f50144b.get(), this.f50145c.get(), this.f50146d.get(), this.f50147e);
    }
}
