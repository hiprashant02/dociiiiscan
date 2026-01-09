package xj;

import java.io.Serializable;
/* compiled from: Tuples.kt */
/* loaded from: classes5.dex */
public final class o<A, B> implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    private final A f54854a;

    /* renamed from: b  reason: collision with root package name */
    private final B f54855b;

    public o(A a10, B b10) {
        this.f54854a = a10;
        this.f54855b = b10;
    }

    public final A a() {
        return this.f54854a;
    }

    public final B b() {
        return this.f54855b;
    }

    public final A c() {
        return this.f54854a;
    }

    public final B d() {
        return this.f54855b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        if (kotlin.jvm.internal.r.b(this.f54854a, oVar.f54854a) && kotlin.jvm.internal.r.b(this.f54855b, oVar.f54855b)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        A a10 = this.f54854a;
        int i10 = 0;
        if (a10 == null) {
            hashCode = 0;
        } else {
            hashCode = a10.hashCode();
        }
        int i11 = hashCode * 31;
        B b10 = this.f54855b;
        if (b10 != null) {
            i10 = b10.hashCode();
        }
        return i11 + i10;
    }

    public String toString() {
        return '(' + this.f54854a + ", " + this.f54855b + ')';
    }
}
