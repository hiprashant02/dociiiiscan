package gl;

import el.f;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.KotlinNothingValueException;
/* compiled from: Primitives.kt */
/* loaded from: classes5.dex */
public final class w1 implements el.f {

    /* renamed from: a  reason: collision with root package name */
    private final String f43978a;

    /* renamed from: b  reason: collision with root package name */
    private final el.e f43979b;

    public w1(String serialName, el.e kind) {
        kotlin.jvm.internal.r.g(serialName, "serialName");
        kotlin.jvm.internal.r.g(kind, "kind");
        this.f43978a = serialName;
        this.f43979b = kind;
    }

    private final Void a() {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // el.f
    public boolean b() {
        return f.a.c(this);
    }

    @Override // el.f
    public int c(String name) {
        kotlin.jvm.internal.r.g(name, "name");
        a();
        throw new KotlinNothingValueException();
    }

    @Override // el.f
    public int e() {
        return 0;
    }

    @Override // el.f
    public String f(int i10) {
        a();
        throw new KotlinNothingValueException();
    }

    @Override // el.f
    public List<Annotation> g(int i10) {
        a();
        throw new KotlinNothingValueException();
    }

    @Override // el.f
    public List<Annotation> getAnnotations() {
        return f.a.a(this);
    }

    @Override // el.f
    public el.f h(int i10) {
        a();
        throw new KotlinNothingValueException();
    }

    @Override // el.f
    public String i() {
        return this.f43978a;
    }

    @Override // el.f
    public boolean isInline() {
        return f.a.b(this);
    }

    @Override // el.f
    public boolean j(int i10) {
        a();
        throw new KotlinNothingValueException();
    }

    @Override // el.f
    /* renamed from: k */
    public el.e d() {
        return this.f43979b;
    }

    public String toString() {
        return "PrimitiveDescriptor(" + i() + ')';
    }
}
