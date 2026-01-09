package com.pgl.ssdk;
/* loaded from: classes3.dex */
public final class m<A, B> {

    /* renamed from: a  reason: collision with root package name */
    private final A f40531a;

    /* renamed from: b  reason: collision with root package name */
    private final B f40532b;

    public m(A a10, B b10) {
        this.f40531a = a10;
        this.f40532b = b10;
    }

    public static <A, B> m<A, B> a(A a10, B b10) {
        return new m<>(a10, b10);
    }

    public B b() {
        return this.f40532b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m.class != obj.getClass()) {
            return false;
        }
        m mVar = (m) obj;
        A a10 = this.f40531a;
        if (a10 == null) {
            if (mVar.f40531a != null) {
                return false;
            }
        } else if (!a10.equals(mVar.f40531a)) {
            return false;
        }
        B b10 = this.f40532b;
        if (b10 == null) {
            if (mVar.f40532b != null) {
                return false;
            }
        } else if (!b10.equals(mVar.f40532b)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        int hashCode;
        A a10 = this.f40531a;
        int i10 = 0;
        if (a10 == null) {
            hashCode = 0;
        } else {
            hashCode = a10.hashCode();
        }
        int i11 = (hashCode + 31) * 31;
        B b10 = this.f40532b;
        if (b10 != null) {
            i10 = b10.hashCode();
        }
        return i11 + i10;
    }

    public A a() {
        return this.f40531a;
    }
}
