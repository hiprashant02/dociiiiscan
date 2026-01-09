package xj;

import java.io.Serializable;
/* compiled from: Tuples.kt */
/* loaded from: classes5.dex */
public final class t<A, B, C> implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    private final A f54867a;

    /* renamed from: b  reason: collision with root package name */
    private final B f54868b;

    /* renamed from: c  reason: collision with root package name */
    private final C f54869c;

    public t(A a10, B b10, C c10) {
        this.f54867a = a10;
        this.f54868b = b10;
        this.f54869c = c10;
    }

    public final A a() {
        return this.f54867a;
    }

    public final B b() {
        return this.f54868b;
    }

    public final C c() {
        return this.f54869c;
    }

    public final A d() {
        return this.f54867a;
    }

    public final B e() {
        return this.f54868b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        if (kotlin.jvm.internal.r.b(this.f54867a, tVar.f54867a) && kotlin.jvm.internal.r.b(this.f54868b, tVar.f54868b) && kotlin.jvm.internal.r.b(this.f54869c, tVar.f54869c)) {
            return true;
        }
        return false;
    }

    public final C f() {
        return this.f54869c;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        A a10 = this.f54867a;
        int i10 = 0;
        if (a10 == null) {
            hashCode = 0;
        } else {
            hashCode = a10.hashCode();
        }
        int i11 = hashCode * 31;
        B b10 = this.f54868b;
        if (b10 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = b10.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        C c10 = this.f54869c;
        if (c10 != null) {
            i10 = c10.hashCode();
        }
        return i12 + i10;
    }

    public String toString() {
        return '(' + this.f54867a + ", " + this.f54868b + ", " + this.f54869c + ')';
    }
}
