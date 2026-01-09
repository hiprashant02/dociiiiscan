package el;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.jvm.internal.r;
/* compiled from: ContextAware.kt */
/* loaded from: classes5.dex */
final class c implements f {

    /* renamed from: a  reason: collision with root package name */
    private final f f42141a;

    /* renamed from: b  reason: collision with root package name */
    public final pk.c<?> f42142b;

    /* renamed from: c  reason: collision with root package name */
    private final String f42143c;

    public c(f original, pk.c<?> kClass) {
        r.g(original, "original");
        r.g(kClass, "kClass");
        this.f42141a = original;
        this.f42142b = kClass;
        this.f42143c = original.i() + '<' + kClass.e() + '>';
    }

    @Override // el.f
    public boolean b() {
        return this.f42141a.b();
    }

    @Override // el.f
    public int c(String name) {
        r.g(name, "name");
        return this.f42141a.c(name);
    }

    @Override // el.f
    public j d() {
        return this.f42141a.d();
    }

    @Override // el.f
    public int e() {
        return this.f42141a.e();
    }

    public boolean equals(Object obj) {
        c cVar;
        if (obj instanceof c) {
            cVar = (c) obj;
        } else {
            cVar = null;
        }
        if (cVar == null || !r.b(this.f42141a, cVar.f42141a) || !r.b(cVar.f42142b, this.f42142b)) {
            return false;
        }
        return true;
    }

    @Override // el.f
    public String f(int i10) {
        return this.f42141a.f(i10);
    }

    @Override // el.f
    public List<Annotation> g(int i10) {
        return this.f42141a.g(i10);
    }

    @Override // el.f
    public List<Annotation> getAnnotations() {
        return this.f42141a.getAnnotations();
    }

    @Override // el.f
    public f h(int i10) {
        return this.f42141a.h(i10);
    }

    public int hashCode() {
        return (this.f42142b.hashCode() * 31) + i().hashCode();
    }

    @Override // el.f
    public String i() {
        return this.f42143c;
    }

    @Override // el.f
    public boolean isInline() {
        return this.f42141a.isInline();
    }

    @Override // el.f
    public boolean j(int i10) {
        return this.f42141a.j(i10);
    }

    public String toString() {
        return "ContextDescriptor(kClass: " + this.f42142b + ", original: " + this.f42141a + ')';
    }
}
