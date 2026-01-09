package com.inmobi.media;
/* renamed from: com.inmobi.media.ub  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1105ub {

    /* renamed from: a  reason: collision with root package name */
    public final String f23035a;

    /* renamed from: b  reason: collision with root package name */
    public final Class f23036b;

    public C1105ub(String fieldName, Class<?> originClass) {
        kotlin.jvm.internal.r.g(fieldName, "fieldName");
        kotlin.jvm.internal.r.g(originClass, "originClass");
        this.f23035a = fieldName;
        this.f23036b = originClass;
    }

    public final C1105ub a(String fieldName, Class<?> originClass) {
        kotlin.jvm.internal.r.g(fieldName, "fieldName");
        kotlin.jvm.internal.r.g(originClass, "originClass");
        return new C1105ub(fieldName, originClass);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1105ub)) {
            return false;
        }
        C1105ub c1105ub = (C1105ub) obj;
        if (kotlin.jvm.internal.r.b(this.f23035a, c1105ub.f23035a) && kotlin.jvm.internal.r.b(this.f23036b, c1105ub.f23036b)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return this.f23036b.hashCode() + (this.f23035a.hashCode() * 31);
    }

    public String toString() {
        return "RuleKey(fieldName=" + this.f23035a + ", originClass=" + this.f23036b + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ C1105ub a(C1105ub c1105ub, String str, Class cls, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = c1105ub.f23035a;
        }
        if ((i10 & 2) != 0) {
            cls = c1105ub.f23036b;
        }
        return c1105ub.a(str, cls);
    }
}
