package com.ironsource;
/* loaded from: classes4.dex */
public final class uo {

    /* renamed from: a  reason: collision with root package name */
    private final String f27966a;

    /* renamed from: b  reason: collision with root package name */
    private final String f27967b;

    public uo(String url, String str) {
        kotlin.jvm.internal.r.g(url, "url");
        this.f27966a = url;
        this.f27967b = str;
    }

    public static /* synthetic */ uo a(uo uoVar, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = uoVar.f27966a;
        }
        if ((i10 & 2) != 0) {
            str2 = uoVar.f27967b;
        }
        return uoVar.a(str, str2);
    }

    public final String b() {
        return this.f27967b;
    }

    public final String c() {
        return this.f27967b;
    }

    public final String d() {
        return this.f27966a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uo)) {
            return false;
        }
        uo uoVar = (uo) obj;
        if (kotlin.jvm.internal.r.b(this.f27966a, uoVar.f27966a) && kotlin.jvm.internal.r.b(this.f27967b, uoVar.f27967b)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = this.f27966a.hashCode() * 31;
        String str = this.f27967b;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return hashCode2 + hashCode;
    }

    public String toString() {
        return "OpenUrl(url=" + this.f27966a + ", packageName=" + this.f27967b + ')';
    }

    public /* synthetic */ uo(String str, String str2, int i10, kotlin.jvm.internal.j jVar) {
        this(str, (i10 & 2) != 0 ? "" : str2);
    }

    public final uo a(String url, String str) {
        kotlin.jvm.internal.r.g(url, "url");
        return new uo(url, str);
    }

    public final String a() {
        return this.f27966a;
    }
}
