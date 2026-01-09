package com.ironsource;
/* loaded from: classes4.dex */
public final class qu {

    /* renamed from: a  reason: collision with root package name */
    private String f26898a;

    public qu() {
        this(null, 1, null);
    }

    public static /* synthetic */ qu a(qu quVar, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = quVar.f26898a;
        }
        return quVar.a(str);
    }

    public final String b() {
        return this.f26898a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof qu) && kotlin.jvm.internal.r.b(this.f26898a, ((qu) obj).f26898a)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        String str = this.f26898a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return "TestSuiteSettings(controllerUrl=" + this.f26898a + ')';
    }

    public qu(String str) {
        this.f26898a = str;
    }

    public final qu a(String str) {
        return new qu(str);
    }

    public final void b(String str) {
        this.f26898a = str;
    }

    public /* synthetic */ qu(String str, int i10, kotlin.jvm.internal.j jVar) {
        this((i10 & 1) != 0 ? null : str);
    }

    public final String a() {
        return this.f26898a;
    }
}
