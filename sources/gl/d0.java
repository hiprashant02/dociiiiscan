package gl;

import el.j;
import el.k;
/* compiled from: Enums.kt */
/* loaded from: classes5.dex */
public final class d0 extends q1 {

    /* renamed from: m  reason: collision with root package name */
    private final el.j f43845m;

    /* renamed from: n  reason: collision with root package name */
    private final xj.j f43846n;

    /* compiled from: Enums.kt */
    /* loaded from: classes5.dex */
    static final class a extends kotlin.jvm.internal.s implements jk.a<el.f[]> {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ int f43847e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ String f43848f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ d0 f43849g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(int i10, String str, d0 d0Var) {
            super(0);
            this.f43847e = i10;
            this.f43848f = str;
            this.f43849g = d0Var;
        }

        @Override // jk.a
        /* renamed from: b */
        public final el.f[] invoke() {
            int i10 = this.f43847e;
            el.f[] fVarArr = new el.f[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                fVarArr[i11] = el.i.d(this.f43848f + '.' + this.f43849g.f(i11), k.d.f42181a, new el.f[0], null, 8, null);
            }
            return fVarArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(String name, int i10) {
        super(name, null, i10, 2, null);
        xj.j a10;
        kotlin.jvm.internal.r.g(name, "name");
        this.f43845m = j.b.f42177a;
        a10 = xj.l.a(new a(i10, name, this));
        this.f43846n = a10;
    }

    private final el.f[] r() {
        return (el.f[]) this.f43846n.getValue();
    }

    @Override // gl.q1, el.f
    public el.j d() {
        return this.f43845m;
    }

    @Override // gl.q1
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof el.f)) {
            return false;
        }
        el.f fVar = (el.f) obj;
        if (fVar.d() == j.b.f42177a && kotlin.jvm.internal.r.b(i(), fVar.i()) && kotlin.jvm.internal.r.b(o1.a(this), o1.a(fVar))) {
            return true;
        }
        return false;
    }

    @Override // gl.q1, el.f
    public el.f h(int i10) {
        return r()[i10];
    }

    @Override // gl.q1
    public int hashCode() {
        int i10;
        int hashCode = i().hashCode();
        int i11 = 1;
        for (String str : el.h.b(this)) {
            int i12 = i11 * 31;
            if (str != null) {
                i10 = str.hashCode();
            } else {
                i10 = 0;
            }
            i11 = i12 + i10;
        }
        return (hashCode * 31) + i11;
    }

    @Override // gl.q1
    public String toString() {
        String S;
        Iterable<String> b10 = el.h.b(this);
        S = yj.z.S(b10, ", ", i() + '(', ")", 0, null, null, 56, null);
        return S;
    }
}
