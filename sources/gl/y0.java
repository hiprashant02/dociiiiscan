package gl;

import el.f;
import el.k;
import java.lang.annotation.Annotation;
import java.util.List;
/* compiled from: CollectionDescriptors.kt */
/* loaded from: classes5.dex */
public abstract class y0 implements el.f {

    /* renamed from: a  reason: collision with root package name */
    private final el.f f43988a;

    /* renamed from: b  reason: collision with root package name */
    private final int f43989b;

    public /* synthetic */ y0(el.f fVar, kotlin.jvm.internal.j jVar) {
        this(fVar);
    }

    @Override // el.f
    public boolean b() {
        return f.a.c(this);
    }

    @Override // el.f
    public int c(String name) {
        Integer p10;
        kotlin.jvm.internal.r.g(name, "name");
        p10 = kotlin.text.t.p(name);
        if (p10 != null) {
            return p10.intValue();
        }
        throw new IllegalArgumentException(name + " is not a valid list index");
    }

    @Override // el.f
    public el.j d() {
        return k.b.f42179a;
    }

    @Override // el.f
    public int e() {
        return this.f43989b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y0)) {
            return false;
        }
        y0 y0Var = (y0) obj;
        if (kotlin.jvm.internal.r.b(this.f43988a, y0Var.f43988a) && kotlin.jvm.internal.r.b(i(), y0Var.i())) {
            return true;
        }
        return false;
    }

    @Override // el.f
    public String f(int i10) {
        return String.valueOf(i10);
    }

    @Override // el.f
    public List<Annotation> g(int i10) {
        boolean z10;
        List<Annotation> j10;
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            j10 = yj.r.j();
            return j10;
        }
        throw new IllegalArgumentException(("Illegal index " + i10 + ", " + i() + " expects only non-negative indices").toString());
    }

    @Override // el.f
    public List<Annotation> getAnnotations() {
        return f.a.a(this);
    }

    @Override // el.f
    public el.f h(int i10) {
        boolean z10;
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return this.f43988a;
        }
        throw new IllegalArgumentException(("Illegal index " + i10 + ", " + i() + " expects only non-negative indices").toString());
    }

    public int hashCode() {
        return (this.f43988a.hashCode() * 31) + i().hashCode();
    }

    @Override // el.f
    public boolean isInline() {
        return f.a.b(this);
    }

    @Override // el.f
    public boolean j(int i10) {
        boolean z10;
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return false;
        }
        throw new IllegalArgumentException(("Illegal index " + i10 + ", " + i() + " expects only non-negative indices").toString());
    }

    public String toString() {
        return i() + '(' + this.f43988a + ')';
    }

    private y0(el.f fVar) {
        this.f43988a = fVar;
        this.f43989b = 1;
    }
}
