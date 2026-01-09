package org.tensorflow;

import java.util.Objects;
/* compiled from: Output.java */
/* loaded from: classes5.dex */
public final class b<T> {

    /* renamed from: a  reason: collision with root package name */
    private final Operation f49970a;

    /* renamed from: b  reason: collision with root package name */
    private final int f49971b;

    public b(Operation operation, int i10) {
        this.f49970a = operation;
        this.f49971b = i10;
    }

    public DataType a() {
        return this.f49970a.a(this.f49971b);
    }

    public int b() {
        return this.f49971b;
    }

    public Operation c() {
        return this.f49970a;
    }

    public c d() {
        return new c(this.f49970a.e(this.f49971b));
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f49971b == bVar.f49971b && this.f49970a.equals(bVar.f49970a)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.f49970a, Integer.valueOf(this.f49971b));
    }

    public String toString() {
        return String.format("<%s '%s:%d' shape=%s dtype=%s>", this.f49970a.f(), this.f49970a.c(), Integer.valueOf(this.f49971b), d().toString(), a());
    }
}
