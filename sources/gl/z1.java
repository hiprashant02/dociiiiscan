package gl;

import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Set;
/* compiled from: NullableSerializer.kt */
/* loaded from: classes5.dex */
public final class z1 implements el.f, n {

    /* renamed from: a  reason: collision with root package name */
    private final el.f f43995a;

    /* renamed from: b  reason: collision with root package name */
    private final String f43996b;

    /* renamed from: c  reason: collision with root package name */
    private final Set<String> f43997c;

    public z1(el.f original) {
        kotlin.jvm.internal.r.g(original, "original");
        this.f43995a = original;
        this.f43996b = original.i() + '?';
        this.f43997c = o1.a(original);
    }

    @Override // gl.n
    public Set<String> a() {
        return this.f43997c;
    }

    @Override // el.f
    public boolean b() {
        return true;
    }

    @Override // el.f
    public int c(String name) {
        kotlin.jvm.internal.r.g(name, "name");
        return this.f43995a.c(name);
    }

    @Override // el.f
    public el.j d() {
        return this.f43995a.d();
    }

    @Override // el.f
    public int e() {
        return this.f43995a.e();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof z1) && kotlin.jvm.internal.r.b(this.f43995a, ((z1) obj).f43995a)) {
            return true;
        }
        return false;
    }

    @Override // el.f
    public String f(int i10) {
        return this.f43995a.f(i10);
    }

    @Override // el.f
    public List<Annotation> g(int i10) {
        return this.f43995a.g(i10);
    }

    @Override // el.f
    public List<Annotation> getAnnotations() {
        return this.f43995a.getAnnotations();
    }

    @Override // el.f
    public el.f h(int i10) {
        return this.f43995a.h(i10);
    }

    public int hashCode() {
        return this.f43995a.hashCode() * 31;
    }

    @Override // el.f
    public String i() {
        return this.f43996b;
    }

    @Override // el.f
    public boolean isInline() {
        return this.f43995a.isInline();
    }

    @Override // el.f
    public boolean j(int i10) {
        return this.f43995a.j(i10);
    }

    public final el.f k() {
        return this.f43995a;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f43995a);
        sb2.append('?');
        return sb2.toString();
    }
}
