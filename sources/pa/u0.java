package pa;

import android.content.Context;
/* compiled from: SchemaManager_Factory.java */
/* loaded from: classes2.dex */
public final class u0 implements com.google.android.datatransport.runtime.dagger.internal.b<t0> {

    /* renamed from: a  reason: collision with root package name */
    private final vj.a<Context> f50170a;

    /* renamed from: b  reason: collision with root package name */
    private final vj.a<String> f50171b;

    /* renamed from: c  reason: collision with root package name */
    private final vj.a<Integer> f50172c;

    public u0(vj.a<Context> aVar, vj.a<String> aVar2, vj.a<Integer> aVar3) {
        this.f50170a = aVar;
        this.f50171b = aVar2;
        this.f50172c = aVar3;
    }

    public static u0 a(vj.a<Context> aVar, vj.a<String> aVar2, vj.a<Integer> aVar3) {
        return new u0(aVar, aVar2, aVar3);
    }

    public static t0 c(Context context, String str, int i10) {
        return new t0(context, str, i10);
    }

    @Override // vj.a
    /* renamed from: b */
    public t0 get() {
        return c(this.f50170a.get(), this.f50171b.get(), this.f50172c.get().intValue());
    }
}
