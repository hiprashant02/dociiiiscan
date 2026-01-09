package gl;

import el.f;
import el.k;
import java.lang.annotation.Annotation;
import java.util.List;
/* compiled from: CollectionDescriptors.kt */
/* loaded from: classes5.dex */
public abstract class d1 implements el.f {

    /* renamed from: a  reason: collision with root package name */
    private final String f43850a;

    /* renamed from: b  reason: collision with root package name */
    private final el.f f43851b;

    /* renamed from: c  reason: collision with root package name */
    private final el.f f43852c;

    /* renamed from: d  reason: collision with root package name */
    private final int f43853d;

    public /* synthetic */ d1(String str, el.f fVar, el.f fVar2, kotlin.jvm.internal.j jVar) {
        this(str, fVar, fVar2);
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
        throw new IllegalArgumentException(name + " is not a valid map index");
    }

    @Override // el.f
    public el.j d() {
        return k.c.f42180a;
    }

    @Override // el.f
    public int e() {
        return this.f43853d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d1)) {
            return false;
        }
        d1 d1Var = (d1) obj;
        if (kotlin.jvm.internal.r.b(i(), d1Var.i()) && kotlin.jvm.internal.r.b(this.f43851b, d1Var.f43851b) && kotlin.jvm.internal.r.b(this.f43852c, d1Var.f43852c)) {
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
            int i11 = i10 % 2;
            if (i11 != 0) {
                if (i11 == 1) {
                    return this.f43852c;
                }
                throw new IllegalStateException("Unreached".toString());
            }
            return this.f43851b;
        }
        throw new IllegalArgumentException(("Illegal index " + i10 + ", " + i() + " expects only non-negative indices").toString());
    }

    public int hashCode() {
        return (((i().hashCode() * 31) + this.f43851b.hashCode()) * 31) + this.f43852c.hashCode();
    }

    @Override // el.f
    public String i() {
        return this.f43850a;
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
        return i() + '(' + this.f43851b + ", " + this.f43852c + ')';
    }

    private d1(String str, el.f fVar, el.f fVar2) {
        this.f43850a = str;
        this.f43851b = fVar;
        this.f43852c = fVar2;
        this.f43853d = 2;
    }
}
